package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.bean.CRPMessagingAppMessageInfo;
import com.crrepa.ble.conn.type.CRPMessagingAppMessageType;
import com.crrepa.ble.conn.type.CRPMessagingAppType;
import com.crrepa.ble.conn.bean.CRPMessagingAppAudioRequest;
import com.crrepa.ble.conn.bean.CRPMessagingAppConfigInfo;
import com.crrepa.ble.conn.bean.CRPMessagingAppLoginInfo;
import com.crrepa.ble.conn.bean.CRPMessagingAppQuickReplyConfigInfo;
import com.crrepa.ble.conn.bean.CRPMessagingAppQuickReplyInfo;
import com.crrepa.ble.conn.bean.CRPMessagingAppRecordingContext;
import com.crrepa.ble.conn.bean.CRPMessagingAppReplyRequest;
import com.crrepa.ble.conn.listener.CRPMessagingAppListener;
import com.crrepa.ble.conn.type.CRPBleRecordingType;
import java.util.List;

/** Developer guide §7 · MessagingApp. */
public final class MessagingExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        if (p.write) {
            if (!(p.config instanceof CRPMessagingAppConfigInfo)) throw new IllegalArgumentException();
            CRPMessagingAppConfigInfo info = (CRPMessagingAppConfigInfo)p.config;
            int app = p.range(0,0,255);
            if (!CRPMessagingAppType.isSupported(app,info) || info.getMaxMessageCountPerApp() <= 0
                    || info.getMaxMessageBytes() <= 0 || info.getMaxContactNameBytes() <= 0
                    || (info.getTypeMask() & CRPMessagingAppMessageType.CAPABILITY_TEXT) == 0)
                throw new IllegalArgumentException();
            c.sendMessagingAppMessages(app,java.util.Collections.singletonList(new CRPMessagingAppMessageInfo(
                    CRPMessagingAppMessageType.TEXT,System.currentTimeMillis(),true,true,"sample",
                    p.text(1,info.getMaxContactNameBytes()),p.text(2,info.getMaxMessageBytes()))));
            return;
        }
        out.onRelease(() -> c.setMessagingAppListener(null));
        c.setMessagingAppListener(new CRPMessagingAppListener() {
            @Override public void onConfig(CRPMessagingAppConfigInfo info) {
                out.result(info);
            }
            @Override public void onLoginInfo(CRPMessagingAppLoginInfo info) {}
            @Override public void onBindingRequested(int appType) {}
            @Override public void onLogoutRequested(int appType) {}
            @Override public void onQuickReplyConfig(CRPMessagingAppQuickReplyConfigInfo info) {}
            @Override public void onQuickReplies(List<CRPMessagingAppQuickReplyInfo> replies) {}
            @Override public void onMessagePageChanged(int appType, boolean entered, long cursorTimestampMs) {}
            @Override public void onReplyRequested(CRPMessagingAppReplyRequest request) {}
            @Override public void onRecordingRequested(CRPMessagingAppRecordingContext context) {}
            @Override public void onRecordingData(CRPMessagingAppRecordingContext context, byte[] data) {}
            @Override public void onRecordingCompleted(CRPMessagingAppRecordingContext context, CRPBleRecordingType recordingType) {}
            @Override public void onRecordingTerminated(CRPMessagingAppRecordingContext context) {}
            @Override public void onAudioDataRequested(CRPMessagingAppAudioRequest request) {}
        });
        c.queryMessagingAppConfig();
    }
}
