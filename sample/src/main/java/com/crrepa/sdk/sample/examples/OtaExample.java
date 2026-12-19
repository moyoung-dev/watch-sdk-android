package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §9 · Firmware update. */
public final class OtaExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryDeviceDfuStatus(out::result);
    }
}
