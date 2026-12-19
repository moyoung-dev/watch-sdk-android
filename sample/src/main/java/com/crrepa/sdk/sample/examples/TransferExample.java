package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPWatchFaceInfo;
import com.crrepa.ble.conn.listener.*;
import java.io.File;
import java.util.Collections;

public final class TransferExample implements CRPGalleryTransListener, CRPWatchFaceTransListener,
        CRPBleFirmwareUpgradeListener {
    public interface Events {
        void event(String callback, int value, boolean terminal);
    }

    private volatile Events events;
    public void detach() { events = (name, value, terminal) -> {}; }
    public TransferExample(Events events) { this.events = events; }

    public void gallery(CRPBleConnection c, File file) {
        c.sendGallery(Collections.singletonList(file), this);
    }

    public void face(CRPBleConnection c, File file, int platform) {
        c.sendWatchFace(new CRPWatchFaceInfo(file, CRPWatchFaceInfo.WacthFaceType.values()[platform]), this, 60);
    }

    public void upgrade(CRPBleConnection c, File file, boolean goodix) {
        c.startFirmwareUpgrade(goodix, file, this);
    }

    @Override public void onTransProgressStarting() { events.event("onTransProgressStarting",0,false); }
    @Override public void onTransProgressChanged(int percent) { events.event("onTransProgressChanged",percent,false); }
    @Override public void onTransPhotoChanged(int total, int done) { events.event("onTransPhotoChanged",done,false); }
    @Override public void onTransCompleted() { events.event("onTransCompleted",100,true); }
    @Override public void onInstallStateChange(boolean success) { events.event("onInstallStateChange",success?1:0,true); }
    @Override public void onError(int code) { events.event("onError",code,true); }
    @Override public void onFirmwareDownloadStarting() { events.event("onFirmwareDownloadStarting",0,false); }
    @Override public void onFirmwareDownloadComplete() { events.event("onFirmwareDownloadComplete",0,false); }
    @Override public void onUpgradeProgressStarting(boolean recoverable) { events.event("onUpgradeProgressStarting",0,false); }
    @Override public void onUpgradeProgressChanged(int percent, float speed) { events.event("onUpgradeProgressChanged",percent,false); }
    @Override public void onUpgradeCompleted() { events.event("onUpgradeCompleted",100,true); }
    @Override public void onUpgradeAborted() { events.event("onUpgradeAborted",0,true); }
    @Override public void onError(int code, String message) { onError(code); }
}
