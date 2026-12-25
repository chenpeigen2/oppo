package com.android.wm.shell.draganddrop;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class DragLayout$$ExternalSyntheticLambda2 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ SurfaceControl.Transaction f$0;
    public /* synthetic */ SurfaceControl f$1;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        DragLayout.lambda$hideDragSurface$5(this.f$0, this.f$1, valueAnimator);
    }
}
