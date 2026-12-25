package com.android.systemui.screenshot;

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Guideline;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MessageContainerController$getAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ int $offset;
    public /* synthetic */ MessageContainerController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        Guideline guideline = this.this$0.guideline;
        if (guideline == null) {
            guideline = null;
        }
        guideline.setGuidelineEnd((int) (this.$offset * fFloatValue));
        ViewGroup viewGroup = this.this$0.container;
        (viewGroup != null ? viewGroup : null).setAlpha(fFloatValue);
    }
}
