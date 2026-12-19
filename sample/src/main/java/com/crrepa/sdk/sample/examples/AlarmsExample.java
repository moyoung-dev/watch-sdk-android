package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPAlarmInfo;
import com.crrepa.ble.conn.callback.CRPAlarmCallback;
import java.util.List;

/** Developer guide §7 · Alarms. */
public final class AlarmsExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            if (p.choice != 1) throw new IllegalArgumentException();
            c.sendNewAlarm(new CRPAlarmInfo(p.range(0,0,7),p.range(1,0,23),p.range(2,0,59),
                    CRPAlarmInfo.EVERYDAY,true));
            return;
        }
        CRPAlarmCallback callback = new CRPAlarmCallback() {
            @Override public void onAlarmList(List<CRPAlarmInfo> list) {
                out.result(list == null ? null : list.size());
            }
            @Override public void onNewAlarmList(List<CRPAlarmInfo> list) {
                out.result(list == null ? null : list.size());
            }
        };
        if (p.choice == 1) c.queryAllNewAlarm(callback);
        else c.queryAllAlarm(callback);
    }
}
