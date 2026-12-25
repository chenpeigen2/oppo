package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.animation.Animation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitScreenControllerExt$$ExternalSyntheticLambda1 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitScreenControllerExt f$0;
    public /* synthetic */ Animation f$1;
    public /* synthetic */ ValueAnimator f$2;
    public /* synthetic */ SurfaceControl f$3;
    public /* synthetic */ Rect f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ SurfaceControl.Transaction f$6;
    public /* synthetic */ Rect f$7;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$animateTopTaskScreenshot$1(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, valueAnimator);
    }
}
