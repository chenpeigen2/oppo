package com.oplus.systemui.statusbar.phone.dynamic.icon;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SecurePaymentIconView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SecurePaymentIconView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SecurePaymentIconView securePaymentIconView = this.f$0;
        int i = SecurePaymentIconView.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        securePaymentIconView.mCircleAlpha = (int) (255.0f * fFloatValue);
        securePaymentIconView.mShieldAlpha = ((int) ((1.0f - fFloatValue) * 77.0f)) + 178;
        securePaymentIconView.postInvalidate();
    }
}
