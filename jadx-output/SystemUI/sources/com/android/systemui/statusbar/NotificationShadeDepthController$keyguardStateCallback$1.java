package com.android.systemui.statusbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class NotificationShadeDepthController$keyguardStateCallback$1 implements KeyguardStateController.Callback {
    public /* synthetic */ NotificationShadeDepthController this$0;

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardFadingAwayChanged() {
        final NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        if (((KeyguardStateControllerImpl) notificationShadeDepthController.keyguardStateController).mKeyguardFadingAway && notificationShadeDepthController.biometricUnlockController.getMode() == 1) {
            Animator animator = notificationShadeDepthController.keyguardAnimator;
            if (animator != null) {
                animator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(notificationShadeDepthController.dozeParameters.getWallpaperFadeOutDuration());
            valueAnimatorOfFloat.setStartDelay(notificationShadeDepthController.keyguardStateController.getKeyguardFadingAwayDelay());
            valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
            NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1 notificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1 = new NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1();
            notificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1.this$0 = notificationShadeDepthController;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(notificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    notificationShadeDepthController.keyguardAnimator = null;
                    notificationShadeDepthController.setWakeAndUnlockBlurRadius(0.0f);
                }
            });
            valueAnimatorOfFloat.start();
            notificationShadeDepthController.keyguardAnimator = valueAnimatorOfFloat;
        }
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardShowingChanged() {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        if (((KeyguardStateControllerImpl) notificationShadeDepthController.keyguardStateController).mShowing) {
            Animator animator = notificationShadeDepthController.keyguardAnimator;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = notificationShadeDepthController.notificationAnimator;
            if (animator2 != null) {
                animator2.cancel();
            }
        }
    }
}
