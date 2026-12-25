package com.oplus.anim.utils;

import android.util.Log;
import com.oplus.anim.EffectiveLogger;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Logger {
    public static EffectiveLogger INSTANCE = new LogcatLogger();

    public static void debug() {
        INSTANCE.getClass();
    }

    public static void setInstance(EffectiveLogger effectiveLogger) {
        INSTANCE = effectiveLogger;
    }

    public static void warning(String str) {
        ((LogcatLogger) INSTANCE).getClass();
        Set set = LogcatLogger.loggedMessages;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOG_Effective", str, null);
        set.add(str);
    }

    public static void warning(String str, Throwable th) {
        ((LogcatLogger) INSTANCE).getClass();
        Set set = LogcatLogger.loggedMessages;
        if (set.contains(str)) {
            return;
        }
        Log.w("LOG_Effective", str, th);
        set.add(str);
    }
}
