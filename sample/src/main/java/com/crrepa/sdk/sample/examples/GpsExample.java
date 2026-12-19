package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPGpsFirmwareInfo;
import com.crrepa.ble.conn.bean.CRPGpsPathInfo;
import com.crrepa.ble.conn.bean.CRPHisiliconEpoInfo;
import com.crrepa.ble.conn.listener.CRPGpsChangeListener;
import com.crrepa.ble.conn.type.CRPEpoType;
import java.util.List;

/** Developer guide §10 · GPS. */
public final class GpsExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setGpsChangeListener(null));
        c.setGpsChangeListener(new CRPGpsChangeListener() {
            @Override public void onHistoryGpsPathChange(List<Integer> timeList) {
                out.result(timeList == null ? null : timeList.size());
            }
            @Override public void onGpsPathChange(CRPGpsPathInfo info) {}
            @Override public void onLocationChanged(CRPGpsPathInfo.Location location) {}
            @Override public void onUpdateEpoChange(CRPEpoType type) {}
            @Override public void onUpdateHisiliconEpoChange(CRPHisiliconEpoInfo info) {}
            @Override public void onUpdateGpsLocationChange() {}
            @Override public void onUpdateGpsFirmware(CRPGpsFirmwareInfo info) {}
        });
        c.queryHistoryGps();
    }
}
