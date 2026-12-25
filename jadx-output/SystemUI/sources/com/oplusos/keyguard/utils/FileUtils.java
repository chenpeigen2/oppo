package com.oplusos.keyguard.utils;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.FileInputStream;
import java.io.IOException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class FileUtils {
    public static void closeFd(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
        if (parcelFileDescriptor != null) {
            try {
                parcelFileDescriptor.close();
            } catch (IOException e) {
                KgdLogUtil.w("FileUtils", "getBitmapFromUri, close ParcelFileDescriptor; exception " + e);
            }
        }
    }

    public static void closeInputStream(FileInputStream fileInputStream) throws IOException {
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e) {
                KgdLogUtil.w("FileUtils", "getBitmapFromUri, close FileInputStream; exception " + e);
            }
        }
    }

    public static Bitmap getBitmapFromFile(Resources resources, int i, BitmapFactory.Options options) {
        if (i == 0) {
            return null;
        }
        try {
            return BitmapFactory.decodeResource(resources, i, options);
        } catch (Exception e) {
            if (!LogUtil.getNormalDebug()) {
                return null;
            }
            KgdLogUtil.d("FileUtils", "getBitmapFromFile e = " + e.getMessage());
            return null;
        }
    }
}
