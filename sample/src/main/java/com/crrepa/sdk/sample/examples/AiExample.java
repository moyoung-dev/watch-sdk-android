package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import com.crrepa.ble.conn.callback.CRPAiCallback;
import java.util.Arrays;

/** Developer guide §10 · AI chat. */
public final class AiExample implements Example {
    public static final class Capabilities {
        public String provider = "—", models = "—";
        public boolean chat, streaming;
    }

    @Override public void run(CRPBleConnection c, Input p, Output out) {
        Capabilities info = new Capabilities();
        c.querySupportAi(new CRPAiCallback() {
            @Override public void onSupportAiModelProvider(byte provider) {
                info.provider = provider == AI_MODEL_PROVIDER_MOYOUNG ? "MoYoung" :
                        provider == AI_MODEL_PROVIDER_AFLASH ? "AFlash" :
                        provider == AI_MODEL_PROVIDER_HUAQIAO ? "HuaQiao" : String.valueOf(provider);
            }
            @Override public void onSupportAiModel(byte[] modelArray) {
                if (modelArray != null) info.models = Arrays.toString(modelArray);
            }
            @Override public void onSupportAiFeature(byte[] features, boolean streamChat) {
                if (features != null) for (byte feature : features)
                    if (feature == AI_FEATURE_CHAT) info.chat = true;
                info.streaming = info.chat && streamChat;
                out.result(info);
            }
        });
    }
}
