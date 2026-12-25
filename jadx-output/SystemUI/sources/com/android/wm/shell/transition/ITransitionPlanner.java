package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ITransitionPlanner {
    @NonNull
    String getDebugName();

    void plan(@NonNull AnimationPlan animationPlan, @NonNull TransitionInfo transitionInfo, @NonNull IBinder iBinder, @NonNull TransitionInfo transitionInfo2, @NonNull SurfaceControl.Transaction transaction);
}
