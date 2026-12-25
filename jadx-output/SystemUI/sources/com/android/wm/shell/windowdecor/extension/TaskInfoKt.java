package com.android.wm.shell.windowdecor.extension;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.view.WindowInsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TaskInfoKt {
    public static final boolean getRequestingImmersive(TaskInfo taskInfo) {
        return (taskInfo.requestedVisibleTypes & WindowInsets.Type.statusBars()) == 0;
    }

    public static final boolean isDragResizable(TaskInfo taskInfo, boolean z) {
        return !z && taskInfo.isFreeform() && taskInfo.isVisibleRequested;
    }

    public static final boolean isFullscreen(TaskInfo taskInfo) {
        return taskInfo.getWindowingMode() == 1;
    }

    public static final boolean isLightCaptionBarAppearance(TaskInfo taskInfo) {
        ActivityManager.TaskDescription taskDescription = taskInfo.taskDescription;
        return ((taskDescription != null ? taskDescription.getTopOpaqueSystemBarsAppearance() : 0) & 256) != 0;
    }

    public static final boolean isMultiWindow(TaskInfo taskInfo) {
        return taskInfo.getWindowingMode() == 6;
    }

    public static final boolean isPinned(TaskInfo taskInfo) {
        return taskInfo.getWindowingMode() == 2;
    }

    public static final boolean isTransparentCaptionBarAppearance(TaskInfo taskInfo) {
        ActivityManager.TaskDescription taskDescription = taskInfo.taskDescription;
        return ((taskDescription != null ? taskDescription.getTopOpaqueSystemBarsAppearance() : 0) & 128) != 0;
    }
}
