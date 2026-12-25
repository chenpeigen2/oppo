package com.oplus.systemui.biometrics;

import android.animation.ValueAnimator;
import android.text.TextUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusAuthBiometricView$$ExternalSyntheticLambda12 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusAuthBiometricView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        OplusAuthBiometricView oplusAuthBiometricView = this.f$0;
        switch (i) {
            case 0:
                int i2 = OplusAuthBiometricView.$r8$clinit;
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oplusAuthBiometricView.mTitleView.setAlpha(fFloatValue);
                oplusAuthBiometricView.mNegativeButton.setAlpha(fFloatValue);
                oplusAuthBiometricView.mCancelButton.setAlpha(fFloatValue);
                oplusAuthBiometricView.mTryAgainButton.setAlpha(fFloatValue);
                if (!TextUtils.isEmpty(oplusAuthBiometricView.mSubtitleView.getText())) {
                    oplusAuthBiometricView.mSubtitleView.setAlpha(fFloatValue);
                }
                if (!TextUtils.isEmpty(oplusAuthBiometricView.mDescriptionView.getText())) {
                    oplusAuthBiometricView.mDescriptionView.setAlpha(fFloatValue);
                    break;
                }
                break;
            case 1:
                oplusAuthBiometricView.mIconView.setY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                int i3 = OplusAuthBiometricView.$r8$clinit;
                oplusAuthBiometricView.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                int i4 = OplusAuthBiometricView.$r8$clinit;
                oplusAuthBiometricView.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
