package com.oplus.systemui.media.output;

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputItemBgAnimator$updateBackground$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ GradientDrawable $background;
    public /* synthetic */ OplusMediaOutputItemBgAnimator this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.getAnimationHolder().setItemBgColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        this.$background.setColor(this.this$0.getAnimationHolder().getItemBgColor());
    }
}
