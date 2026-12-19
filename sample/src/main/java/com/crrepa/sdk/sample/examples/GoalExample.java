package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

/** Developer guide §5 · Step goal. */
public final class GoalExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            c.sendGoalSteps(p.number(0));
            return;
        }
        c.queryGoalStep(out::result);
    }
}
