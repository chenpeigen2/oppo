package com.oplus.systemui.qs.slider.temporarilytips;

import android.animation.Animator;
import android.content.res.Resources;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1 implements Animator.AnimatorListener {
    public /* synthetic */ Function1 $onEnd$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsDetailTemporarilyTipsManager this$0;

    public /* synthetic */ OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1(int i) {
        this.$r8$classId = i;
    }

    private final void onAnimationCancel$com$oplus$systemui$qs$slider$temporarilytips$OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationCancel$com$oplus$systemui$qs$slider$temporarilytips$OplusQsDetailTemporarilyTipsManager$animateShow$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$oplus$systemui$qs$slider$temporarilytips$OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationRepeat$com$oplus$systemui$qs$slider$temporarilytips$OplusQsDetailTemporarilyTipsManager$animateShow$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$oplus$systemui$qs$slider$temporarilytips$OplusQsDetailTemporarilyTipsManager$animateHide$$inlined$doOnEnd$1(Animator animator) {
    }

    private final void onAnimationStart$com$oplus$systemui$qs$slider$temporarilytips$OplusQsDetailTemporarilyTipsManager$animateShow$$inlined$doOnEnd$1(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        int i = this.$r8$classId;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                if (!this.this$0.isDestroy) {
                    ((OplusQsDetailTemporarilyTipsManager$showElement$1$1$$ExternalSyntheticLambda0) this.$onEnd$inlined).invoke(animator);
                    break;
                }
                break;
            default:
                if (!this.this$0.isDestroy) {
                    ((OplusQsDetailTemporarilyTipsManager$$ExternalSyntheticLambda1) this.$onEnd$inlined).invoke(animator);
                    break;
                }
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
