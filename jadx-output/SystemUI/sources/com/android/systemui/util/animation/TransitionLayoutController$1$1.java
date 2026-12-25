package com.android.systemui.util.animation;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TransitionLayoutController$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ TransitionLayoutController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        TransitionLayoutController.access$updateStateFromAnimation(this.this$0);
    }
}
