package com.android.keyguard;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class PinShapeNonHintingView$PinShapeViewTransition$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ Rect f$1;
    public /* synthetic */ View f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        Rect rect = this.f$0;
        Rect rect2 = this.f$1;
        View view = this.f$2;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        int i = (int) ((r2 - rect2.left) * fFloatValue);
        view.setLeftTopRightBottom(rect.left - i, rect.top, rect.right - i, rect.bottom);
    }
}
