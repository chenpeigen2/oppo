package com.oplus.keyguard;

import android.animation.Animator;
import androidx.core.view.insets.Protection$$ExternalSyntheticOutline0;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.controller.BaseAodController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VFXController$mSOAListener$1 implements Animator.AnimatorListener {
    public /* synthetic */ VFXController this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        this.this$0.printLogBuffer();
        int i = this.this$0.mSOAState.get();
        if (i == 0) {
            this.this$0.showFullyVFX();
            DreamHelper dreamHelper = DreamHelper.getInstance();
            IDreamPolicy iDreamPolicy = dreamHelper.mDreamPolicy;
            if (iDreamPolicy != null) {
                iDreamPolicy.updateRootBgColor();
            } else {
                BaseAodController baseAodController = dreamHelper.mCreatedDreamPolicy;
                if (baseAodController != null) {
                    baseAodController.updateRootBgColor();
                }
            }
        } else if (i == 1) {
            this.this$0.hideVFX();
            this.this$0.closeVFX();
        } else if (i != 4) {
            KgdLogUtil.e("KeyguardVFXController", "mSOAnimator#onAnimationEnd State Error: state = " + this.this$0.mSOAState.get());
        } else {
            KgdLogUtil.i("KeyguardVFXController", "SOA STATE_ANIM_SHOW_INTERRUPT");
            DreamHelper dreamHelper2 = DreamHelper.getInstance();
            IDreamPolicy iDreamPolicy2 = dreamHelper2.mDreamPolicy;
            if (iDreamPolicy2 != null) {
                iDreamPolicy2.updateRootBgColor();
            } else {
                BaseAodController baseAodController2 = dreamHelper2.mCreatedDreamPolicy;
                if (baseAodController2 != null) {
                    baseAodController2.updateRootBgColor();
                }
            }
        }
        KeyguardThreadUtil.Companion.getClass();
        KeyguardThreadUtil.Companion.setKgdAnimUADState(1, false);
        VFXController vFXController = this.this$0;
        String strM = Protection$$ExternalSyntheticOutline0.m(vFXController.mSOAAlpha, "onAnimationEnd SOA alpha=");
        VFXController vFXController2 = this.this$0;
        vFXController.logInfo(strM, vFXController2.mSOAVFXType, VFXController.getAnimationProgress(vFXController2.mSOAAlpha), KeyguardVFXController.ANIMATION_SOA);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }
}
