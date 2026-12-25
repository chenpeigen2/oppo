package com.android.systemui.unfold;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.DecelerateInterpolator;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2 extends SuspendLambda implements Function1 {
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2$1, reason: invalid class name */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ FoldLightRevealOverlayAnimation this$0;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = this.this$0.controller;
            if (fullscreenLightRevealAnimationController == null) {
                fullscreenLightRevealAnimationController = null;
            }
            fullscreenLightRevealAnimationController.updateRevealAmount(valueAnimator.getAnimatedFraction());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
        super(1, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((FoldLightRevealOverlayAnimation$playFoldLightRevealOverlayAnimation$2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.animation.Animator$AnimatorListener, com.android.systemui.unfold.FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$listener$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.revealProgressValueAnimator.setDuration(FoldLightRevealOverlayAnimation.Companion.getANIMATION_DURATION());
            this.this$0.revealProgressValueAnimator.setInterpolator(new DecelerateInterpolator());
            ValueAnimator valueAnimator = this.this$0.revealProgressValueAnimator;
            FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = foldLightRevealOverlayAnimation;
            VarHandle.storeStoreFence();
            valueAnimator.addUpdateListener(anonymousClass1);
            final ValueAnimator valueAnimator2 = this.this$0.revealProgressValueAnimator;
            this.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            ?? r2 = new AnimatorListenerAdapter() { // from class: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$listener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                    valueAnimator2.removeListener(this);
                }
            };
            valueAnimator2.addListener(r2);
            FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1 foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1 = new FoldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1();
            foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1.$this_startAndAwaitCompletion = valueAnimator2;
            foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1.$listener = r2;
            VarHandle.storeStoreFence();
            cancellableContinuationImpl.invokeOnCancellation(foldLightRevealOverlayAnimation$startAndAwaitCompletion$2$1);
            valueAnimator2.start();
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                result = Unit.INSTANCE;
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
