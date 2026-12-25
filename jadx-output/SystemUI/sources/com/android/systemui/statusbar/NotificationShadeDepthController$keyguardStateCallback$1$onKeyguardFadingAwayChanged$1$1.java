package com.android.systemui.statusbar;

import android.animation.ValueAnimator;
import android.util.MathUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationShadeDepthController$keyguardStateCallback$1$onKeyguardFadingAwayChanged$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ NotificationShadeDepthController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
        BlurUtils blurUtils = notificationShadeDepthController.getBlurUtils();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        float fLerp = 0.0f;
        if (fFloatValue == 0.0f) {
            blurUtils.getClass();
        } else {
            fLerp = MathUtils.lerp(blurUtils.minBlurRadius, blurUtils.maxBlurRadius / 2.0f, fFloatValue);
        }
        notificationShadeDepthController.setWakeAndUnlockBlurRadius(fLerp);
    }
}
