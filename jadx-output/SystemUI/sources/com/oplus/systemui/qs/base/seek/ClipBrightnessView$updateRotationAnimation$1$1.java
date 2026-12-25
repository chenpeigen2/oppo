package com.oplus.systemui.qs.base.seek;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ClipBrightnessView$updateRotationAnimation$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ClipBrightnessView this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.degree = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.postInvalidate();
    }
}
