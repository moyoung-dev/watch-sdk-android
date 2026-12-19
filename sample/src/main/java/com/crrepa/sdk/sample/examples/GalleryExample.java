package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPGalleryInfo;
import com.crrepa.ble.conn.listener.CRPGalleryChangeListener;
import java.util.List;

/** Developer guide §8 · Gallery. */
public final class GalleryExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setGalleryChangeListener(null));
        c.setGalleryChangeListener(new CRPGalleryChangeListener() {
            @Override public void onGalleryInfo(CRPGalleryInfo info) {
                out.result(info);
            }
            @Override public void onResult(int type, boolean success) {}
        });
        c.queryGalleryInfo();
    }
}
