package com.android.dream.lowlight;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.android.dream.lowlight.LowLightTransitionCoordinator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* renamed from: com.android.dream.lowlight.LowLightTransitionCoordinator$waitForLowLightTransitionAnimation-KLykuaI$$inlined$suspendCoroutineWithTimeout-KLykuaI$1, reason: invalid class name */
/* loaded from: classes5.dex */
public final class LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $entering$inlined;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ LowLightTransitionCoordinator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1(Continuation continuation, boolean z, LowLightTransitionCoordinator lowLightTransitionCoordinator) {
        super(2, continuation);
        this.$entering$inlined = z;
        this.this$0 = lowLightTransitionCoordinator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1(continuation, this.$entering$inlined, this.this$0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LowLightTransitionCoordinator$waitForLowLightTransitionAnimationKLykuaI$$inlined$suspendCoroutineWithTimeoutKLykuaI$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        Animator animatorOnBeforeExitLowLight = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        this.I$0 = 0;
        this.label = 1;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        if (this.$entering$inlined && this.this$0.mLowLightEnterListener != null) {
            LowLightTransitionCoordinator.LowLightEnterListener lowLightEnterListener = this.this$0.mLowLightEnterListener;
            lowLightEnterListener.getClass();
            animatorOnBeforeExitLowLight = lowLightEnterListener.onBeforeEnterLowLight();
        } else if (!this.$entering$inlined && this.this$0.mLowLightExitListener != null) {
            LowLightTransitionCoordinator.LowLightExitListener lowLightExitListener = this.this$0.mLowLightExitListener;
            lowLightExitListener.getClass();
            animatorOnBeforeExitLowLight = lowLightExitListener.onBeforeExitLowLight();
        }
        if (animatorOnBeforeExitLowLight == null) {
            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
        } else {
            animatorOnBeforeExitLowLight.addListener(new AnimatorListenerAdapter() { // from class: com.android.dream.lowlight.LowLightTransitionCoordinator$waitForLowLightTransitionAnimation$2$listener$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    cancellableContinuationImpl.cancel(null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }
}
