package com.oplus.systemui.notification.envelope.view;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class EnvelopeViewManager$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EnvelopeViewManager f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.$r8$classId;
        EnvelopeViewManager envelopeViewManager = this.f$0;
        switch (i) {
            case 0:
                envelopeViewManager.mEnvelopeFrame.setTranslationY(((Float) envelopeViewManager.mInTranslateAnim.getAnimatedValue()).floatValue());
                break;
            case 1:
                envelopeViewManager.mEnvelopeFrame.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 2:
                envelopeViewManager.mEnvelopeFrame.setTranslationY(((Float) envelopeViewManager.mOutTranslateAnim.getAnimatedValue()).floatValue());
                break;
            case 3:
                envelopeViewManager.mEnvelopeFrame.setTranslationX(((Float) envelopeViewManager.mOutLandTranslateAnim.getAnimatedValue()).floatValue());
                break;
            default:
                envelopeViewManager.mEnvelopeFrame.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
