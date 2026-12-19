package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §9 · Firmware version. */
public final class FirmwareExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryFrimwareVersion(out::result);
    }
}
