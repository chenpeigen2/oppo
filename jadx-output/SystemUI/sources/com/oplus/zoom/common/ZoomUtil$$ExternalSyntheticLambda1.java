package com.oplus.zoom.common;

import android.animation.ValueAnimator;
import com.oplus.wrapper.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ZoomUtil$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ android.view.SurfaceControl f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ android.view.SurfaceControl f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        ZoomUtil.lambda$startSnapShotSurfaceAlphaAnim$0(this.f$0, this.f$1, this.f$2, this.f$3, valueAnimator);
    }
}
