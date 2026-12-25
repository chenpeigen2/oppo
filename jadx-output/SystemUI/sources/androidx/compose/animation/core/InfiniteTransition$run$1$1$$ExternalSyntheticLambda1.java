package androidx.compose.animation.core;

import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InfiniteTransition$run$1$1$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ CoroutineScope f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Float.valueOf(SuspendAnimationKt.getDurationScale(this.f$0.getCoroutineContext()));
    }
}
