package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §5 · Screen brightness. */
public final class LightExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryBrightness((now, max) -> out.result(now+" / "+max));
    }
}
