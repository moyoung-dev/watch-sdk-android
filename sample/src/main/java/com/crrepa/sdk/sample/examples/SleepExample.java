package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPNapSleepInfo;
import com.crrepa.ble.conn.bean.CRPSleepInfo;
import com.crrepa.ble.conn.listener.CRPSleepChangeListener;
import com.crrepa.ble.conn.type.CRPHistoryDay;
import java.util.List;

/** Developer guide §6 · Sleep. */
public final class SleepExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setSleepChangeListener(null));
        c.setSleepChangeListener(new CRPSleepChangeListener() {
            @Override public void onSleepChange(CRPSleepInfo info) {
                out.result(info == null ? null : info.getTotalTime()+" min");
            }
            @Override public void onHistorySleepChange(CRPHistoryDay historyDay, CRPSleepInfo info) {}
            @Override public void onHistoryNapSleepChange(CRPHistoryDay historyDay, List<CRPNapSleepInfo> list) {}
        });
        c.syncSleep();
    }
}
