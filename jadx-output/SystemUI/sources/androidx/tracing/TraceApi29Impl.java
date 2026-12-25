package androidx.tracing;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class TraceApi29Impl {
    public static final TraceApi29Impl INSTANCE = new TraceApi29Impl();

    public final void beginAsyncSection(String str, int i) {
        android.os.Trace.beginAsyncSection(str, i);
    }

    public final void endAsyncSection(String str, int i) {
        android.os.Trace.endAsyncSection(str, i);
    }

    public final void setCounter(String str, int i) {
        android.os.Trace.setCounter(str, i);
    }
}
