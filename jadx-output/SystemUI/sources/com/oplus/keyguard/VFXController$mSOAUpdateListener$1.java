package com.oplus.keyguard;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VFXController$mSOAUpdateListener$1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VFXController this$0;

    public /* synthetic */ VFXController$mSOAUpdateListener$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mSOAAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                VFXController vFXController = this.this$0;
                int i = vFXController.mSOAType | 1;
                vFXController.mSOAVFXType = i;
                vFXController.updateVFX(null, i, VFXController.getAnimationProgress(vFXController.mSOAAlpha), this.this$0.mDefaultCenter, 0.0f, 0.0f, KeyguardVFXController.ANIMATION_SOA, "onAnimationUpdate, SOA", false);
                break;
            default:
                this.this$0.mURAAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                VFXController vFXController2 = this.this$0;
                int i2 = vFXController2.mURAVFXType;
                float animationProgress = VFXController.getAnimationProgress(vFXController2.mURAAlpha);
                float[] fArr = this.this$0.mURACenter;
                VFXController vFXController3 = this.this$0;
                vFXController2.updateVFX(null, i2, animationProgress, fArr, vFXController3.mURAStartRadius, vFXController3.mURAEndRadius, KeyguardVFXController.ANIMATION_URA, "onAnimationUpdate, URA", false);
                break;
        }
    }
}
