package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class TransitionKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Transition f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Transition transition = this.f$0;
                Transition transition2 = (Transition) this.f$1;
                transition.addTransition$animation_core(transition2);
                TransitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1 transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1 = new TransitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1(1);
                transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1.$this_createDeferredAnimation$inlined = transition;
                transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1.$lazyAnim$inlined = transition2;
                VarHandle.storeStoreFence();
                return transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1;
            case 1:
                Transition transition3 = this.f$0;
                Transition.DeferredAnimation deferredAnimation = (Transition.DeferredAnimation) this.f$1;
                TransitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1 transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$12 = new TransitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1(0);
                transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$12.$this_createDeferredAnimation$inlined = transition3;
                transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$12.$lazyAnim$inlined = deferredAnimation;
                VarHandle.storeStoreFence();
                return transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$12;
            default:
                Transition transition4 = this.f$0;
                Transition.TransitionAnimationState transitionAnimationState = (Transition.TransitionAnimationState) this.f$1;
                transition4.addAnimation$animation_core(transitionAnimationState);
                TransitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1 transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$13 = new TransitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$1(2);
                transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$13.$this_createDeferredAnimation$inlined = transition4;
                transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$13.$lazyAnim$inlined = transitionAnimationState;
                VarHandle.storeStoreFence();
                return transitionKt$createDeferredAnimation$lambda$1$0$$inlined$onDispose$13;
        }
    }
}
