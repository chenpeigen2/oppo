package com.oplus.compat.app;

import android.app.ActivityManager;
import android.app.ITaskStackListener;
import android.content.ComponentName;
import android.window.TaskSnapshot;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
class IActivityTaskManagerNative$TaskStackListenerAfterS extends ITaskStackListener.Stub {
    private final ITaskStackListenerNative mListenerNative;

    public IActivityTaskManagerNative$TaskStackListenerAfterS(ITaskStackListenerNative iTaskStackListenerNative) {
    }

    public void onActivityDismissingDockedTask() {
    }

    public void onActivityForcedResizable(String str, int i, int i2) {
    }

    public void onActivityLaunchOnSecondaryDisplayFailed(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
    }

    public void onActivityLaunchOnSecondaryDisplayRerouted(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
    }

    public void onActivityPinned(String str, int i, int i2, int i3) {
        throw null;
    }

    public void onActivityRequestedOrientationChanged(int i, int i2) {
    }

    public void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3) {
    }

    public void onActivityRotation(int i) {
    }

    public void onActivityUnpinned() {
        throw null;
    }

    public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    public void onLockTaskModeChanged(int i) {
    }

    public void onRecentTaskListFrozenChanged(boolean z) {
    }

    public void onRecentTaskListUpdated() {
    }

    public void onTaskCreated(int i, ComponentName componentName) {
    }

    public void onTaskDescriptionChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        throw null;
    }

    public void onTaskDisplayChanged(int i, int i2) {
    }

    public void onTaskFocusChanged(int i, boolean z) {
    }

    public void onTaskMovedToBack(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    public void onTaskMovedToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    public void onTaskProfileLocked(int i, int i2) {
    }

    public void onTaskRemovalStarted(ActivityManager.RunningTaskInfo runningTaskInfo) {
    }

    public void onTaskRemoved(int i) {
    }

    public void onTaskRequestedOrientationChanged(int i, int i2) {
    }

    public void onTaskSnapshotChanged(int i, TaskSnapshot taskSnapshot) {
        throw null;
    }

    public void onTaskStackChanged() {
    }
}
