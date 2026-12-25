package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.transition.Transitions;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FreeformFallbackTransitionHandler implements Transitions.TransitionHandler {
    private final DesktopUserRepositories desktopUserRepositories;

    public FreeformFallbackTransitionHandler(DesktopUserRepositories desktopUserRepositories) {
        this.desktopUserRepositories = desktopUserRepositories;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
            if (taskInfo != null && this.desktopUserRepositories.getProfile(taskInfo.userId).isActiveTask(taskInfo.taskId)) {
                SurfaceControl leash = change.getLeash();
                transaction.setAlpha(leash, 1.0f);
                transaction2.setAlpha(leash, 1.0f);
            }
        }
        transaction.apply();
        transitionFinishCallback.onTransitionFinished(null);
        return true;
    }
}
