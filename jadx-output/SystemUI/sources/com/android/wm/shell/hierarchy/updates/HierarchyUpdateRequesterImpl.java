package com.android.wm.shell.hierarchy.updates;

import android.window.TaskAppearedInfo;
import android.window.TaskCreationParams;
import android.window.WindowContainerTransaction;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.hierarchy.ContainerHierarchy;
import com.android.wm.shell.hierarchy.containers.Container;
import com.android.wm.shell.hierarchy.modes.Mode;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HierarchyUpdateRequesterImpl implements HierarchyUpdateRequester {
    private final DisplayController displayController;
    private final ContainerHierarchy hierarchy;
    private final ShellTaskOrganizer shellTaskOrganizer;
    private final Transitions transitions;
    private final HierarchyUpdater updater;

    public HierarchyUpdateRequesterImpl(DisplayController displayController, Transitions transitions, ContainerHierarchy containerHierarchy, HierarchyUpdater hierarchyUpdater, ShellTaskOrganizer shellTaskOrganizer) {
        this.displayController = displayController;
        this.transitions = transitions;
        this.hierarchy = containerHierarchy;
        this.updater = hierarchyUpdater;
        this.shellTaskOrganizer = shellTaskOrganizer;
    }

    @Override // com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester
    public Container createTask(TaskCreationParams taskCreationParams, Mode mode) {
        if (taskCreationParams.getName() == null) {
            Path$$ExternalSyntheticBUOutline0.m("Root task must have an associated name");
            return null;
        }
        TaskAppearedInfo taskAppearedInfoCreateTask = this.shellTaskOrganizer.createTask(taskCreationParams, null);
        ContainerHierarchy containerHierarchy = this.hierarchy;
        taskAppearedInfoCreateTask.getClass();
        Container task = containerHierarchy.getTask(taskAppearedInfoCreateTask.getTaskInfo().taskId);
        task.getClass();
        if (mode != null) {
            task.setMode(mode);
        }
        return task;
    }

    @Override // com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester
    public void removeTask(Container container) {
        this.shellTaskOrganizer.deleteTask(container.getToken());
    }

    @Override // com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester
    public void updateDisplay(int i, WindowContainerTransaction windowContainerTransaction) {
        if (this.hierarchy.getDisplay(i) == null) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "Update requested for unknown display: ", ShellProtoLogGroup.WM_SHELL_MODES.getTag());
            return;
        }
        DisplayLayout displayLayout = this.displayController.getDisplayLayout(i);
        displayLayout.getClass();
        this.updater.updateDisplay(i, displayLayout, windowContainerTransaction);
    }

    @Override // com.android.wm.shell.hierarchy.updates.HierarchyUpdateRequester
    public void wm(String str, int i, WindowContainerTransaction windowContainerTransaction) {
        this.transitions.startTransition(i, windowContainerTransaction, null);
    }
}
