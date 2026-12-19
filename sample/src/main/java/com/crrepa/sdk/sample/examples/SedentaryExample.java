package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §7 · Sedentary reminder. */
public final class SedentaryExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            c.sendSedentaryReminder(p.choice == 1);
            return;
        }
        c.querySedentaryReminder(out::result);
    }
}
