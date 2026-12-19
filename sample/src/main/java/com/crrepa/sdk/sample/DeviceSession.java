package com.crrepa.sdk.sample;

import android.annotation.SuppressLint;
import android.app.Application;
import android.net.Uri;
import com.crrepa.ble.conn.bean.CRPGalleryInfo;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.crrepa.ble.CRPBleClient;
import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.CRPBleDevice;
import com.crrepa.ble.conn.callback.CRPDeviceDfuStatusCallback;
import com.crrepa.ble.conn.listener.CRPBleConnectionStateListener;
import com.crrepa.ble.conn.listener.CRPDeviceBatteryListener;
import com.crrepa.ble.scan.CRPScanRecordParser;
import com.crrepa.ble.scan.bean.CRPScanRecordInfo;
import com.crrepa.ble.scan.bean.CRPScanDevice;
import com.crrepa.ble.scan.callback.CRPScanCallback;
import com.crrepa.sdk.sample.examples.Example;
import com.crrepa.sdk.sample.examples.TransferExample;
import java.io.*;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import static com.crrepa.sdk.sample.Feature.*;

/** Activity-scoped owner. Only the main thread changes the session or its observers. */
@SuppressLint("MissingPermission")
public final class DeviceSession extends AndroidViewModel {
    static final class Label {
        final int id;
        Label(int id) { this.id = id; }
    }
    final MutableLiveData<Integer> changes = new MutableLiveData<>();
    static final class ScanRow {
        final String address, label;
        ScanRow(String address, String label) {
            this.address = address;
            this.label = label;
        }
    }
    final MutableLiveData<Integer> scanChanges = new MutableLiveData<>();
    List<ScanRow> nearby = new ArrayList<>();
    private final Set<String> seen = new HashSet<>();
    private boolean scanUpdatePending;
    private final Runnable publishScan = () -> {
        scanUpdatePending = false;
        scanChanges.setValue(nearby.size());
    };

    private void clearScan() {
        finishScanUpdates();
        nearby = new ArrayList<>();
        seen.clear();
    }

    // The following state event refreshes the page with the final batch.
    private void finishScanUpdates() {
        main.removeCallbacks(publishScan);
        scanUpdatePending = false;
    }

    final ArrayDeque<String> log = new ArrayDeque<>();
    final Map<Feature,Object> results = new EnumMap<>(Feature.class);
    final CRPBleClient client;
    private final Handler main = new Handler(Looper.getMainLooper());
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    private CRPBleDevice device;
    private CRPBleConnection connection;
    private Runnable release;
    private Runnable deadline;
    private String lastProgress;
    private boolean stopping, stalled;
    private CRPGalleryInfo gallery;
    private static final Executor cleanup = Executors.newSingleThreadExecutor();
    private static final AtomicBoolean swept = new AtomicBoolean();
    private final File cache;
    private OutputBridge output;
    private TransferExample faceListener, activeUpgrade;

    // SDK singleton callbacks can outlive a screen and even the connection.
    private static final class OutputBridge implements Example.Output {
        volatile Example.Output target;
        OutputBridge(Example.Output target) { this.target = target; }
        public void result(Object value) { Example.Output t = target; if (t != null) t.result(value); }
        public void progress(String value) { Example.Output t = target; if (t != null) t.progress(value); }
        public void onRelease(Runnable r) { Example.Output t = target; if (t != null) t.onRelease(r); }
    }

    boolean stopping() { return stopping; }
    boolean stalled() { return stalled; }

    private void watchTransfer(int id) {
        if (deadline != null) main.removeCallbacks(deadline);
        stalled = false;
        deadline = () -> {
            if (operation != id) return;
            stalled = true;
            results.put(current,new Label(R.string.stalled));
            event("WARNING","timeout "+current.name());
            if (!started) finish(R.string.timeout);
        };
        main.postDelayed(deadline,stopping ? 15000 : 90000);
    }
    private int generation, operation;
    private int pendingFace = -1;
    private boolean faceNeedsReconnect;
    private java.util.concurrent.Future<?> copyTask;
    private long requestedAt;
    private boolean normal, blocked, transferring, started;
    int state = R.string.idle;
    String address;
    Feature current;
    Integer battery;
    int tab;
    Feature detail;

    public DeviceSession(Application app) {
        super(app);
        client = CRPBleClient.create(app);
        cache = new File(app.getCacheDir(),"sample-transfers");
        if (swept.compareAndSet(false,true)) {
            File[] old = cache.listFiles();
            if (old != null) cleanup.execute(() -> {
                for (File dir : old) TransferFiles.delete(dir);
            });
        }
    }

