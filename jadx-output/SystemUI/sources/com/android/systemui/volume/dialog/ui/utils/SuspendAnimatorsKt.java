package com.android.systemui.volume.dialog.ui.utils;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.ViewPropertyAnimator;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.airbnb.lottie.LottieDrawable;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancelledContinuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class SuspendAnimatorsKt {
    public static final void access$resumeIfCan(CancellableContinuationImpl cancellableContinuationImpl, Unit unit) {
        if ((cancellableContinuationImpl.getState$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host() instanceof CancelledContinuation) || cancellableContinuationImpl.isCompleted()) {
            return;
        }
        cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(unit));
    }

    public static final Object suspendAnimate(SpringAnimation springAnimation, float f, Function1 function1, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        SuspendAnimatorsKt$suspendAnimate$7$updateListener$1 suspendAnimatorsKt$suspendAnimate$7$updateListener$1 = new SuspendAnimatorsKt$suspendAnimate$7$updateListener$1();
        suspendAnimatorsKt$suspendAnimate$7$updateListener$1.$onAnimationUpdate = function1;
        VarHandle.storeStoreFence();
        SuspendAnimatorsKt$suspendAnimate$7$endListener$1 suspendAnimatorsKt$suspendAnimate$7$endListener$1 = new SuspendAnimatorsKt$suspendAnimate$7$endListener$1();
        suspendAnimatorsKt$suspendAnimate$7$endListener$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(suspendAnimatorsKt$suspendAnimate$7$updateListener$1);
        springAnimation.addEndListener(suspendAnimatorsKt$suspendAnimate$7$endListener$1);
        springAnimation.animateToFinalPosition(f);
        SuspendAnimatorsKt$suspendAnimate$4$1 suspendAnimatorsKt$suspendAnimate$4$1 = new SuspendAnimatorsKt$suspendAnimate$4$1(1);
        suspendAnimatorsKt$suspendAnimate$4$1.$this_suspendAnimate = springAnimation;
        suspendAnimatorsKt$suspendAnimate$4$1.$updateListener = suspendAnimatorsKt$suspendAnimate$7$updateListener$1;
        suspendAnimatorsKt$suspendAnimate$4$1.$listener = suspendAnimatorsKt$suspendAnimate$7$endListener$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(suspendAnimatorsKt$suspendAnimate$4$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public static /* synthetic */ Object suspendAnimate$default(SpringAnimation springAnimation, float f, Function1 function1, SuspendLambda suspendLambda, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            function1 = new SuspendAnimatorsKt$$ExternalSyntheticLambda0();
        }
        return suspendAnimate(springAnimation, f, function1, suspendLambda);
    }

    public static final <T> Object suspendAnimate(ValueAnimator valueAnimator, Function1 function1, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        int i = 0;
        Animator.AnimatorListener suspendAnimatorsKt$suspendAnimate$4$listener$1 = new SuspendAnimatorsKt$suspendAnimate$4$listener$1(cancellableContinuationImpl, i);
        valueAnimator.addListener(suspendAnimatorsKt$suspendAnimate$4$listener$1);
        SuspendAnimatorsKt$suspendAnimate$4$updateListener$1 suspendAnimatorsKt$suspendAnimate$4$updateListener$1 = new SuspendAnimatorsKt$suspendAnimate$4$updateListener$1();
        suspendAnimatorsKt$suspendAnimate$4$updateListener$1.$onValueChanged = function1;
        VarHandle.storeStoreFence();
        valueAnimator.addUpdateListener(suspendAnimatorsKt$suspendAnimate$4$updateListener$1);
        valueAnimator.start();
        SuspendAnimatorsKt$suspendAnimate$4$1 suspendAnimatorsKt$suspendAnimate$4$1 = new SuspendAnimatorsKt$suspendAnimate$4$1(i);
        suspendAnimatorsKt$suspendAnimate$4$1.$this_suspendAnimate = valueAnimator;
        suspendAnimatorsKt$suspendAnimate$4$1.$updateListener = suspendAnimatorsKt$suspendAnimate$4$updateListener$1;
        suspendAnimatorsKt$suspendAnimate$4$1.$listener = suspendAnimatorsKt$suspendAnimate$4$listener$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(suspendAnimatorsKt$suspendAnimate$4$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public static final Object suspendAnimate(ViewPropertyAnimator viewPropertyAnimator, Animator.AnimatorListener animatorListener, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        viewPropertyAnimator.start();
        SuspendAnimatorsKt$suspendAnimate$2$1 suspendAnimatorsKt$suspendAnimate$2$1 = new SuspendAnimatorsKt$suspendAnimate$2$1();
        suspendAnimatorsKt$suspendAnimate$2$1.$animationListener = animatorListener;
        suspendAnimatorsKt$suspendAnimate$2$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        viewPropertyAnimator.setListener(suspendAnimatorsKt$suspendAnimate$2$1);
        SuspendAnimatorsKt$suspendAnimate$2$2 suspendAnimatorsKt$suspendAnimate$2$2 = new SuspendAnimatorsKt$suspendAnimate$2$2();
        suspendAnimatorsKt$suspendAnimate$2$2.$this_suspendAnimate = viewPropertyAnimator;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(suspendAnimatorsKt$suspendAnimate$2$2);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public static final Object suspendAnimate(LottieDrawable lottieDrawable, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        SuspendAnimatorsKt$suspendAnimate$4$listener$1 suspendAnimatorsKt$suspendAnimate$4$listener$1 = new SuspendAnimatorsKt$suspendAnimate$4$listener$1(cancellableContinuationImpl, 1);
        lottieDrawable.animator.addListener(suspendAnimatorsKt$suspendAnimate$4$listener$1);
        lottieDrawable.start();
        SuspendAnimatorsKt$suspendAnimate$9$1 suspendAnimatorsKt$suspendAnimate$9$1 = new SuspendAnimatorsKt$suspendAnimate$9$1();
        suspendAnimatorsKt$suspendAnimate$9$1.$this_suspendAnimate = lottieDrawable;
        suspendAnimatorsKt$suspendAnimate$9$1.$listener = suspendAnimatorsKt$suspendAnimate$4$listener$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(suspendAnimatorsKt$suspendAnimate$9$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }
}
