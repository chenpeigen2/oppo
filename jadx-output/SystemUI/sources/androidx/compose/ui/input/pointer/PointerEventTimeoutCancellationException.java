package androidx.compose.ui.input.pointer;

import java.util.concurrent.CancellationException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PointerEventTimeoutCancellationException extends CancellationException {
    public PointerEventTimeoutCancellationException(long j) {
        super(PointerEventTimeoutCancellationException$$ExternalSyntheticOutline0.m(j, "Timed out waiting for ", " ms"));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(SuspendingPointerInputFilter_jvmAndAndroidKt.EmptyStackTraceElements);
        return this;
    }
}
