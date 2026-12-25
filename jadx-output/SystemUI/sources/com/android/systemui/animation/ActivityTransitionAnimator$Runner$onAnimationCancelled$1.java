package com.android.systemui.animation;

import com.android.systemui.animation.ActivityTransitionAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ActivityTransitionAnimator$Runner$onAnimationCancelled$1 implements Runnable {
    public /* synthetic */ Object $delegate;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ActivityTransitionAnimator$Runner$onAnimationCancelled$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ActivityTransitionAnimator.LegacyAnimationDelegate) this.$delegate).onAnimationCancelled();
                break;
            default:
                ActivityTransitionAnimator.AnimationDelegateInternal.access$onAnimationTimedOut((ActivityTransitionAnimator.AnimationDelegateInternal) this.$delegate);
                break;
        }
    }
}
