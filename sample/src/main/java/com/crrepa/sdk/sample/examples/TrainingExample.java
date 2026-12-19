package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPHistoryTrainingInfo;
import com.crrepa.ble.conn.bean.CRPPerformanceInsightsInfo;
import com.crrepa.ble.conn.bean.CRPTrainingInfo;
import com.crrepa.ble.conn.bean.CRPTrainingRealtimeInfo;
import com.crrepa.ble.conn.listener.CRPTrainingChangeListener;
import java.util.List;

/** Developer guide §6 · Workouts. */
public final class TrainingExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setTrainingListener(null));
        c.setTrainingListener(new CRPTrainingChangeListener() {
            @Override public void onHistoryTrainingChange(List<CRPHistoryTrainingInfo> list) {
                out.result(list == null ? null : list.size());
            }
            @Override public void onTrainingChange(CRPTrainingInfo info) {}
            @Override public void onRealtimeTrainingChange(CRPTrainingRealtimeInfo info) {}
            @Override public void onPerformanceInsightsChange(CRPPerformanceInsightsInfo info) {}
        });
        c.queryHistoryTraining();
    }
}
