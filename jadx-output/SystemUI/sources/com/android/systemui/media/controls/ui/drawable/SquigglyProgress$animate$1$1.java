package com.android.systemui.media.controls.ui.drawable;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SquigglyProgress$animate$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SquigglyProgress this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.heightFraction = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.invalidateSelf();
    }
}
