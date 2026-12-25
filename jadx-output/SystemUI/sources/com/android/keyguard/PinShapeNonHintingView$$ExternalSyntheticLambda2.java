package com.android.keyguard;

import android.animation.ValueAnimator;
import android.widget.ImageView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PinShapeNonHintingView$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ImageView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ImageView imageView = this.f$0;
        int i = PinShapeNonHintingView.$r8$clinit;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        imageView.setScaleX(fFloatValue);
        imageView.setScaleY(fFloatValue);
    }
}
