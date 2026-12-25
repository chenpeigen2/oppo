package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InfiniteTransitionKt$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ InfiniteRepeatableSpec f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object obj = this.f$0;
        InfiniteTransition.TransitionAnimationState transitionAnimationState = this.f$1;
        Object obj2 = this.f$2;
        InfiniteRepeatableSpec infiniteRepeatableSpec = this.f$3;
        if (!Intrinsics.areEqual(obj, transitionAnimationState.getInitialValue$animation_core()) || !Intrinsics.areEqual(obj2, transitionAnimationState.getTargetValue$animation_core())) {
            transitionAnimationState.updateValues$animation_core(obj, obj2, infiniteRepeatableSpec);
        }
        return Unit.INSTANCE;
    }
}
