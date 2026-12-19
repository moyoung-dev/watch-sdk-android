package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §5 · Battery. */
public final class BatteryExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryDeviceBattery();
    }
}
