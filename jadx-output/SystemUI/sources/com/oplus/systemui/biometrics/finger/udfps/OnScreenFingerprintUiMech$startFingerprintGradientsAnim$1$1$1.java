package com.oplus.systemui.biometrics.finger.udfps;

import android.animation.Animator;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenFingerprintUiMech$startFingerprintGradientsAnim$1$1$1 implements Animator.AnimatorListener {
    public /* synthetic */ OnScreenFingerprintUiMech this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        KgdLogUtil.i("OnScreenFingerprintUiMech", "onAnimationEnd");
        this.this$0.stopPressedAnimation();
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        KgdLogUtil.i("OnScreenFingerprintUiMech", "onAnimationStart");
    }
}
