package com.android.wm.shell.desktopmode.multidesks;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.TaskInfo;
import android.window.TransitionInfo;
import android.window.WindowContainerTransaction;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface DesksOrganizer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnCreateCallback {
        void onCreated(int i);
    }

    static /* synthetic */ void activateDesk$default(DesksOrganizer desksOrganizer, WindowContainerTransaction windowContainerTransaction, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: activateDesk");
            return;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        desksOrganizer.activateDesk(windowContainerTransaction, i, z);
    }

    static /* synthetic */ void deactivateDesk$default(DesksOrganizer desksOrganizer, WindowContainerTransaction windowContainerTransaction, int i, boolean z, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: deactivateDesk");
            return;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        desksOrganizer.deactivateDesk(windowContainerTransaction, i, z);
    }

    static /* synthetic */ void moveTaskToDesk$default(DesksOrganizer desksOrganizer, WindowContainerTransaction windowContainerTransaction, int i, TaskInfo taskInfo, boolean z, int i2, Object obj) {
        if (obj != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Super calls with default arguments not supported in this target, function: moveTaskToDesk");
            return;
        }
        if ((i2 & 8) != 0) {
            z = false;
        }
        desksOrganizer.moveTaskToDesk(windowContainerTransaction, i, taskInfo, z);
    }

    void activateDesk(WindowContainerTransaction windowContainerTransaction, int i, boolean z);

    void addLaunchDeskToActivityOptions(ActivityOptions activityOptions, int i);

    void addOnDesktopTaskInfoChangedListener(Function1 function1);

    void addOnDesktopTaskVanishedListener(Function1 function1);

    void createDesk(int i, int i2, OnCreateCallback onCreateCallback);

    @Deprecated
    Integer createDeskImmediate(int i, int i2);

    void deactivateDesk(WindowContainerTransaction windowContainerTransaction, int i, boolean z);

    Integer getDeskAtEnd(TransitionInfo.Change change);

    Integer getDeskIdFromChange(TransitionInfo.Change change);

    Integer getDeskIdFromTaskInfo(TaskInfo taskInfo);

    boolean isDeskActiveAtEnd(TransitionInfo.Change change, int i);

    boolean isDeskChange(TransitionInfo.Change change);

    boolean isDeskChange(TransitionInfo.Change change, int i);

    boolean isMinimizedInDeskAtEnd(TransitionInfo.Change change);

    boolean isTaskInDesk(int i, int i2);

    void minimizeTask(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo);

    void moveDeskToDisplay(WindowContainerTransaction windowContainerTransaction, int i, int i2, boolean z);

    void moveTaskToDesk(WindowContainerTransaction windowContainerTransaction, int i, TaskInfo taskInfo, boolean z);

    void removeDesk(WindowContainerTransaction windowContainerTransaction, int i, int i2);

    void reorderTaskToFront(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo);

    void setBackPressOnDeskListener(Function1 function1);

    void unminimizeTask(WindowContainerTransaction windowContainerTransaction, int i, ActivityManager.RunningTaskInfo runningTaskInfo);

    void warmUpDefaultDesk(int i, int i2);
}
