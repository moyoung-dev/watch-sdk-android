package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import java.util.List;

/** Developer guide §6 · Stress. */
public final class StressExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryAllDayStress(0, info -> out.result(info == null ? null : info.getList()));
    }
}
