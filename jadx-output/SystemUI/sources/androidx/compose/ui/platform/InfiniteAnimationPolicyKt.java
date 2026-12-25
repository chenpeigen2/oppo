package androidx.compose.ui.platform;

import androidx.compose.runtime.MonotonicFrameClockKt;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InfiniteAnimationPolicyKt {
    public static final <R> Object withInfiniteAnimationFrameNanos(Function1 function1, Continuation continuation) {
        if (continuation.getContext().get(InfiniteAnimationPolicy.Key) == null) {
            return MonotonicFrameClockKt.withFrameNanos(function1, continuation);
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
