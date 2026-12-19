package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPStepInfo;
import com.crrepa.ble.conn.listener.CRPStepChangeListener;
import com.crrepa.ble.conn.type.CRPHistoryDay;
import java.util.List;

/** Developer guide §6 · Activity and steps. */
public final class StepsExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setStepChangeListener(null));
        c.setStepChangeListener(new CRPStepChangeListener() {
            @Override public void onStepChange(CRPStepInfo info) {
                out.result(info == null ? null : info.getSteps()+" · "+info.getDistance()+" m · "+info.getCalories()+" kcal");
            }
            @Override public void onHistoryStepChange(CRPHistoryDay historyDay, CRPStepInfo info) {}
        });
        c.syncStep();
    }
}
