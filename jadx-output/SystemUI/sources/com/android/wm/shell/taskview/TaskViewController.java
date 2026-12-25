package com.android.wm.shell.taskview;

import android.annotation.NonNull;
import android.annotation.Nullable;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.graphics.Rect;
import android.view.SurfaceControl;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface TaskViewController {
    void moveTaskViewToFullscreen(@NonNull TaskViewTaskController taskViewTaskController);

    void registerTaskView(@NonNull TaskViewTaskController taskViewTaskController);

    void removeTaskView(@NonNull TaskViewTaskController taskViewTaskController, @Nullable WindowContainerToken windowContainerToken);

    void setTaskBounds(TaskViewTaskController taskViewTaskController, Rect rect);

    void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z);

    void startActivity(@NonNull TaskViewTaskController taskViewTaskController, @NonNull PendingIntent pendingIntent, @Nullable Intent intent, @NonNull ActivityOptions activityOptions, @Nullable Rect rect);

    void startRootTask(@NonNull TaskViewTaskController taskViewTaskController, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, @Nullable WindowContainerTransaction windowContainerTransaction);

    void startShortcutActivity(@NonNull TaskViewTaskController taskViewTaskController, @NonNull ShortcutInfo shortcutInfo, @NonNull ActivityOptions activityOptions, @Nullable Rect rect);

    void unregisterTaskView(@NonNull TaskViewTaskController taskViewTaskController);
}
