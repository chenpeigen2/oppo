package com.oplus.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardAffordanceHelper$mFlingEndListener$1 extends AnimatorListenerAdapter {
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ KeyguardAffordanceHelper this$0;

    public /* synthetic */ KeyguardAffordanceHelper$mFlingEndListener$1(KeyguardAffordanceHelper keyguardAffordanceHelper, int i) {
        this.$r8$classId = i;
        this.this$0 = keyguardAffordanceHelper;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mSwipeAnimator = null;
                this.this$0.setSwipingInProgress(false);
                break;
            default:
                if (this.this$0.showAlphaAnimator == animator) {
                    this.this$0._startDragOverrideAlpha.setValue(null);
                    this.this$0._endDragOverrideAlpha.setValue(null);
                    this.this$0.showAlphaAnimator = null;
                    break;
                }
                break;
        }
    }
}
