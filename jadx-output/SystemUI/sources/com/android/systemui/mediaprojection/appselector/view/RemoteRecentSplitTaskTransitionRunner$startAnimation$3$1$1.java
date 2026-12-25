package com.android.systemui.mediaprojection.appselector.view;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import kotlin.jvm.internal.Ref$ObjectRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RemoteRecentSplitTaskTransitionRunner$startAnimation$3$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $endX;
    public /* synthetic */ int $endY;
    public /* synthetic */ Ref$ObjectRef $rootCandidate;
    public /* synthetic */ int $startX;
    public /* synthetic */ int $startY;
    public /* synthetic */ SurfaceControl.Transaction $t;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f = ((this.$endX - r0) * animatedFraction) + this.$startX;
        float f2 = ((this.$endY - r1) * animatedFraction) + this.$startY;
        float f3 = (0.75f * animatedFraction) + 0.25f;
        SurfaceControl.Transaction transaction = this.$t;
        transaction.getClass();
        transaction.setPosition(((TransitionInfo.Change) this.$rootCandidate.element).getLeash(), f, f2).setScale(((TransitionInfo.Change) this.$rootCandidate.element).getLeash(), f3, f3).setAlpha(((TransitionInfo.Change) this.$rootCandidate.element).getLeash(), animatedFraction).apply();
    }
}
