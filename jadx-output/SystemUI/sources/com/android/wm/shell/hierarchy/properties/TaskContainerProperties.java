package com.android.wm.shell.hierarchy.properties;

import android.app.ActivityManager;
import android.window.TransitionInfo;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.ComponentUtils;
import com.android.wm.shell.dagger.hierarchy.WmSyncedProperty;
import com.android.wm.shell.hierarchy.updates.HierarchyChangeFlags;
import com.android.wm.shell.hierarchy.updates.HierarchySnapshot;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TaskContainerProperties extends ContainerProperties {
    private ActivityManager.RunningTaskInfo taskInfo;

    public TaskContainerProperties(@WmSyncedProperty ActivityManager.RunningTaskInfo runningTaskInfo) {
        super(runningTaskInfo.userId);
        this.taskInfo = runningTaskInfo;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public TaskContainerProperties copy() {
        TaskContainerProperties taskContainerProperties = new TaskContainerProperties(new ActivityManager.RunningTaskInfo(this.taskInfo));
        taskContainerProperties.copyFrom(this);
        return taskContainerProperties;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void diff(ContainerProperties containerProperties, HierarchyChangeFlags hierarchyChangeFlags) {
        super.diff(containerProperties, hierarchyChangeFlags);
        TaskContainerProperties taskContainerProperties = (TaskContainerProperties) containerProperties;
        hierarchyChangeFlags.compareAndSet(this.taskInfo.taskDescription, taskContainerProperties.taskInfo.taskDescription, 401);
        hierarchyChangeFlags.compareAndSet(this.taskInfo.pictureInPictureParams, taskContainerProperties.taskInfo.pictureInPictureParams, HierarchySnapshot.CHANGED_PIP_PARAMS);
    }

    public final int getTaskId() {
        return this.taskInfo.taskId;
    }

    public final ActivityManager.RunningTaskInfo getTaskInfo() {
        return this.taskInfo;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String getTypeName() {
        return ListPopupWindow$$ExternalSyntheticOutline0.m(getTaskId(), "Task#");
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public String propsToString() {
        int taskId = getTaskId();
        String packageName = ComponentUtils.getPackageName(this.taskInfo);
        String strPropsToString = super.propsToString();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(taskId, "#", " pkg=", packageName, " | ");
        sbM.append(strPropsToString);
        return sbM.toString();
    }

    public final void setTaskInfo(ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.taskInfo = runningTaskInfo;
    }

    public final void updateFromTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ActivityManager.RunningTaskInfo runningTaskInfo2 = this.taskInfo;
        runningTaskInfo2.taskDescription = runningTaskInfo.taskDescription;
        runningTaskInfo2.pictureInPictureParams = runningTaskInfo.pictureInPictureParams;
    }

    @Override // com.android.wm.shell.hierarchy.properties.ContainerProperties
    public void updateFromWindowChange(TransitionInfo.Change change) {
        ActivityManager.RunningTaskInfo taskInfo = change.getTaskInfo();
        super.updateFromWindowChange(change);
        if (taskInfo == null) {
            return;
        }
        this.taskInfo = taskInfo;
        setConfig(taskInfo.configuration);
    }
}
