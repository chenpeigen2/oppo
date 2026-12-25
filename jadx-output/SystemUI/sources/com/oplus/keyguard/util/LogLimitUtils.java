package com.oplus.keyguard.util;

import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LogLimitUtils {
    private static final String TAG = "LogLimitUtils";
    public static final LogLimitUtils INSTANCE = new LogLimitUtils();
    private static final ConcurrentHashMap<String, Long> logTimestamps = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Integer> logCounts = new ConcurrentHashMap<>();

    public static final boolean canLog(String str, long j, int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap<String, Long> concurrentHashMap = logTimestamps;
        Long l = concurrentHashMap.get(str);
        if (l == null) {
            l = 0L;
        }
        long jLongValue = l.longValue();
        ConcurrentHashMap<String, Integer> concurrentHashMap2 = logCounts;
        Integer num = concurrentHashMap2.get(str);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue();
        if (jCurrentTimeMillis - jLongValue >= j) {
            concurrentHashMap.put(str, Long.valueOf(jCurrentTimeMillis));
            concurrentHashMap2.put(str, 1);
            return true;
        }
        if (iIntValue >= i) {
            return false;
        }
        concurrentHashMap2.put(str, Integer.valueOf(iIntValue + 1));
        return true;
    }

    public static final void logDebug(String str, String str2, long j, int i) {
        if (canLog(str, j, i)) {
            Log.d(str, str2);
        }
    }

    public static final void logError(String str, String str2, Throwable th, long j, int i) {
        if (canLog(str, j, i)) {
            if (th != null) {
                Log.e(str, str2, th);
            } else {
                Log.e(str, str2);
            }
        }
    }

    public static final void logWarning(String str, String str2, long j, int i) {
        if (canLog(str, j, i)) {
            Log.w(str, str2);
        }
    }
}
