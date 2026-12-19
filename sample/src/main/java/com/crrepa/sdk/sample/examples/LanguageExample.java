package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;
import java.util.Arrays;

/** Developer guide §5 · Watch language. */
public final class LanguageExample implements Example {
    @Override public void run(CRPBleConnection c, Input p, Output out) {
        c.queryDeviceLanguage((type, available) -> out.result(type+" / "+Arrays.toString(available)));
    }
}
