package com.oplus.systemui.keyguard;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class KeyguardAffordanceHelper$showOriginalTargetView$3$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ boolean $animateEnd;
    public /* synthetic */ boolean $animateStart;
    public /* synthetic */ KeyguardAffordanceHelper this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        if (this.this$0.showAlphaAnimator != valueAnimator) {
            return;
        }
        Float f = (Float) valueAnimator.getAnimatedValue();
        f.getClass();
        if (this.$animateStart) {
            this.this$0._startDragOverrideAlpha.setValue(f);
        }
        if (this.$animateEnd) {
            this.this$0._endDragOverrideAlpha.setValue(f);
        }
    }
}
