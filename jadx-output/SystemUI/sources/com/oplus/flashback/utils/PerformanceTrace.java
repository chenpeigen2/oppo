package com.oplus.flashback.utils;

import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class PerformanceTrace {
    public static final HashMap record = new HashMap();
    public static Long sThreshold = 1000000000L;

    public static void begin() {
        record.put(getThreadId(), Long.valueOf(System.nanoTime()));
    }

    public static void end() {
        Long l = (Long) record.get(getThreadId());
        if (l == null || System.nanoTime() - l.longValue() < sThreshold.longValue()) {
            return;
        }
        LogUtils.i("Trace", Thread.getAllStackTraces().toString());
    }

    private static Long getThreadId() {
        return Long.valueOf(Thread.currentThread().getId());
    }
}
