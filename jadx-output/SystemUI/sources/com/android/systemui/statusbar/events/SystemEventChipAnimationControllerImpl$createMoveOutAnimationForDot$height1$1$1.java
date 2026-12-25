package com.android.systemui.statusbar.events;

import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1 implements Animator.AnimatorUpdateListener {
    public /* synthetic */ int $chipVerticalCenter;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    public /* synthetic */ SystemEventChipAnimationControllerImpl$createMoveOutAnimationForDot$height1$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsHeight(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue(), this.$chipVerticalCenter);
                break;
            default:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsHeight(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue(), this.$chipVerticalCenter);
                break;
        }
    }
}
