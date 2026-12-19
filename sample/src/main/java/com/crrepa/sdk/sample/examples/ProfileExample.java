package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPUserInfo;

/** Developer guide §5 · User profile. */
public final class ProfileExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.sendUserInfo(new CRPUserInfo(p.number(0), p.number(1), p.choice, p.number(2)));
    }
}
