package kotlinx.atomicfu;

import kotlinx.atomicfu.TraceBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class AtomicFU {
    public static final <T> AtomicRef atomic(T t) {
        return atomic(t, TraceBase.None.INSTANCE);
    }

    public static final <T> AtomicRef atomic(T t, TraceBase traceBase) {
        return new AtomicRef(t, traceBase);
    }

    public static final AtomicInt atomic(int i, TraceBase traceBase) {
        return new AtomicInt(i, traceBase);
    }

    public static final AtomicInt atomic(int i) {
        return atomic(i, (TraceBase) TraceBase.None.INSTANCE);
    }

    public static final AtomicLong atomic(long j, TraceBase traceBase) {
        return new AtomicLong(j, traceBase);
    }

    public static final AtomicLong atomic(long j) {
        return atomic(j, TraceBase.None.INSTANCE);
    }

    public static final AtomicBoolean atomic(boolean z, TraceBase traceBase) {
        return new AtomicBoolean(z, traceBase);
    }

    public static final AtomicBoolean atomic(boolean z) {
        return atomic(z, TraceBase.None.INSTANCE);
    }
}
