package com.android.wm.shell.startingsurface;

import android.animation.ValueAnimator;
import android.view.SurfaceControl;
import com.android.wm.shell.startingsurface.WindowlessSnapshotWindowCreator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class WindowlessSnapshotWindowCreator$SnapshotWindowRecord$$ExternalSyntheticLambda0 implements ValueAnimator.AnimatorUpdateListener {
    public /* synthetic */ WindowlessSnapshotWindowCreator.SnapshotWindowRecord f$0;
    public /* synthetic */ ValueAnimator f$1;
    public /* synthetic */ SurfaceControl.Transaction f$2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f$0.lambda$fadeoutThenRelease$0(this.f$1, this.f$2, valueAnimator);
    }
}
