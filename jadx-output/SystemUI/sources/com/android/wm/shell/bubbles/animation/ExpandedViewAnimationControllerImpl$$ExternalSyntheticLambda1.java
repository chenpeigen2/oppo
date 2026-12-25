package com.android.wm.shell.bubbles.animation;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ExpandedViewAnimationControllerImpl$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean[] f$0;
    public /* synthetic */ Runnable f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ExpandedViewAnimationControllerImpl.lambda$createCollapseAnimation$0(this.f$0, this.f$1, valueAnimator);
    }
}
