package com.oplus.systemui.volume.view;

import android.animation.Animator;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.systemui.volume.OplusCaptionsToggleImageButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusVolumeDialogView$initODICaptionsAnimation$1$1 implements Animator.AnimatorListener {
    public /* synthetic */ EffectiveAnimationView $it;
    public /* synthetic */ OplusVolumeDialogView this$0;

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        OplusCaptionsToggleImageButton oplusCaptionsToggleImageButton = this.this$0.mODICaptionsIcon;
        if (oplusCaptionsToggleImageButton != null) {
            oplusCaptionsToggleImageButton.setVisibility(0);
        }
        this.$it.setVisibility(4);
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        OplusCaptionsToggleImageButton oplusCaptionsToggleImageButton = this.this$0.mODICaptionsIcon;
        if (oplusCaptionsToggleImageButton != null) {
            oplusCaptionsToggleImageButton.setVisibility(4);
        }
        this.$it.setVisibility(0);
    }
}
