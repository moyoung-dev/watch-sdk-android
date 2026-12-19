package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.callback.CRPDeviceBondStateCallback;

/** Developer guide §5 · Pairing. */
public final class PairExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.createBond(p.key(), state -> {
            if (state == CRPDeviceBondStateCallback.BONDING) out.progress("BONDING");
            else out.result(state == CRPDeviceBondStateCallback.BONDED ? "BONDED" : "UNBONDED");
        });
    }
}
