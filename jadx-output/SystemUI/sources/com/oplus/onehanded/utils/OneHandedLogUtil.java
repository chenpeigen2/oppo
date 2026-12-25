package com.oplus.onehanded.utils;

import android.os.SystemProperties;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class OneHandedLogUtil {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    private static final String PRE_TAG = "OneHanded-->";

    public static void d(String str, String str2) {
        Log.d(PRE_TAG + str, str2);
    }

    public static void debugD(String str, String str2) {
        if (DEBUG) {
            Log.d(PRE_TAG + str, str2);
        }
    }

    public static void debugE(String str, String str2) {
        if (DEBUG) {
            Log.e(PRE_TAG + str, str2);
        }
    }

    public static void debugI(String str, String str2) {
        if (DEBUG) {
            Log.i(PRE_TAG + str, str2);
        }
    }

    public static void debugV(String str, String str2) {
    }

    public static void debugW(String str, String str2) {
        if (DEBUG) {
            Log.w(PRE_TAG + str, str2);
        }
    }

    public static void e(String str, String str2) {
        Log.e(PRE_TAG + str, str2);
    }

    public static void i(String str, String str2) {
        Log.i(PRE_TAG + str, str2);
    }

    public static void v(String str, String str2) {
    }

    public static void w(String str, String str2) {
        Log.w(PRE_TAG + str, str2);
    }
}
