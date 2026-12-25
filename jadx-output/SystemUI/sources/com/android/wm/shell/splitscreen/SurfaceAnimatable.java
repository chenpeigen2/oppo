package com.android.wm.shell.splitscreen;

import android.view.SurfaceControl;
import com.oplus.splitscreen.SplitToggleHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SurfaceAnimatable implements com.android.wm.shell.splitscreen.animation.Animatable {
    private final SurfaceControl mSurface;

    public SurfaceAnimatable(SurfaceControl surfaceControl) {
        this.mSurface = surfaceControl;
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public void attachAnimLeashToParentSurface(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            splitScreenController.attachToDisplayArea(0, surfaceControl, transaction);
        }
        transaction.setLayer(surfaceControl, 30000);
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public void attachToOriginalParentSurface(SurfaceControl.Transaction transaction) {
        SplitScreenController splitScreenController = SplitToggleHelper.getInstance().mDivider;
        if (splitScreenController != null) {
            splitScreenController.attachToDisplayArea(0, this.mSurface, transaction);
        }
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public SurfaceControl getSurfaceControl() {
        return this.mSurface;
    }

    @Override // com.android.wm.shell.splitscreen.animation.Animatable
    public void onAnimationLeashCreated(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
        SurfaceControl surfaceControl2 = getSurfaceControl();
        if (surfaceControl2 == null || !surfaceControl2.isValid()) {
            return;
        }
        transaction.setPosition(surfaceControl2, 0.0f, 0.0f);
    }
}
