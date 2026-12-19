package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPBloodOxygenInfo;
import com.crrepa.ble.conn.bean.CRPHistoryBloodOxygenInfo;
import com.crrepa.ble.conn.listener.CRPBloodOxygenChangeListener;
import java.util.List;

/** Developer guide §6 · Blood oxygen · SpO₂. */
public final class OxygenExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setBloodOxygenChangeListener(null));
        c.setBloodOxygenChangeListener(new CRPBloodOxygenChangeListener() {
            @Override public void onContinueState(boolean state) {}
            @Override public void onTimingMeasure(int interval) {}
            @Override public void onBloodOxygen(int bloodOxygen) {
                out.result(bloodOxygen+"%");
            }
            @Override public void onHistoryBloodOxygen(List<CRPHistoryBloodOxygenInfo> list) {}
            @Override public void onContinueBloodOxygen(CRPBloodOxygenInfo info) {}
        });
        c.startMeasureBloodOxygen();
    }

    @Override public void stop(CRPBleConnection c) {
        c.stopMeasureBloodOxygen();
    }
}
