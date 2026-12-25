package com.android.wm.shell.splitscreen.animation;

import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface Animatable {
    void attachAnimLeashToParentSurface(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction);

    void attachToOriginalParentSurface(SurfaceControl.Transaction transaction);

    SurfaceControl getSurfaceControl();

    default void onAnimationLeashCreated(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl) {
    }

    default void onAnimationLeashLost(SurfaceControl.Transaction transaction) {
    }
}
