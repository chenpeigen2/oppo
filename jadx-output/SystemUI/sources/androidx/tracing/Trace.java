package androidx.tracing;

import java.lang.reflect.Method;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class Trace {
    public static final Trace INSTANCE = new Trace();
    private static final String TAG = "Trace";
    private static Method asyncTraceBeginMethod;
    private static Method asyncTraceEndMethod;
    private static Method isTagEnabledMethod;
    private static Method traceCounterMethod;

    public static final void beginAsyncSection(String str, int i) {
        TraceApi29Impl traceApi29Impl = TraceApi29Impl.INSTANCE;
        INSTANCE.getClass();
        traceApi29Impl.beginAsyncSection(truncatedTraceSectionLabel(str), i);
    }

    public static final void beginSection(String str) {
        INSTANCE.getClass();
        android.os.Trace.beginSection(truncatedTraceSectionLabel(str));
    }

    public static final void endAsyncSection(String str, int i) {
        TraceApi29Impl traceApi29Impl = TraceApi29Impl.INSTANCE;
        INSTANCE.getClass();
        traceApi29Impl.endAsyncSection(truncatedTraceSectionLabel(str), i);
    }

    public static final void setCounter(String str, int i) {
        TraceApi29Impl traceApi29Impl = TraceApi29Impl.INSTANCE;
        INSTANCE.getClass();
        traceApi29Impl.setCounter(truncatedTraceSectionLabel(str), i);
    }

    public static String truncatedTraceSectionLabel(String str) {
        String str2 = str.length() <= 127 ? str : null;
        return str2 == null ? str.substring(0, 127) : str2;
    }
}
