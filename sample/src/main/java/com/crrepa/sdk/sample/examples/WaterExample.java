package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPDrinkWaterPeriodInfo;
import com.crrepa.ble.conn.bean.CRPNewDrinkWaterPeriodInfo;
import com.crrepa.ble.conn.bean.CRPWaterIntakeInfo;
import com.crrepa.ble.conn.listener.CRPDeviceDrinkWaterListener;
import java.util.List;

/** Developer guide §7 · Hydration. */
public final class WaterExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        out.onRelease(() -> c.setDrinkWaterListener(null));
        c.setDrinkWaterListener(new CRPDeviceDrinkWaterListener() {
            @Override public void onDrinkWaterPeriod(CRPDrinkWaterPeriodInfo info) {}
            @Override public void onNewDrinkWaterPeriod(CRPNewDrinkWaterPeriodInfo info) {}
            @Override public void onDrinkWaterGoals(int ml) {
                out.result(ml+" ml");
            }
            @Override public void onTodayWaterIntake(int ml) {}
            @Override public void onWaterIntakeChange(CRPWaterIntakeInfo info) {}
            @Override public void onDeleteWaterIntake(CRPWaterIntakeInfo.WaterIntakeType type, int id) {}
            @Override public void onTodayWaterIntakeHistoryChange(List<CRPWaterIntakeInfo> list) {}
            @Override public void requestWaterIntakeHistory() {}
        });
        c.queryDrinkWaterGoals();
    }
}
