package com.android.wm.shell.taskview;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.view.SurfaceControl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface TaskViewBase {
    Rect getCurrentBoundsOnScreen();

    default void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
    }

    default void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    default void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    void setResizeBgColor(SurfaceControl.Transaction transaction, int i);

    default boolean shouldHideSurfaceWhileClosing() {
        return false;
    }
}
