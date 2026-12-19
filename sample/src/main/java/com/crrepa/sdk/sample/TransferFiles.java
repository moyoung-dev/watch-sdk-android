package com.crrepa.sdk.sample;

import android.graphics.*;
import com.crrepa.ble.conn.bean.CRPGalleryInfo;
import java.io.*;

final class TransferFiles {
    private static final long MAX_PIXELS = 1024L * 1024;

    static boolean fits(int w, int h, int targetWidth, int targetHeight) {
        return w > 0 && h > 0 && w <= targetWidth && h <= targetHeight && (long)w*h <= MAX_PIXELS;
    }

    // Reject incompatible originals instead of asking the SDK to decode arbitrary camera images.
    static void validate(File file, CRPGalleryInfo info) throws IOException {
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getPath(),bounds);
        if (info == null || !fits(bounds.outWidth,bounds.outHeight,info.getWidth(),info.getHeight()))
            throw new IOException("Image dimensions");
        Bitmap test = BitmapFactory.decodeFile(file.getPath());
        if (test == null) throw new IOException("Invalid image");
        test.recycle();
    }

    static void delete(File file) {
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) for (File child : children) delete(child);
        }
        file.delete();
    }
}
