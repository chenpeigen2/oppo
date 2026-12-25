package com.coui.appcompat.log;

import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class COUILog {
    public static int LOG_LEVEL;
    public static final boolean LOG_DEBUG = Log.isLoggable("COUI", 3);
    public static final boolean LOG_INFO = Log.isLoggable("COUI", 4);
    public static final boolean LOG_WARN = Log.isLoggable("COUI", 5);
    public static final boolean LOG_ERROR = Log.isLoggable("COUI", 6);

    static {
        Log.isLoggable("COUI", 7);
        LOG_LEVEL = 4;
    }

    public static void d(String str, String str2) {
        if (LOG_LEVEL <= 3 || Log.isLoggable(str, 3) || LOG_DEBUG) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (LOG_LEVEL <= 6 || Log.isLoggable(str, 6) || LOG_ERROR) {
            Log.e(str, str2);
        }
    }

    public static int getCOUILogLevel() {
        return LOG_LEVEL;
    }

    public static void i(String str, String str2) {
        if (LOG_LEVEL <= 4 || Log.isLoggable(str, 4) || LOG_INFO) {
            Log.i(str, str2);
        }
    }

    public static void setCOUILogLevel(int i) {
        LOG_LEVEL = i;
    }

    public static void w(String str, String str2) {
        if (LOG_LEVEL <= 5 || Log.isLoggable(str, 5) || LOG_WARN) {
            Log.w(str, str2);
        }
    }

    public static void d(boolean z, String str) {
        if (z) {
            Log.d("COUIPageIndicator", str);
        }
    }
}
