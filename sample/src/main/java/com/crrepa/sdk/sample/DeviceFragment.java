package com.crrepa.sdk.sample;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.View;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Gravity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import android.widget.*;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import com.crrepa.sdk.sample.examples.Example;
import java.util.ArrayList;
import java.util.Locale;

public final class DeviceFragment extends Page {
    private TextView status, battery, access;
    private Button scan, retry, refresh, settings, active;
    private EditText filter;
    private LinearLayout shortcuts;
    private RecyclerView list;
    private LinearLayout footer;
    private DeviceRows watches;

    @Override View createContent(LayoutInflater inflater, ViewGroup parent) {
        list = new RecyclerView(requireContext());
        list.setLayoutManager(new LinearLayoutManager(requireContext()));
        list.setItemAnimator(null);
        list.setItemViewCacheSize(6);
        list.setPadding(dp(16),dp(16),dp(16),dp(16));
        list.setClipToPadding(false);
        body = new LinearLayout(requireContext());
        body.setOrientation(LinearLayout.VERTICAL);
        footer = new LinearLayout(requireContext());
        footer.setOrientation(LinearLayout.VERTICAL);
        return list;
    }

    private boolean pendingReconnect;
    private final ActivityResultLauncher<String[]> request = registerForActivityResult(
            new ActivityResultContracts.RequestMultiplePermissions(), grants -> {
                if (!granted()) toast(R.string.permission);
                else start(pendingReconnect);
                refresh();
            });

    private String[] permissions() {
        if (Build.VERSION.SDK_INT >= 31) return new String[]{Manifest.permission.BLUETOOTH_SCAN,Manifest.permission.BLUETOOTH_CONNECT};
        if (Build.VERSION.SDK_INT >= 23) return new String[]{Manifest.permission.ACCESS_FINE_LOCATION};
        return new String[0];
    }

    private boolean granted() {
        for (String permission : permissions())
            if (ContextCompat.checkSelfPermission(requireContext(),permission) != 0) return false;
        return true;
    }

    private boolean enabled() {
        try { return granted() && session.client.isBluetoothEnable(); }
        catch (SecurityException denied) { return false; }
    }

    private void start(boolean reconnect) {
        if (!granted()) { pendingReconnect = reconnect; request.launch(permissions()); return; }
        if (!enabled()) {
            toast(R.string.enable);
            Intent intent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            if (intent.resolveActivity(requireContext().getPackageManager()) != null) startActivity(intent);
            return;
        }
        if (reconnect) session.connect(session.address);
        else session.scan();
    }

    @Override public void onSaveInstanceState(android.os.Bundle out) {
        super.onSaveInstanceState(out);
        out.putBoolean("retry",pendingReconnect);
    }

    @Override public void onCreate(android.os.Bundle saved) {
        super.onCreate(saved);
        if (saved != null) pendingReconnect = saved.getBoolean("retry");
    }

