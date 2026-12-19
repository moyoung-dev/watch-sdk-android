package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPBloodPressureInfo;
import com.crrepa.ble.conn.bean.CRPHistoryBloodPressureInfo;
import com.crrepa.ble.conn.listener.CRPBloodPressureChangeListener;
import java.util.List;

/** Developer guide §6 · Blood pressure. */
public final class PressureExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setBloodPressureChangeListener(null));
        c.setBloodPressureChangeListener(new CRPBloodPressureChangeListener() {
            @Override public void onContinueState(boolean state) {}
            @Override public void onBloodPressureChange(int sbp, int dbp) {
                out.result(sbp+"/"+dbp+" mmHg");
            }
            @Override public void onHistoryBloodPressure(List<CRPHistoryBloodPressureInfo> list) {}
            @Override public void onContinueBloodPressure(CRPBloodPressureInfo info) {}
        });
        c.startMeasureBloodPressure();
    }

    @Override public void stop(CRPBleConnection c) {
        c.stopMeasureBloodPressure();
    }
}
