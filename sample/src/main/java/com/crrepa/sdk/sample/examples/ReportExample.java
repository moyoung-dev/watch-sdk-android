package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §6 · AI workout report. */
public final class ReportExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.querySupportAiTrainingReport(out::result);
    }
}
