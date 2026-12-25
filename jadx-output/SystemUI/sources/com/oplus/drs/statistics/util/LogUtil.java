package com.oplus.drs.statistics.util;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class LogUtil {
    public static boolean isDebug;

    public static void d(String str, String str2) {
        if (isDebug) {
            Log.d("OplusTrack-".concat(str), str2);
        }
    }

    public static void e(String str, String str2) {
        Log.e("OplusTrack-".concat(str), str2);
    }

    public static void i(String str, String str2) {
        if (isDebug) {
            Log.i("OplusTrack-".concat(str), str2);
        }
    }

    public static void setDebug(boolean z) {
        isDebug = z;
    }

    public static void w(String str, String str2) {
        Log.w("OplusTrack-".concat(str), str2);
    }
}
