package com.oplus.systemui.notification.clearall;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ClearAllController$executeOnClickAnimator$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OplusClearAllButton $view;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.$view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }
}
