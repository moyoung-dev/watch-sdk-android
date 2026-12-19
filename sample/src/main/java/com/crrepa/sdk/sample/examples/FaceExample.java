package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §8 · Watch face. */
public final class FaceExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryDisplayWatchFace(out::result);
    }
}
