package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPOfflineMapConfigInfo;
import com.crrepa.ble.conn.listener.CRPOfflineMapListener;
import java.util.Arrays;
import java.util.List;

/** Developer guide §10 · Offline maps. */
public final class MapExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setOfflineMapListener(null));
        c.setOfflineMapListener(new CRPOfflineMapListener() {
            @Override public void onMapsConfig(CRPOfflineMapConfigInfo info) {
                out.result(info == null ? null : info.getAvailableSize()+" B · "+Arrays.toString(info.getScales()));
            }
        });
        c.queryOfflineMapConfig();
    }
}
