package com.android.wm.shell.compatui.api;

import android.app.TaskInfo;
import com.android.wm.shell.ShellTaskOrganizer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class CompatUIInfo {
    private final ShellTaskOrganizer.TaskListener listener;
    private final TaskInfo taskInfo;

    public CompatUIInfo(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        this.taskInfo = taskInfo;
        this.listener = taskListener;
    }

    public static /* synthetic */ CompatUIInfo copy$default(CompatUIInfo compatUIInfo, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener, int i, Object obj) {
        if ((i & 1) != 0) {
            taskInfo = compatUIInfo.taskInfo;
        }
        if ((i & 2) != 0) {
            taskListener = compatUIInfo.listener;
        }
        return compatUIInfo.copy(taskInfo, taskListener);
    }

    public final TaskInfo component1() {
        return this.taskInfo;
    }

    public final ShellTaskOrganizer.TaskListener component2() {
        return this.listener;
    }

    public final CompatUIInfo copy(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        return new CompatUIInfo(taskInfo, taskListener);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompatUIInfo)) {
            return false;
        }
        CompatUIInfo compatUIInfo = (CompatUIInfo) obj;
        return Intrinsics.areEqual(this.taskInfo, compatUIInfo.taskInfo) && Intrinsics.areEqual(this.listener, compatUIInfo.listener);
    }

    public final ShellTaskOrganizer.TaskListener getListener() {
        return this.listener;
    }

    public final int getTaskId() {
        return this.taskInfo.taskId;
    }

    public final TaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    public int hashCode() {
        int iHashCode = this.taskInfo.hashCode() * 31;
        ShellTaskOrganizer.TaskListener taskListener = this.listener;
        return iHashCode + (taskListener == null ? 0 : taskListener.hashCode());
    }

    public String toString() {
        return "CompatUIInfo(taskInfo=" + this.taskInfo + ", listener=" + this.listener + ")";
    }
}
