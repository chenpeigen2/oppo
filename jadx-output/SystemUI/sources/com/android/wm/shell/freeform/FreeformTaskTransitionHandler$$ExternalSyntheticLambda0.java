package com.android.wm.shell.freeform;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class FreeformTaskTransitionHandler$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ Rect f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;
    public /* synthetic */ SurfaceControl f$3;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        FreeformTaskTransitionHandler.lambda$startCloseTransition$6(this.f$0, this.f$1, this.f$2, this.f$3, valueAnimator);
    }
}
