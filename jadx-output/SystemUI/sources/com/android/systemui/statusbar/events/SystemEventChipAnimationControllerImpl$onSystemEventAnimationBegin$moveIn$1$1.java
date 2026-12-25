package com.android.systemui.statusbar.events;

import android.view.View;
import androidx.core.animation.Animator;
import androidx.core.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1 implements Animator.AnimatorUpdateListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ValueAnimator $this_apply;
    public /* synthetic */ SystemEventChipAnimationControllerImpl this$0;

    public /* synthetic */ SystemEventChipAnimationControllerImpl$onSystemEventAnimationBegin$moveIn$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.core.animation.Animator.AnimatorUpdateListener
    public final void onAnimationUpdate(Animator animator) {
        View view;
        View contentView;
        View view2;
        View contentView2;
        switch (this.$r8$classId) {
            case 0:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                break;
            case 1:
                BackgroundAnimatableView backgroundAnimatableView = this.this$0.currentAnimatedView;
                if (backgroundAnimatableView != null && (view = backgroundAnimatableView.getView()) != null) {
                    view.setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 2:
                BackgroundAnimatableView backgroundAnimatableView2 = this.this$0.currentAnimatedView;
                if (backgroundAnimatableView2 != null && (contentView = backgroundAnimatableView2.getContentView()) != null) {
                    contentView.setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            case 3:
                SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl = this.this$0;
                if (systemEventChipAnimationControllerImpl.currentAnimatedView != null) {
                    SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(systemEventChipAnimationControllerImpl, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                    break;
                }
                break;
            case 4:
                SystemEventChipAnimationControllerImpl systemEventChipAnimationControllerImpl2 = this.this$0;
                int i = systemEventChipAnimationControllerImpl2.animationDirection;
                ValueAnimator valueAnimator = this.$this_apply;
                SystemEventChipAnimationControllerImpl.access$updateAnimatedBoundsX(systemEventChipAnimationControllerImpl2, i == 1 ? ((Integer) valueAnimator.getAnimatedValue()).intValue() : -((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 5:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                break;
            case 6:
                SystemEventChipAnimationControllerImpl.access$updateAnimatedViewBoundsWidth(this.this$0, ((Integer) this.$this_apply.getAnimatedValue()).intValue());
                break;
            case 7:
                BackgroundAnimatableView backgroundAnimatableView3 = this.this$0.currentAnimatedView;
                if (backgroundAnimatableView3 != null && (view2 = backgroundAnimatableView3.getView()) != null) {
                    view2.setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                    break;
                }
                break;
            default:
                BackgroundAnimatableView backgroundAnimatableView4 = this.this$0.currentAnimatedView;
                if (backgroundAnimatableView4 != null && (contentView2 = backgroundAnimatableView4.getContentView()) != null) {
                    contentView2.setAlpha(((Float) this.$this_apply.getAnimatedValue()).floatValue());
                    break;
                }
                break;
        }
    }
}
