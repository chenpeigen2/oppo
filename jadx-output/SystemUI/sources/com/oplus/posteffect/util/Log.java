package com.oplus.posteffect.util;

import android.os.SystemProperties;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Log {
    public static boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);

    public static void d(String str, String str2) {
        if (DEBUG) {
            android.util.Log.d("BlurApp_1.0.52-".concat(str), str2);
        }
    }

    public static void e(String str, String str2) {
        android.util.Log.e("BlurApp_1.0.52-".concat(str), str2);
    }

    public static void i(String str, String str2) {
        android.util.Log.i("BlurApp_1.0.52-".concat(str), str2);
    }

    public static void w(String str, String str2) {
        android.util.Log.w("BlurApp_1.0.52-".concat(str), str2);
    }

    public static void e(String str, String str2, Throwable th) {
        android.util.Log.e("BlurApp_1.0.52-".concat(str), str2, th);
    }
}
