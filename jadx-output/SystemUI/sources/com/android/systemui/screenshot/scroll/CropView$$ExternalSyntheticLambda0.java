package com.android.systemui.screenshot.scroll;

import android.animation.ValueAnimator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CropView$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ CropView f$0;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        CropView cropView = this.f$0;
        int i = CropView.$r8$clinit;
        cropView.getClass();
        cropView.mEntranceInterpolation = valueAnimator.getAnimatedFraction();
        cropView.invalidate();
    }
}
