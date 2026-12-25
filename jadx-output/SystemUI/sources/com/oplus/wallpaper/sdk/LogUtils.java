package com.oplus.wallpaper.sdk;

import android.os.SystemProperties;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LogUtils {
    protected static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String TAG = "WallpaperSetter.";

    public static void debugD(String str, String str2, Throwable th) {
        if (DEBUG) {
            Log.d(TAG + str, str2, th);
        }
    }

    public static void debugE(String str, String str2) {
        Log.e(TAG + str, str2);
    }

    public static void debugI(String str, String str2) {
        Log.i(TAG + str, str2);
    }

    public static void debugV(String str, String str2) {
    }

    public static void debugW(String str, String str2) {
        Log.w(str, str2);
    }

    public static void debugD(String str, String str2) {
        if (DEBUG) {
            Log.d(TAG + str, str2);
        }
    }
}
