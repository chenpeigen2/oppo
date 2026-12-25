package com.heytap.accessory.logging;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SdkLog {
    public static void d(String str, String str2) {
        Log.d("AF.SDK." + str, str2);
    }

    public static void e(String str, String str2) {
        Log.e("AF.SDK." + str, str2);
    }

    public static void i(String str, String str2) {
        Log.i("AF.SDK." + str, str2);
    }

    public static void w(String str, String str2) {
        Log.w("AF.SDK." + str, str2);
    }

    public static void e(String str, String str2, Throwable th) {
        Log.e("AF.SDK." + str, str2, th);
    }

    public static void w(String str, String str2, Throwable th) {
        Log.w("AF.SDK." + str, str2, th);
    }

    public static void e(String str, Throwable th) {
        Log.e("AF.SDK", str, th);
    }
}
