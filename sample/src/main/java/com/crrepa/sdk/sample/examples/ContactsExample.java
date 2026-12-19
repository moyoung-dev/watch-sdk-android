package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §8 · Contacts. */
public final class ContactsExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryContactCount(out::result);
    }
}
