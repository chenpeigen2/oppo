package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.Drawable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.utils.LottieValueAnimator;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuationImpl;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class VolumeDialogSettingsButtonViewModel$icon$5 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        VolumeDialogSettingsButtonViewModel$icon$5 volumeDialogSettingsButtonViewModel$icon$5 = new VolumeDialogSettingsButtonViewModel$icon$5(3, (Continuation) obj3);
        volumeDialogSettingsButtonViewModel$icon$5.L$0 = (Drawable) obj;
        volumeDialogSettingsButtonViewModel$icon$5.L$1 = (Drawable) obj2;
        return volumeDialogSettingsButtonViewModel$icon$5.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.animation.Animator$AnimatorListener, com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$listener$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Drawable drawable = (Drawable) this.L$0;
        Drawable drawable2 = (Drawable) this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final LottieDrawable lottieDrawable = drawable instanceof LottieDrawable ? (LottieDrawable) drawable : null;
            if (lottieDrawable != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(drawable);
                this.L$1 = drawable2;
                this.label = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                cancellableContinuationImpl.initCancellability();
                LottieValueAnimator lottieValueAnimator = lottieDrawable.animator;
                if (lottieValueAnimator == null ? false : lottieValueAnimator.running) {
                    ?? r3 = new AnimatorListenerAdapter() { // from class: com.android.systemui.volume.dialog.settings.ui.viewmodel.VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$listener$1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                            lottieDrawable.removeAnimatorListener(this);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                            lottieDrawable.removeAnimatorListener(this);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                            lottieDrawable.removeAnimatorListener(this);
                        }
                    };
                    lottieDrawable.animator.addListener(r3);
                    VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$1 volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1 = new VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$1();
                    volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1.$this_awaitFinish = lottieDrawable;
                    volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1.$listener = r3;
                    VarHandle.storeStoreFence();
                    cancellableContinuationImpl.invokeOnCancellation(volumeDialogSettingsButtonViewModelKt$awaitFinish$2$1);
                } else {
                    cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(Unit.INSTANCE));
                }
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
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        LottieDrawable lottieDrawable2 = drawable2 instanceof LottieDrawable ? (LottieDrawable) drawable2 : null;
        if (lottieDrawable2 != null) {
            lottieDrawable2.start();
        }
        return drawable2;
    }
}
