package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPHeartRateInfo;
import com.crrepa.ble.conn.bean.CRPHistoryHeartRateInfo;
import com.crrepa.ble.conn.bean.CRPMovementHeartRateInfo;
import com.crrepa.ble.conn.listener.CRPHeartRateChangeListener;
import com.crrepa.ble.conn.type.CRPHistoryDynamicRateType;
import java.util.List;

/** Developer guide §6 · Heart rate. */
public final class HeartExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setHeartRateChangeListener(null));
        c.setHeartRateChangeListener(new CRPHeartRateChangeListener() {
            @Override public void onMeasuring(int rate) { out.progress(rate+" bpm"); }
            @Override public void onOnceMeasureComplete(int rate) {
                out.result(rate+" bpm");
            }
            @Override public void onHistoryHeartRate(List<CRPHistoryHeartRateInfo> list) {}
            @Override public void onMeasureComplete(CRPHistoryDynamicRateType type, CRPHeartRateInfo info) {}
            @Override public void on24HourMeasureResult(CRPHeartRateInfo info) {}
            @Override public void onMovementMeasureResult(List<CRPMovementHeartRateInfo> list) {}
        });
        c.startMeasureOnceHeartRate();
    }

    @Override public void stop(CRPBleConnection c) {
        c.stopMeasureOnceHeartRate();
    }
}
