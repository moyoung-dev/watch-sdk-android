package com.crrepa.sdk.sample.examples;

import com.crrepa.ble.conn.CRPBleConnection;

public interface Example {
    void run(CRPBleConnection c, Input input, Output out);
    default void stop(CRPBleConnection c) {}

    interface Output {
        void result(Object value);
        void progress(String value);
        void onRelease(Runnable cleanup);
    }

    final class Input {
        public final String[] values;
        public final int choice;
        public final boolean write;

        public Input(int choice, boolean write, String... values) {
            this.choice = choice;
            this.write = write;
            this.values = values;
        }

        public Object config;

        public String text(int i, int maxBytes) {
            String value = values[i].trim();
            if (value.isEmpty() || (maxBytes > 0 && value.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > maxBytes))
                throw new IllegalArgumentException();
            return value;
        }

        public int number(int i) { return range(i,1,Integer.MAX_VALUE); }

        public int range(int i, int min, int max) {
            int n = Integer.parseInt(values[i]);
            if (n < min || n > max) throw new IllegalArgumentException();
            return n;
        }

        public byte[] key() {
            String hex = values[0];
            if (!hex.matches("[0-9a-fA-F]{12}")) throw new IllegalArgumentException();
            byte[] bytes = new byte[6];
            for (int i=0; i<6; i++) bytes[i] = (byte) Integer.parseInt(hex.substring(i*2,i*2+2),16);
            return bytes;
        }
    }
}
