package com.android.wm.shell.common.split;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class SplitLayout$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SplitLayout f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ boolean f$10;
    public /* synthetic */ float f$11;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$14;
    public /* synthetic */ float f$15;
    public /* synthetic */ float f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ SplitDecorManager f$18;
    public /* synthetic */ SurfaceControl f$19;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$20;
    public /* synthetic */ boolean f$21;
    public /* synthetic */ SurfaceControl.Transaction f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ Rect f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$moveSurface$9(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, 0.166f, 0.834f, this.f$14, this.f$15, this.f$16, this.f$17, this.f$18, this.f$19, this.f$20, this.f$21, valueAnimator);
    }
}