    int connectionId() { return generation; }
    boolean connected() { return state == R.string.connected; }
    boolean scanning() { return state == R.string.scanning; }
    boolean locked() { return transferring; }
    boolean canRun(Feature f) {
        return connected() && current == null && (!blocked || f == OTA)
                && (f != FACE || pendingFace < 0 && !faceNeedsReconnect);
    }
    boolean canUpload(Feature f) {
        return canRun(f) && (f != GALLERY || gallery != null) && (f != OTA || normal && results.get(FIRMWARE) instanceof String
                && !results.get(FIRMWARE).toString().trim().isEmpty());
    }
    void changed() { changes.postValue(state); }

    void event(String type, String name) {
        if (log.size() >= 1000) log.removeLast();
        log.addFirst(String.format(Locale.ROOT,"%tT.%<tL  %s  %s",new Date(),type,name));
        changed();
    }

    void scan() {
        if (connection != null || scanning() || locked()) return;
        clearScan();
        address = null;
        results.clear();
        int token = ++generation;
        state = R.string.scanning;
        event("API","scanDevice");
        try {
            boolean ok = client.scanDevice(new CRPScanCallback() {
                @Override public void onScanning(CRPScanDevice found) {
                    main.post(() -> { if (generation == token && scanning()) add(found); });
                }
                @Override public void onScanComplete(List<CRPScanDevice> list) {
                    main.post(() -> {
                        if (generation != token || !scanning()) return;
                        if (list != null) for (CRPScanDevice item : list) {
                            if (!scanning()) return;
                            add(item);
                        }
                        if (!scanning()) return;
                        finishScanUpdates();
                        state = nearby.isEmpty() ? R.string.empty : R.string.ready;
                        event("CALLBACK","onScanComplete");
                    });
                }
            },10000);
            if (!ok) failScan();
        } catch (SecurityException e) { failScan(); }
    }

    private void failScan() {
        finishScanUpdates();
        state = R.string.error;
        event("ERROR","scanDevice");
    }

