package com.oplus.systemui.panelanimation.qs;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQSPanelOverScrollAnimationExImpl$springBack$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ OplusQSPanelOverScrollAnimationExImpl this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.overScrollHeight = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.this$0.scrollPanel();
    }
}
