package com.oplus.systemui.statusbar.seeding;

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class IScaledAncestorViewKt$applyAncestorViewScale$animator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ValueAnimator.AnimatorUpdateListener $animatorUpdateListener;
    public /* synthetic */ View $this_applyAncestorViewScale;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.$this_applyAncestorViewScale.setScaleX(fFloatValue);
        this.$this_applyAncestorViewScale.setScaleY(fFloatValue);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.$animatorUpdateListener;
        if (animatorUpdateListener != null) {
            animatorUpdateListener.onAnimationUpdate(valueAnimator);
        }
    }
}
