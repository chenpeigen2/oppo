package com.oplus.systemui.notification.lockscreen.capsule;

import android.animation.ValueAnimator;
import com.oplus.systemui.notification.lockscreen.capsule.stroke.StrokeView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class StokeViewControl$createAnimator$1$1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ StokeViewControl this$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.this$0.setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
        StrokeView strokeView = this.this$0.strokeView;
        if (strokeView != null) {
            strokeView.invalidate();
        }
    }
}
