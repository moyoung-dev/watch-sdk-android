package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPReplyAppReceiveMessageInfo;
import com.crrepa.ble.conn.bean.CRPReplyAppConfigInfo;
import com.crrepa.ble.conn.bean.CRPReplyAppQuickReplyConfigInfo;
import com.crrepa.ble.conn.bean.CRPReplyAppQuickReplyInfo;
import com.crrepa.ble.conn.bean.CRPReplyAppSendMessageInfo;
import com.crrepa.ble.conn.listener.CRPReplyAppListener;
import com.crrepa.ble.conn.type.CRPBleRecordingType;
import com.crrepa.ble.conn.type.CRPReplyAppType;
import java.util.List;

/** Developer guide §7 · ReplyApp. */
public final class ReplyExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            if (!(p.config instanceof CRPReplyAppConfigInfo)) throw new IllegalArgumentException();
            CRPReplyAppConfigInfo info = (CRPReplyAppConfigInfo)p.config;
            CRPReplyAppType app = CRPReplyAppType.fromValue(p.number(0));
            if (!info.isSupported() || app == null || info.getSupportAppList() == null
                    || !info.getSupportAppList().contains(app)) throw new IllegalArgumentException();
            c.sendReplyAppMessage(new CRPReplyAppReceiveMessageInfo(app,
                    p.text(1,info.getContactNameMaxLength()),p.text(2,info.getReceiveMsgLength())));
            return;
        }
        out.onRelease(() -> c.setReplyAppListener(null));
        c.setReplyAppListener(new CRPReplyAppListener() {
            @Override public void onConfig(CRPReplyAppConfigInfo configInfo) {
                out.result(configInfo);
            }
            @Override public void onSubscribeMessage(CRPReplyAppType appType, boolean subscribed) {}
            @Override public void onActivateRecording(CRPReplyAppType appType) {}
            @Override public void onStartRecording(CRPReplyAppType appType, byte[] bytes) {}
            @Override public void onStopRecording(CRPReplyAppType appType, CRPBleRecordingType type) {}
            @Override public void onSendMessage(CRPReplyAppSendMessageInfo info) {}
            @Override public void onCancel(CRPReplyAppType appType) {}
            @Override public void onQuickReplyConfig(CRPReplyAppQuickReplyConfigInfo config) {}
            @Override public void onQuickReply(CRPReplyAppType appType, List<CRPReplyAppQuickReplyInfo> list) {}
        });
        c.queryReplyAppConfig();
    }
}
