package com.android.systemui.animation;

import android.view.RemoteAnimationTarget;
import com.android.systemui.animation.ActivityTransitionAnimator;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ActivityTransitionAnimator$LegacyAnimationDelegate$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((ActivityTransitionAnimator.LegacyAnimationDelegate) this.f$0).resolveAnimatedSurface((RemoteAnimationTarget[]) this.f$1, null);
            default:
                ActivityTransitionAnimator.AnimationDelegateInternal animationDelegateInternal = (ActivityTransitionAnimator.AnimationDelegateInternal) this.f$0;
                ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1 = (ActivityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1) this.f$1;
                return Boolean.valueOf(!animationDelegateInternal.reparent && (activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.getForceDrawHole() || !activityTransitionAnimator$AnimationDelegateInternal$startAnimation$controller$1.$$delegate_0.isBelowAnimatingWindow()));
        }
    }
}