    static boolean hasName(String name) {
        if (name == null) return false;
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (c > ' ' && !Character.isWhitespace(c) && !Character.isSpaceChar(c)) return true;
        }
        return false;
    }

    private void add(CRPScanDevice item) {
        if (item == null || item.getDevice() == null) return;
        try {
            String key = item.getDevice().getAddress();
            String name = item.getName();
            if (key == null || !hasName(name) || !seen.add(key)) return;
            boolean pair = false;
            byte[] bytes = item.getScanRecord();
            if (bytes != null && bytes.length > 0) {
                try {
                    CRPScanRecordInfo info = CRPScanRecordParser.parseScanRecord(bytes);
                    pair = info != null && info.isCodeBind();
                } catch (RuntimeException malformed) { event("WARNING","parseScanRecord"); }
            }
            nearby.add(new ScanRow(key,name.trim()+"   "+item.getRssi()+" dBm"+(pair?" ✓":"")));
            if (!scanUpdatePending) {
                scanUpdatePending = true;
                main.postDelayed(publishScan,150);
            }
        } catch (SecurityException denied) { stopScan(); failScan(); }
    }

    void stopScan() {
        if (!scanning()) return;
        generation++;
        finishScanUpdates();
        state = nearby.isEmpty() ? R.string.idle : R.string.ready;
        try { client.cancelScan(); } catch (SecurityException ignored) { state = R.string.error; }
        event("API","cancelScan");
    }

    void connect(String target) {
        if (connection != null || locked() || target == null) return;
        stopScan();
        int token = ++generation;
        clearScan();
        results.clear();
        address = target;
        state = R.string.connecting;
        event("API","connect");
        try {
            device = client.getBleDevice(target);
            CRPBleConnection c = device == null ? null : device.connect();
            if (c == null) { disconnect(R.string.error); return; }
            connection = c;
            c.setConnectionStateListener(value -> main.post(() -> {
                if (token != generation || c != connection) return;
                if (value == CRPBleConnectionStateListener.STATE_DISCONNECTED) {
                    if (current == OTA && started) {
                        state = R.string.disconnected;
                        event("STATE","DFU disconnect");
                    } else disconnect(R.string.disconnected);
                } else if (value == CRPBleConnectionStateListener.STATE_CONNECTED && !connected()) {
                    state = R.string.connected;
                    event("STATE","STATE_CONNECTED");
                    if (locked()) return;
                    c.setDeviceBatteryListener(new CRPDeviceBatteryListener() {
                        @Override public void onSubscribe(boolean success) {}
                        @Override public void onDeviceBattery(int value) {
                            main.post(() -> {
                                if (generation != token || !connected()) return;
                                battery = value;
                                event("CALLBACK","BATTERY onDeviceBattery");
                                if (current == BATTERY) finish(Integer.valueOf(value));
                            });
                        }
                    });
                    run(BATTERY,new Example.Input(0,false));
                }
            }));
            main.postDelayed(() -> {
                if (generation == token && state == R.string.connecting) disconnect(R.string.timeout);
            },30000);
        } catch (SecurityException denied) { disconnect(R.string.permission); }
    }

    void disconnect(int reason) {
        generation++;
        if (current != null) finish(R.string.disconnected);
        CRPBleConnection old = connection;
        connection = null;
        state = reason;
        normal = blocked = false;
        pendingFace = -1;
        faceNeedsReconnect = false;
        battery = null;
        gallery = null;
        if (faceListener != null) { faceListener.detach(); faceListener = null; }
        if (old != null) {
            old.setDeviceBatteryListener(null);
            old.setConnectionStateListener(null);
            try { device.disconnect(); } catch (SecurityException ignored) {}
            try { old.close(); } catch (SecurityException ignored) {}
        }
        device = null;
        event("STATE","disconnect");
    }

    void run(Feature f, Example.Input p) {
        if (!canRun(f)) return;
        int id = ++operation;
        current = f;
        if (p.write) p.config = results.get(f);
        if (f == GALLERY) gallery = null;
        results.put(f,new Label(R.string.waiting));
        String name = p.write ? f.secondary : f == ALARMS && p.choice == 1 ? "queryAllNewAlarm" : f.method;
        event("USER",f.name());
        event("API",name);
        requestedAt = android.os.SystemClock.elapsedRealtime();
        if (f == OTA) { normal = false; blocked = true; }
        try {
            output = new OutputBridge(new Example.Output() {
                @Override public void result(Object value) {
                    main.post(() -> {
                        if (id != operation) return;
                        event("CALLBACK",f.name()+" "+(f == ALARMS && p.choice == 1 ? "onNewAlarmList" : f.callback));
                        if (f == GALLERY) gallery = (CRPGalleryInfo)value;
                        if (f == OTA) {
                            normal = Integer.valueOf(CRPDeviceDfuStatusCallback.DEVICE_STATUS_NORMAL).equals(value);
                            blocked = !normal;
                            finish(normal ? R.string.normal_mode : R.string.blocked);
                        } else if (f == TEMP && value == null && results.get(f) instanceof String) {
                            finish(results.get(f));
                        } else finish(value == null ? new Label(R.string.no_data) : value);
                    });
                }
                @Override public void onRelease(Runnable cleanup) { release = cleanup; }
                @Override public void progress(String value) {
                    main.post(() -> { if (operation == id) { results.put(f,value); changed(); } });
                }
            });
            f.example.run(connection,p,output);
            if (p.write || f.callback.equals("-")) { finish(R.string.sent); return; }
            deadline = () -> {
                if (id != operation) return;
                event("WARNING","timeout "+name);
                if (f.measure()) stop();
                if (current == f) finish(R.string.timeout);
                else results.put(f,new Label(R.string.timeout));
            };
            main.postDelayed(deadline,f.measure() || f == PAIR ? 90000 : 15000);
        } catch (IllegalArgumentException invalid) { finish(R.string.invalid); }
        catch (RuntimeException failure) { event("ERROR",name); finish(R.string.error); }
    }

    private void finish(int label) { finish(new Label(label)); }

    private void finish(Object result) {
        if (current == FACE && faceListener != null && pendingFace < 0) {
            faceListener.detach();
            faceListener = null;
        }
        if (output != null) { output.target = null; output = null; }
        if (deadline != null) { main.removeCallbacks(deadline); deadline = null; }
        stopping = stalled = false;
        lastProgress = null;
        if (copyTask != null) {
            copyTask.cancel(true);
            copyTask = null;
        }
        if (current != null && requestedAt != 0) {
            long elapsed = android.os.SystemClock.elapsedRealtime() - requestedAt;
            event("RESULT",current.name()+" · "+elapsed+" ms");
            requestedAt = 0;
        }
        operation++;
        if (release != null) { release.run(); release = null; }
        if (current != null) results.put(current,result);
        current = null;
        activeUpgrade = null;
        transferring = started = false;
        changed();
    }

    void stop() {
        if (current == null) return;
        Feature f = current;
        try {
            if (transferring && started) {
                if (stopping && !stalled) return;
                stopping = true;
                watchTransfer(operation);
                if (f == OTA) connection.abortFirmwareUpgrade();
                else if (f == FACE) connection.abortWatchFace();
                else connection.abortSendGallery();
                results.put(f,new Label(R.string.stopped));
                event("API","abort "+f.name());
                // These transports have no guaranteed abort acknowledgement. Retire the link.
                if (f != OTA) {
                    finish(R.string.stopped);
                    disconnect(R.string.disconnected);
                }
                return;
            }
            if (f.measure()) { f.example.stop(connection); event("API",f.secondary); }
            finish(R.string.stopped);
        } catch (RuntimeException e) { event("ERROR","stop"); }
    }

    void transfer(Feature f, Uri uri, String suffix, int platform) {
        if (!canUpload(f)) return;
        current = f;
        transferring = true;
        requestedAt = android.os.SystemClock.elapsedRealtime();
        int id = ++operation;
        results.put(f,new Label(R.string.waiting));
        event("USER",f.name());
        watchTransfer(id);
        CRPGalleryInfo limits = gallery;
        copyTask = io.submit(() -> {
            File folder = new File(cache,UUID.randomUUID().toString());
            File file = new File(folder,"payload"+suffix);
            if (!folder.mkdirs()) {
                main.post(() -> { if (operation == id) finish(R.string.file_error); });
                return;
            }
            try (InputStream in = getApplication().getContentResolver().openInputStream(uri);
                 OutputStream out = new FileOutputStream(file)) {
                if (in == null) throw new IOException();
                byte[] buffer = new byte[32768];
                int n;
                while ((n = in.read(buffer)) != -1) {
                    if (Thread.currentThread().isInterrupted()) throw new InterruptedIOException();
                    if (f == GALLERY && file.length() + n > 16L*1024*1024) throw new IOException();
                    out.write(buffer,0,n);
                }
                if (file.length() == 0) throw new IOException();
                if (f == GALLERY) TransferFiles.validate(file,limits);
            } catch (IOException | RuntimeException e) {
                TransferFiles.delete(folder);
                main.post(() -> { if (operation == id) finish(f == GALLERY ? R.string.image_error : R.string.file_error); });
                return;
            }
            main.post(() -> {
                if (id != operation) { cleanup.execute(() -> TransferFiles.delete(folder)); return; }
                release = () -> cleanup.execute(() -> TransferFiles.delete(folder));
                watchTransfer(id);
                event("API",f.secondary);
                started = true;
                int session = generation;
                TransferExample task = new TransferExample((callback,value,end) -> main.post(() -> {
                    if (session != generation) return;
                    if (f == FACE && callback.equals("onInstallStateChange") && pendingFace == id) {
                        pendingFace = -1;
                        faceListener.detach();
                        faceListener = null;
                        results.put(f,new Label(value == 1 ? R.string.installed : R.string.install_failed));
                        event("CALLBACK","FACE "+callback+" "+value);
                        return;
                    }
                    if (operation != id) return;
                    event(callback.equals("onError")?"ERROR":end?"CALLBACK":"PROGRESS",f.name()+" "+callback+" "+value);
                    String status = callback+" · "+value+(callback.contains("ProgressChanged")?"%":"");
                    if (!end) {
                        if (!stopping && !status.equals(lastProgress)) {
                            lastProgress = status;
                            watchTransfer(id);
                            results.put(f,status);
                        }
                        return;
                    }
                    if (f == FACE && callback.equals("onTransCompleted")) {
                        pendingFace = id;
                        finish(R.string.install_pending);
                        return;
                    }
                    if (f == FACE && callback.equals("onError")) {
                        faceNeedsReconnect = true;
                        finish(R.string.face_failed);
                        return;
                    }
                    finish(callback.equals("onUpgradeCompleted") ? new Label(R.string.recheck) : status);
                    if (f == OTA) disconnect(R.string.disconnected);
                }));
                if (f == OTA) activeUpgrade = task;
                if (f == FACE) faceListener = task;
                else {
                    Runnable removeFiles = release;
                    release = () -> { task.detach(); removeFiles.run(); };
                }
                try {
                    if (f == OTA) task.upgrade(connection,file,platform == 1);
                    else if (f == FACE) task.face(connection,file,platform);
                    else task.gallery(connection,file);
                } catch (RuntimeException ex) {
                    if (f == OTA) stop();
                    else finish(R.string.error);
                }
            });
        });
    }

    @Override protected void onCleared() {
        stopScan();
        if (current != null) stop();
        // Leave the active service file for the next cold-start sweep until Nordic releases it.
        if (current == OTA && started) release = activeUpgrade::detach;
        disconnect(R.string.disconnected);
        io.shutdownNow();
        // A completed copy may still post its stale-session cleanup.
    }
}
