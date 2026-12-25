package com.android.wm.shell.shared.bubbles.logging;

import android.util.Log;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BubbleLog {
    public static final BubbleLog INSTANCE = new BubbleLog();
    public static final String TAG = "BubbleLog";
    private static final BubbleEventHistoryLogger bubbleEventHistoryLogger;
    private static CopyOnWriteArrayList<DebugLogger> loggers;

    static {
        BubbleEventHistoryLogger bubbleEventHistoryLogger2 = new BubbleEventHistoryLogger(false, 1, null);
        bubbleEventHistoryLogger = bubbleEventHistoryLogger2;
        CopyOnWriteArrayList<DebugLogger> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList.add(bubbleEventHistoryLogger2);
        loggers = copyOnWriteArrayList;
    }

    private BubbleLog() {
    }

    public static final boolean addLogger(DebugLogger debugLogger) {
        CopyOnWriteArrayList<DebugLogger> copyOnWriteArrayList = loggers;
        if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
            Iterator<T> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (((DebugLogger) it.next()).getClass().equals(debugLogger.getClass())) {
                    Log.w(TAG, "Logger of type  " + debugLogger.getClass() + "  already registered.");
                    return false;
                }
            }
        }
        loggers.add(debugLogger);
        return true;
    }

    public static final void d(String str, Object[] objArr, String str2) {
        Iterator<DebugLogger> it = loggers.iterator();
        while (it.hasNext()) {
            DebugLogger next = it.next();
            String str3 = "Exception while logging for " + next;
            try {
                next.getClass();
                next.d(str, Arrays.copyOf(objArr, objArr.length), str2);
            } catch (Exception e) {
                Log.e(TAG, str3, e);
            }
        }
    }

    public static /* synthetic */ void d$default(String str, Object[] objArr, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        d(str, objArr, str2);
    }

    public static final void dump(PrintWriter printWriter) {
        dump$default(printWriter, null, 2, null);
    }

    public static /* synthetic */ void dump$default(PrintWriter printWriter, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "";
        }
        dump(printWriter, str);
    }

    public static final void e(String str, Object[] objArr, String str2) {
        Iterator<DebugLogger> it = loggers.iterator();
        while (it.hasNext()) {
            DebugLogger next = it.next();
            String str3 = "Exception while logging for " + next;
            try {
                next.getClass();
                next.e(str, Arrays.copyOf(objArr, objArr.length), str2);
            } catch (Exception e) {
                Log.e(TAG, str3, e);
            }
        }
    }

    public static /* synthetic */ void e$default(String str, Object[] objArr, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        e(str, objArr, str2);
    }

    public static /* synthetic */ void getBubbleEventHistoryLogger$annotations() {
    }

    public static /* synthetic */ void getLoggers$annotations() {
    }

    public static final void i(String str, Object[] objArr, String str2) {
        Iterator<DebugLogger> it = loggers.iterator();
        while (it.hasNext()) {
            DebugLogger next = it.next();
            String str3 = "Exception while logging for " + next;
            try {
                next.getClass();
                next.i(str, Arrays.copyOf(objArr, objArr.length), str2);
            } catch (Exception e) {
                Log.e(TAG, str3, e);
            }
        }
    }

    public static /* synthetic */ void i$default(String str, Object[] objArr, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        i(str, objArr, str2);
    }

    private final void logSafelyForAllLoggers(Function1 function1) {
        Iterator<DebugLogger> it = loggers.iterator();
        while (it.hasNext()) {
            DebugLogger next = it.next();
            String str = "Exception while logging for " + next;
            try {
                next.getClass();
                function1.invoke(next);
            } catch (Exception e) {
                Log.e(TAG, str, e);
            }
        }
    }

    private final void performSafely(String str, Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            Log.e(TAG, str, e);
        }
    }

    public static final void record(String str, Object[] objArr, String str2) {
        try {
            bubbleEventHistoryLogger.record(str, Arrays.copyOf(objArr, objArr.length), str2);
        } catch (Exception e) {
            Log.e(TAG, "Exception while logging for history logger", e);
        }
    }

    public static /* synthetic */ void record$default(String str, Object[] objArr, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        record(str, objArr, str2);
    }

    public static final void v(String str, Object[] objArr, String str2) {
        Iterator<DebugLogger> it = loggers.iterator();
        while (it.hasNext()) {
            DebugLogger next = it.next();
            String str3 = "Exception while logging for " + next;
            try {
                next.getClass();
                next.v(str, Arrays.copyOf(objArr, objArr.length), str2);
            } catch (Exception e) {
                Log.e(TAG, str3, e);
            }
        }
    }

    public static /* synthetic */ void v$default(String str, Object[] objArr, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        v(str, objArr, str2);
    }

    public static final void w(String str, Object[] objArr, String str2) {
        Iterator<DebugLogger> it = loggers.iterator();
        while (it.hasNext()) {
            DebugLogger next = it.next();
            String str3 = "Exception while logging for " + next;
            try {
                next.getClass();
                next.w(str, Arrays.copyOf(objArr, objArr.length), str2);
            } catch (Exception e) {
                Log.e(TAG, str3, e);
            }
        }
    }

    public static /* synthetic */ void w$default(String str, Object[] objArr, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            objArr = new Object[0];
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        w(str, objArr, str2);
    }

    public final void flush() {
        bubbleEventHistoryLogger.flush();
    }

    public final BubbleEventHistoryLogger getBubbleEventHistoryLogger() {
        return bubbleEventHistoryLogger;
    }

    public final CopyOnWriteArrayList<DebugLogger> getLoggers() {
        return loggers;
    }

    public final void setLoggers(CopyOnWriteArrayList<DebugLogger> copyOnWriteArrayList) {
        loggers = copyOnWriteArrayList;
    }

    public static final void dump(PrintWriter printWriter, String str) {
        bubbleEventHistoryLogger.dump(printWriter, str);
    }

    public static final void record(String str, Object... objArr) {
        record$default(str, objArr, null, 4, null);
    }

    public static final void record(String str) {
        record$default(str, null, null, 6, null);
    }

    public static final void d(String str, Object... objArr) {
        d$default(str, objArr, null, 4, null);
    }

    public static final void e(String str, Object... objArr) {
        e$default(str, objArr, null, 4, null);
    }

    public static final void i(String str, Object... objArr) {
        i$default(str, objArr, null, 4, null);
    }

    public static final void v(String str, Object... objArr) {
        v$default(str, objArr, null, 4, null);
    }

    public static final void w(String str, Object... objArr) {
        w$default(str, objArr, null, 4, null);
    }

    public static final void d(String str) {
        d$default(str, null, null, 6, null);
    }

    public static final void e(String str) {
        e$default(str, null, null, 6, null);
    }

    public static final void i(String str) {
        i$default(str, null, null, 6, null);
    }

    public static final void v(String str) {
        v$default(str, null, null, 6, null);
    }

    public static final void w(String str) {
        w$default(str, null, null, 6, null);
    }
}
