package kotlin.coroutines.jvm.internal;

import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DebugProbesKt {
    public static final <T> Continuation probeCoroutineCreated(Continuation continuation) {
        return continuation;
    }

    public static final void probeCoroutineResumed(Continuation continuation) {
    }

    public static final void probeCoroutineSuspended(Continuation continuation) {
    }
}
