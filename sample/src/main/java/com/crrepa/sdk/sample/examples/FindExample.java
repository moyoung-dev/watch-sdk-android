package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §7 · Find watch. */
public final class FindExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.findDevice();
    }
}
