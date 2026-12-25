package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StageCoordinator$$ExternalSyntheticLambda26 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ StageCoordinator f$0;
    public /* synthetic */ SurfaceControl f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$applyDividerVisibility$36(this.f$1, this.f$2, valueAnimator);
    }
}
