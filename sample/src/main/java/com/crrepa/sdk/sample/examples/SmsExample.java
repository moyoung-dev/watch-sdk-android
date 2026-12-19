package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPMessageInfo;
import com.crrepa.ble.conn.type.CRPBleMessageType;

/** Developer guide §7 · Push SMS. */
public final class SmsExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.sendMessage(new CRPMessageInfo(p.values[0], CRPBleMessageType.MESSAGE_SMS, p.number(1), p.choice >= 2, p.choice % 2 != 0));
    }
}
