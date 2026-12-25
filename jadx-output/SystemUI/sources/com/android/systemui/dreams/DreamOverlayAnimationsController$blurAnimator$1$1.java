package com.android.systemui.dreams;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DreamOverlayAnimationsController$blurAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ View $view;
    public /* synthetic */ DreamOverlayAnimationsController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.mCurrentBlurRadius = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.mBlurUtils.applyBlur(this.$view.getViewRootImpl(), (int) this.this$0.mCurrentBlurRadius, false, 1.0f);
    }
}
