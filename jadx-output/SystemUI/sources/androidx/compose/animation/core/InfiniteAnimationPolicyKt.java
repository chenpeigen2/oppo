package androidx.compose.animation.core;

import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.platform.InfiniteAnimationPolicy;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class InfiniteAnimationPolicyKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.animation.core.InfiniteAnimationPolicyKt$withInfiniteAnimationFrameMillis$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function1 {
        public /* synthetic */ Function1 $onFrame;

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return this.$onFrame.invoke(Long.valueOf(((Number) obj).longValue() / 1000000));
        }
    }

    public static final <R> Object withInfiniteAnimationFrameMillis(Function1 function1, Continuation continuation) {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$onFrame = function1;
        VarHandle.storeStoreFence();
        return withInfiniteAnimationFrameNanos(anonymousClass2, continuation);
    }

    public static final <R> Object withInfiniteAnimationFrameNanos(Function1 function1, Continuation continuation) {
        if (continuation.getContext().get(InfiniteAnimationPolicy.Key) == null) {
            return MonotonicFrameClockKt.withFrameNanos(function1, continuation);
        }
        Status$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
