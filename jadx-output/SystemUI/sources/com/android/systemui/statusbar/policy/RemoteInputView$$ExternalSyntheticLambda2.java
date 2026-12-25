package com.android.systemui.statusbar.policy;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class RemoteInputView$$ExternalSyntheticLambda2 implements Animator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RemoteInputView f$0;
    public /* synthetic */ ValueAnimator f$1;

    public /* synthetic */ RemoteInputView$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.setFocusAnimationScaleY(((Float) this.f$1.getAnimatedValue()).floatValue());
                break;
            default:
                this.f$0.setFocusAnimationScaleY(((Float) this.f$1.getAnimatedValue()).floatValue());
                break;
        }
    }
}
