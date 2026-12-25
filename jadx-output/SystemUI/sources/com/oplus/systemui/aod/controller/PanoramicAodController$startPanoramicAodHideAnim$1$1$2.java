package com.oplus.systemui.aod.controller;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PanoramicAodController$startPanoramicAodHideAnim$1$1$2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ PanoramicAodController this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (this.this$0.getAodDisplayUtil().getAodRealBlock() || fFloatValue < 0.95f) {
            return;
        }
        this.this$0.getAodDisplayUtil().refreshRealPowerBlock(Boolean.TRUE, "panoramic-aod-hide");
    }
}
