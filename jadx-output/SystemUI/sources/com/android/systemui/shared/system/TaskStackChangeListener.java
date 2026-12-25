package com.android.systemui.shared.system;

import android.app.ActivityManager;
import android.content.ComponentName;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public interface TaskStackChangeListener {
    default void onActivityPinned() {
    }

    default void onActivityRequestedOrientationChanged(int i) {
    }

    default void onActivityUnpinned() {
    }

    default void onLockTaskModeChanged(int i) {
    }

    default void onTaskCreated(int i, ComponentName componentName) {
    }

    default void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        onTaskMovedToFront(runningTaskInfo.taskId);
    }

    default void onTaskProfileLocked(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
    }

    default void onTaskRemoved(int i) {
    }

    default void onTaskStackChanged() {
    }

    default void onTaskStackChangedBackground() {
    }

    default void onTaskMovedToFront(int i) {
    }
}
