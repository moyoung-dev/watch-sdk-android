package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §6 · AI intent recognition. */
public final class IntentExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.querySupportAiIntent(out::result);
    }
}
