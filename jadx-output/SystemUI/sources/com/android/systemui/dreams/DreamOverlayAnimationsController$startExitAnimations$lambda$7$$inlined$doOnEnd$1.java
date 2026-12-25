package com.android.systemui.dreams;

import android.animation.Animator;
import com.android.systemui.log.core.Logger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayAnimationsController this$0;

    public /* synthetic */ DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    private final void onAnimationCancel$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationEnd$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startEntryAnimations$lambda$3$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnCancel$1(Animator animator) {
    }

    private final void onAnimationStart$com$android$systemui$dreams$DreamOverlayAnimationsController$startExitAnimations$lambda$7$$inlined$doOnEnd$1(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                break;
            case 1:
                Logger.d$default(this.this$0.logger, "Dream overlay entry animations canceled.", null, 2, null);
                break;
            case 2:
                break;
            default:
                Logger.d$default(this.this$0.logger, "Dream overlay exit animations canceled.", null, 2, null);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mAnimator = null;
                this.this$0.mOverlayStateController.setExitAnimationsRunning(false);
                Logger.d$default(this.this$0.logger, "Dream overlay exit animations finished.", null, 2, null);
                break;
            case 2:
                this.this$0.mAnimator = null;
                this.this$0.mOverlayStateController.setEntryAnimationsFinished(true);
                Logger.d$default(this.this$0.logger, "Dream overlay entry animations finished.", null, 2, null);
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        int i = this.$r8$classId;
    }
}
