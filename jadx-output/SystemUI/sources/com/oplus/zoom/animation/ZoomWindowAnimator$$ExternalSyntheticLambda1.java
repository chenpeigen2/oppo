package com.oplus.zoom.animation;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class ZoomWindowAnimator$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ ZoomWindowAnimator f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ ZoomAnimationInfo f$2;
    public /* synthetic */ Rect f$3;
    public /* synthetic */ SurfaceControl.Transaction f$4;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$loadAnimator$1(this.f$1, this.f$2, this.f$3, this.f$4, valueAnimator);
    }
}