    @Override void build() {
        text(body,getString(R.string.device),26);
        LinearLayout panel = box(body,true);
        status = text(panel,"",18);
        battery = text(panel,"",30);
        scan = action(panel,R.string.scan,() -> {
            if (session.scanning()) session.stopScan();
            else if (session.connected() || session.state == R.string.connecting) session.disconnect(R.string.disconnected);
            else start(false);
        });
        primary(scan);
        retry = action(panel,R.string.retry,() -> start(true));
        refresh = action(panel,R.string.refresh,() -> session.run(Feature.BATTERY,new Example.Input(0,false)));
        active = action(panel,R.string.busy,() -> { if (session.current != null) show(1,session.current); });
        filter = search(R.string.filter);
        LinearLayout info = box(footer,true);
        text(info,getString(R.string.start),18);
        text(info,getString(R.string.steps),15);
        access = text(info,"",15);
        settings = action(info,R.string.settings,() -> startActivity(new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                Uri.parse("package:"+requireContext().getPackageName()))));
        shortcuts = box(footer,true);
        text(shortcuts,getString(R.string.common),18);
        for (Feature f : new Feature[]{Feature.TIME,Feature.STEPS,Feature.HEART,Feature.FIND,Feature.FIRMWARE})
            action(shortcuts,f.title,() -> show(1,f));
        watches = new DeviceRows();
        list.setAdapter(watches);
        session.scanChanges.observe(getViewLifecycleOwner(), ignored -> watches.update());
    }

    @Override void onSearchChanged() {
        watches.update();
    }

    @Override void refresh() {
        boolean ready = session.connected();
        status.setText(getString(session.state)+(session.address == null ? "" : " · …"+session.address.substring(12)));
        battery.setVisibility(ready ? View.VISIBLE : View.GONE);
        Integer n = session.battery;
        battery.setText(n == null ? display(session.results.get(Feature.BATTERY)) : n>100 ? getString(R.string.charging) : n+"%");
        access.setText(getString(R.string.access)+" · "+getString(granted()?R.string.allowed:R.string.required)
                +"\n"+getString(R.string.power)+" · "+getString(!granted()?R.string.unknown:enabled()?R.string.on:R.string.off)
                +(n==null?"":"\n✓ "+getString(R.string.verified)));
        settings.setVisibility(granted()?View.GONE:View.VISIBLE);
        boolean open = ready || session.state == R.string.connecting;
        scan.setText(open?R.string.disconnect:session.scanning()?R.string.stop:R.string.scan);
        scan.setEnabled(!session.locked());
        scan.setAlpha(scan.isEnabled()?1f:.5f);
        refresh.setVisibility(ready?View.VISIBLE:View.GONE);
        refresh.setEnabled(session.canRun(Feature.BATTERY));
        retry.setVisibility(!open && session.address!=null && !session.locked()?View.VISIBLE:View.GONE);
        active.setVisibility(session.current!=null?View.VISIBLE:View.GONE);
        if (session.current!=null) active.setText(getString(session.current.title)+"  ›");
        shortcuts.setVisibility(ready?View.VISIBLE:View.GONE);
        filter.setVisibility(session.scanning() || !session.nearby.isEmpty()?View.VISIBLE:View.GONE);
        watches.update();
    }

    // One vertical scroll surface. Position 0 is the controls, the last row is the help panel.
    private final class DeviceRows extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private static final int HEADER = 0, WATCH = 1, FOOTER = 2;
        private final ArrayList<DeviceSession.ScanRow> visible = new ArrayList<>();
        private String query = "";
        private int processed;
        private java.util.List<DeviceSession.ScanRow> source;

        void update() {
            String term = filter.getText().toString().trim().toLowerCase(Locale.ROOT);
            if (source != session.nearby || !query.equals(term)) {
                int count = visible.size();
                visible.clear();
                processed = 0;
                query = term;
                source = session.nearby;
                if (count > 0) notifyItemRangeRemoved(1,count);
            }
            int start = visible.size();
            while (processed < session.nearby.size()) {
                DeviceSession.ScanRow row = session.nearby.get(processed++);
                if (query.isEmpty() || (row.address+" "+row.label).toLowerCase(Locale.ROOT).contains(query))
                    visible.add(row);
            }
            if (visible.size() > start) notifyItemRangeInserted(1+start,visible.size()-start);
        }

        @Override public int getItemCount() { return visible.size()+2; }

        @Override public int getItemViewType(int position) {
            return position == 0 ? HEADER : position == visible.size()+1 ? FOOTER : WATCH;
        }

        @Override public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent,int type) {
            View view;
            if (type == WATCH) {
                Button button = new androidx.appcompat.widget.AppCompatButton(parent.getContext(),null,
                        androidx.appcompat.R.attr.borderlessButtonStyle);
                button.setGravity(Gravity.START|Gravity.CENTER_VERTICAL);
                button.setAllCaps(false);
                button.setTextSize(16);
                button.setMinHeight(dp(48));
                view = button;
            } else view = type == HEADER ? body : footer;
            view.setLayoutParams(new RecyclerView.LayoutParams(-1,-2));
            return new RecyclerView.ViewHolder(view) {};
        }

        @Override public void onBindViewHolder(RecyclerView.ViewHolder holder,int position) {
            if (getItemViewType(position) != WATCH) return;
            DeviceSession.ScanRow row = visible.get(position-1);
            String label = row.label;
            Button button = (Button)holder.itemView;
            button.setText(label.replace(" ✓"," · "+getString(R.string.pairable))+"\n"+row.address+"   ›");
            button.setOnClickListener(v -> {
                if (session.nearby != source
                        || holder.getBindingAdapterPosition() == RecyclerView.NO_POSITION) return;
                if (enabled()) session.connect(row.address);
                else toast(R.string.permission);
            });
        }
    }

    @Override public void onResume() { super.onResume(); refresh(); }
    @Override public void onStop() { session.stopScan(); super.onStop(); }
}
