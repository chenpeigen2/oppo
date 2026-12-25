package com.android.wm.shell.flexibletask;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FlexibleTaskTransitionHandler$$ExternalSyntheticLambda12 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ FlexibleTaskTransitionHandler f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ float f$10;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ float f$12;
    public /* synthetic */ SurfaceControl.Transaction f$13;
    public /* synthetic */ SurfaceControl f$14;
    public /* synthetic */ ValueAnimator f$2;
    public /* synthetic */ Rect f$3;
    public /* synthetic */ Rect f$4;
    public /* synthetic */ float f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ boolean f$9;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$isFlexibleTaskChangingAnimationInNormal$27(this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7, this.f$8, this.f$9, this.f$10, this.f$11, this.f$12, this.f$13, this.f$14, valueAnimator);
    }
}
