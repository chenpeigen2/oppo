package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class InfiniteTransitionKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ InfiniteTransition f$0;
    public /* synthetic */ InfiniteTransition.TransitionAnimationState f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InfiniteTransition infiniteTransition = this.f$0;
        InfiniteTransition.TransitionAnimationState transitionAnimationState = this.f$1;
        infiniteTransition.addAnimation$animation_core(transitionAnimationState);
        InfiniteTransitionKt$animateValue$lambda$2$0$$inlined$onDispose$1 infiniteTransitionKt$animateValue$lambda$2$0$$inlined$onDispose$1 = new InfiniteTransitionKt$animateValue$lambda$2$0$$inlined$onDispose$1();
        infiniteTransitionKt$animateValue$lambda$2$0$$inlined$onDispose$1.$this_animateValue$inlined = infiniteTransition;
        infiniteTransitionKt$animateValue$lambda$2$0$$inlined$onDispose$1.$transitionAnimation$inlined = transitionAnimationState;
        VarHandle.storeStoreFence();
        return infiniteTransitionKt$animateValue$lambda$2$0$$inlined$onDispose$1;
    }
}
