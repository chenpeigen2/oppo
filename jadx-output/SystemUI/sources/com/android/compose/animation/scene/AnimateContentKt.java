package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class AnimateContentKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.animation.scene.AnimateContentKt$animateContent$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ MutableSceneTransitionLayoutStateImpl $layoutState;
        final /* synthetic */ OneOffAnimation $oneOffAnimation;
        final /* synthetic */ float $targetProgress;
        final /* synthetic */ TransitionState.Transition $transition;
        float F$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TransitionState.Transition transition, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, OneOffAnimation oneOffAnimation, float f, Continuation continuation) {
            super(1, continuation);
            this.$transition = transition;
            this.$layoutState = mutableSceneTransitionLayoutStateImpl;
            this.$oneOffAnimation = oneOffAnimation;
            this.$targetProgress = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new AnonymousClass2(this.$transition, this.$layoutState, this.$oneOffAnimation, this.$targetProgress, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0092, code lost:
        
            if (androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r3, r7, null, r11, 8) != r0) goto L27;
         */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L28
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L17
                java.lang.Object r11 = r11.L$0
                com.android.compose.animation.scene.content.state.TransitionState$Transition r11 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r11
                kotlin.ResultKt.throwOnFailure(r12)
                goto L95
            L17:
                java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
                r11 = 0
                return r11
            L1e:
                float r1 = r11.F$0
                java.lang.Object r3 = r11.L$0
                com.android.compose.animation.scene.content.state.TransitionState$Transition r3 = (com.android.compose.animation.scene.content.state.TransitionState.Transition) r3
                kotlin.ResultKt.throwOnFailure(r12)
                goto L58
            L28:
                kotlin.ResultKt.throwOnFailure(r12)
                com.android.compose.animation.scene.content.state.TransitionState$Transition r12 = r11.$transition
                com.android.compose.animation.scene.content.state.TransitionState$Transition r12 = r12.getReplacedTransition()
                if (r12 == 0) goto L38
                float r1 = r12.getProgressVelocity()
                goto L39
            L38:
                r1 = 0
            L39:
                com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r4 = r11.$layoutState
                boolean r4 = r4.getDeferTransitionProgress$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
                if (r4 == 0) goto L59
                com.android.compose.animation.scene.AnimateContentKt$animateContent$2$$ExternalSyntheticLambda0 r4 = new com.android.compose.animation.scene.AnimateContentKt$animateContent$2$$ExternalSyntheticLambda0
                r4.<init>()
                java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r11.L$0 = r5
                r11.F$0 = r1
                r11.label = r3
                java.lang.Object r3 = androidx.compose.runtime.MonotonicFrameClockKt.withFrameNanos(r4, r11)
                if (r3 != r0) goto L57
                goto L94
            L57:
                r3 = r12
            L58:
                r12 = r3
            L59:
                com.android.compose.animation.scene.OneOffAnimation r3 = r11.$oneOffAnimation
                androidx.compose.animation.core.Animatable r4 = r3.getAnimatable()
                float r3 = r11.$targetProgress
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r3)
                com.android.compose.animation.scene.content.state.TransitionState$Transition r3 = r11.$transition
                com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r6 = r11.$layoutState
                com.android.compose.animation.scene.TransformationSpecImpl r3 = r3.getTransformationSpec$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout()
                androidx.compose.animation.core.AnimationSpec r3 = r3.getProgressSpec()
                if (r3 != 0) goto L7b
                androidx.compose.material3.MotionScheme r3 = r6.getMotionScheme()
                androidx.compose.animation.core.FiniteAnimationSpec r3 = r3.defaultSpatialSpec()
            L7b:
                r6 = r3
                java.lang.Float r7 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
                java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
                r11.L$0 = r12
                r11.F$0 = r1
                r11.label = r2
                r8 = 0
                r10 = 8
                r9 = r11
                java.lang.Object r11 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
                if (r11 != r0) goto L95
            L94:
                return r0
            L95:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.AnimateContentKt.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final Job animateContent(CoroutineScope coroutineScope, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, TransitionState.Transition transition, OneOffAnimation oneOffAnimation, float f, boolean z) {
        AnimateContentKt$$ExternalSyntheticLambda0 animateContentKt$$ExternalSyntheticLambda0 = new AnimateContentKt$$ExternalSyntheticLambda0();
        animateContentKt$$ExternalSyntheticLambda0.f$0 = transition;
        animateContentKt$$ExternalSyntheticLambda0.f$1 = mutableSceneTransitionLayoutStateImpl;
        VarHandle.storeStoreFence();
        oneOffAnimation.setAnimatableFactory(animateContentKt$$ExternalSyntheticLambda0);
        oneOffAnimation.setOnRun(new AnonymousClass2(transition, mutableSceneTransitionLayoutStateImpl, oneOffAnimation, f, null));
        return mutableSceneTransitionLayoutStateImpl.startTransitionImmediately(coroutineScope, transition, z);
    }
}
