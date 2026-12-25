package com.android.systemui.keyguard.ui.binder;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardSurfaceBehindParamsApplier$alphaAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ KeyguardSurfaceBehindParamsApplier this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.animatedAlpha = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.applyToSurfaceBehind();
    }
}
