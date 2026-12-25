package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class Animatable$runAnimation$2$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ AnimationState f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Ref$BooleanRef f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Animatable animatable = this.f$0;
        AnimationState animationState = this.f$1;
        Function1 function1 = this.f$2;
        Ref$BooleanRef ref$BooleanRef = this.f$3;
        AnimationScope animationScope = (AnimationScope) obj;
        SuspendAnimationKt.updateState(animationScope, animatable.getInternalState$animation_core());
        Object objClampToBounds = animatable.clampToBounds(animationScope.getValue());
        if (!Intrinsics.areEqual(objClampToBounds, animationScope.getValue())) {
            animatable.getInternalState$animation_core().setValue$animation_core(objClampToBounds);
            animationState.setValue$animation_core(objClampToBounds);
            if (function1 != null) {
                function1.invoke(animatable);
            }
            animationScope.cancelAnimation();
            ref$BooleanRef.element = true;
        } else if (function1 != null) {
            function1.invoke(animatable);
        }
        return Unit.INSTANCE;
    }
}
