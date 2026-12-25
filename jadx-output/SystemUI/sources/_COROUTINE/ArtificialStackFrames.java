package _COROUTINE;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ArtificialStackFrames {
    public final StackTraceElement coroutineBoundary() {
        return CoroutineDebuggingKt.access$artificialFrame("_BOUNDARY", new Exception());
    }

    public final StackTraceElement coroutineCreation() {
        return CoroutineDebuggingKt.access$artificialFrame("_CREATION", new Exception());
    }
}
