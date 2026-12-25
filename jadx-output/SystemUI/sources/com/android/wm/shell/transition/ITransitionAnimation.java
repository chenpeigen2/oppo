package com.android.wm.shell.transition;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.WindowAnimationState;
import android.window.WindowContainerToken;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ITransitionAnimation {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @FunctionalInterface
    public interface IFinishedCallback {
        @ShellMainThread
        void onFinished(@Nullable SurfaceControl.Transaction transaction);
    }

    @NonNull
    DetachResult detach(@NonNull List<WindowContainerToken> list, @NonNull SurfaceControl.Transaction transaction);

    @NonNull
    String getDebugName();

    default void setAnimScaleSetting(float f) {
    }

    void start(@NonNull TransitionInfo transitionInfo, @NonNull List<WindowAnimationState> list, @NonNull IFinishedCallback iFinishedCallback);
}
