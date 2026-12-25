package com.android.wm.shell.transition;

import android.animation.ValueAnimator;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.SurfaceControl;
import android.window.TransitionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DisplayMoveAnimation$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ DisplayMoveAnimation f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ SurfaceControl f$2;
    public /* synthetic */ TransitionInfo.Change f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Point f$5;
    public /* synthetic */ PointF f$6;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$startAnimation$0(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, valueAnimator);
    }
}
