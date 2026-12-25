package com.oplus.flexibletask.utils;

import android.os.SystemProperties;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class LogUtils {
    public static final boolean DEBUG_ALL = SystemProperties.getBoolean("persist.debug.flexiblewindow", true);
    public static boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public static void d(String str, int i, String str2) {
        if (DEBUG || DEBUG_ALL) {
            Log.d(str, "task " + i + " : " + str2);
        }
    }

    public static void e(String str, String str2) {
        if (DEBUG || DEBUG_ALL) {
            Log.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (DEBUG || DEBUG_ALL) {
            Log.i(str, str2);
        }
    }

    public static void v(String str, String str2) {
    }

    public static void w(String str, String str2) {
        if (DEBUG || DEBUG_ALL) {
            Log.w(str, str2);
        }
    }

    public static void d(String str, String str2) {
        if (DEBUG || DEBUG_ALL) {
            Log.d(str, str2);
        }
    }
}
