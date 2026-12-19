package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPTempInfo;
import com.crrepa.ble.conn.listener.CRPTempChangeListener;

/** Developer guide §6 · Temperature. */
public final class TempExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setTempChangeListener(null));
        c.setTempChangeListener(new CRPTempChangeListener() {
            @Override public void onContinueState(boolean state) {}
            @Override public void onMeasureTemp(float temp) {
                if (temp > 0) out.progress(temp+" °C");
            }
            @Override public void onMeasureState(boolean state) {
                if (!state) out.result(null);
            }
            @Override public void onContinueTemp(CRPTempInfo info) {}
        });
        c.startMeasureTemp();
    }

    @Override public void stop(CRPBleConnection c) {
        c.stopMeasureTemp();
    }
}
