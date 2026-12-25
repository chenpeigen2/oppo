package com.android.wm.shell.freeform;

import android.app.ActivityManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface TaskChangeListener {
    void onNonTransitionTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onTaskMovingToBack(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onTaskMovingToFront(ActivityManager.RunningTaskInfo runningTaskInfo);

    void onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo);
}
