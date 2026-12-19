package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.type.CRPTimeSystemType;

/** Developer guide §5 · Time format. */
public final class ClockExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            c.sendTimeSystem(p.choice == 0 ? CRPTimeSystemType.TIME_SYSTEM_12 : CRPTimeSystemType.TIME_SYSTEM_24);
            return;
        }
        c.queryTimeSystem(type -> out.result(type == CRPTimeSystemType.TIME_SYSTEM_12 ? "12 h" : type == CRPTimeSystemType.TIME_SYSTEM_24 ? "24 h" : type));
    }
}
