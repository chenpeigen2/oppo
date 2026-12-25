package com.oplus.keyguard;

import android.animation.Animator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class VFXController$mURAListener$1 implements Animator.AnimatorListener {
    public /* synthetic */ VFXController this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        VFXController vFXController = this.this$0;
        vFXController.mURAAlpha = 0.0f;
        vFXController.printLogBuffer();
        VFXController vFXController2 = this.this$0;
        int i = vFXController2.mURAVFXType;
        float animationProgress = VFXController.getAnimationProgress(vFXController2.mURAAlpha);
        float[] fArr = this.this$0.mURACenter;
        VFXController vFXController3 = this.this$0;
        vFXController2.updateVFX(null, i, animationProgress, fArr, vFXController3.mURAStartRadius, vFXController3.mURAEndRadius, KeyguardVFXController.ANIMATION_URA, "URA onAnimationEnd", false);
        VFXController vFXController4 = this.this$0;
        int i2 = vFXController4.mURAVFXType ^ 1;
        float animationProgress2 = VFXController.getAnimationProgress(vFXController4.mURAAlpha);
        float[] fArr2 = this.this$0.mURACenter;
        VFXController vFXController5 = this.this$0;
        vFXController4.updateVFX(null, i2, animationProgress2, fArr2, vFXController5.mURAStartRadius, vFXController5.mURAEndRadius, KeyguardVFXController.ANIMATION_URA, "URA onAnimationEnd closeVFX", false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
