package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPCustomMessageInfo;
import com.crrepa.ble.conn.bean.CRPCustomMessageConfigInfo;
import com.crrepa.ble.conn.bean.CRPCustomMessageRegisterInfo;
import com.crrepa.ble.conn.callback.CRPCustomMessageCallback;

/** Developer guide §7 · Custom messages. */
public final class CustomExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            if (!(p.config instanceof CRPCustomMessageConfigInfo)) throw new IllegalArgumentException();
            CRPCustomMessageConfigInfo info = (CRPCustomMessageConfigInfo)p.config;
            c.sendCustomMessage(new CRPCustomMessageInfo(p.range(0,129,254),
                    p.text(1,info.getTitleMaxLen()),p.text(2,info.getContentMaxLen())));
            return;
        }
        c.queryCustomMessageConfig(new CRPCustomMessageCallback() {
            @Override public void onConfig(CRPCustomMessageConfigInfo info) {
                out.result(info);
            }
            @Override public void onRegisterSuccess(int echoCmd, int status, int count) {}
            @Override public void onRegisterError(int echoCmd, int errorCode) {}
            @Override public void onRegisterEntry(int totalCount, int startIndex, CRPCustomMessageRegisterInfo info) {}
        });
    }
}
