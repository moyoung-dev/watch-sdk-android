package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.type.CRPMetricSystemType;

/** Developer guide §5 · Distance units. */
public final class UnitsExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            c.sendMetricSystem(p.choice == 0 ? CRPMetricSystemType.METRIC_SYSTEM : CRPMetricSystemType.IMPERIAL_SYSTEM);
            return;
        }
        c.queryMetricSystem(type -> out.result(type == CRPMetricSystemType.METRIC_SYSTEM ? "m" : type == CRPMetricSystemType.IMPERIAL_SYSTEM ? "ft" : type));
    }
}
