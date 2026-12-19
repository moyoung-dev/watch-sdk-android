package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPSupportWorldClockInfo;
import com.crrepa.ble.conn.bean.CRPWorldClockInfo;
import com.crrepa.ble.conn.listener.CRPWorldClockListener;
import java.util.List;

/** Developer guide §8 · World clock. */
public final class WorldExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setWorldClockListener(null));
        c.setWorldClockListener(new CRPWorldClockListener() {
            @Override public void onSupportWorldClock(CRPSupportWorldClockInfo info) {
                out.result(info == null ? null : info.getMaxCount());
            }
            @Override public void onWorldClock(CRPWorldClockInfo info) {}
        });
        c.querySupportWorldClock();
    }
}
