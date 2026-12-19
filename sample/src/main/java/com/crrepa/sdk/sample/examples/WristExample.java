package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §5 · Raise to wake. */
public final class WristExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            c.sendQuickView(p.choice == 1);
            return;
        }
        c.queryQuickView(out::result);
    }
}
