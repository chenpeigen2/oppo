package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.content.Context;
import android.view.SurfaceControl;
import android.window.TaskAppearedInfo;
import android.window.TaskCreationParams;
import android.window.TaskPropertiesRequest;
import android.window.WindowContainerToken;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.shared.bubbles.BubbleFeatureConfig;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.taskview.TaskViewRootTask;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public final class BubbleRootTask implements ShellTaskOrganizer.TaskListener, TaskViewRootTask {
    private final Context context;
    private ActivityManager.RunningTaskInfo rootTaskInfo;
    private final ShellTaskOrganizer taskOrganizer;
    private WindowContainerToken visibilityBarrierToken;

    public BubbleRootTask(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, BubbleFeatureConfig bubbleFeatureConfig) {
        this.context = context;
        this.taskOrganizer = shellTaskOrganizer;
        if (BubbleFlagHelper.enableRootTaskForBubble() && bubbleFeatureConfig.areAppBubblesSupported()) {
            shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.bubbles.BubbleRootTask.1
                @Override // java.lang.Runnable
                public final void run() {
                    BubbleRootTask.this.onInit();
                }
            }, this);
        }
    }

    private final void addVisibilityBarrier(WindowContainerToken windowContainerToken) {
        ActivityManager.RunningTaskInfo taskInfo;
        TaskAppearedInfo taskAppearedInfoCreateTask = this.taskOrganizer.createTask(new TaskCreationParams.Builder().setName("Bubbles-visibility-barrier").setDisplayId(this.context.getDisplayId()).setParentContainer(windowContainerToken).setVisibilityBarrier(true).build(), this);
        WindowContainerToken windowContainerToken2 = (taskAppearedInfoCreateTask == null || (taskInfo = taskAppearedInfoCreateTask.getTaskInfo()) == null) ? null : taskInfo.token;
        this.visibilityBarrierToken = windowContainerToken2;
        if (windowContainerToken2 == null) {
            BubbleLog.e$default("Failed to create Bubble visibility barrier", null, null, 6, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        try {
            if (this.taskOrganizer.createTask(new TaskCreationParams.Builder().setName("Bubbles").setDisplayId(this.context.getDisplayId()).setWindowingMode(6).setOnTop(false).setTaskPropertiesRequest(new TaskPropertiesRequest().setIgnoreInsets(true).setDisableAppCompatRoundedCorners(true).setReparentLeafTaskIfRelaunchFromHome(true).setDisallowOverrideWindowingModeForChildren(true).setPreserveLeafTaskIfRelaunch(true).setInterceptBackPressedOnTaskRoot(true).setTaskForceExcludedFromRecents(true).setDisablePip(true).setDisableLaunchAdjacent(true).setForceTranslucent(true).setForceLeafTasksNonOccluding(true)).build(), this) == null) {
                BubbleLog.e$default("Failed to create Bubble root Task", null, null, 6, null);
            }
        } catch (IllegalArgumentException e) {
            BubbleLog.e$default("Failed to create Bubble root Task: displayId=%d windowingMode=%d reason=%s", new Object[]{Integer.valueOf(this.context.getDisplayId()), 6, e.getMessage()}, null, 4, null);
        }
    }

    @Override // com.android.wm.shell.taskview.TaskViewRootTask
    public ActivityManager.RunningTaskInfo getRootTaskInfo() {
        return this.rootTaskInfo;
    }

    public final int getTaskId() {
        ActivityManager.RunningTaskInfo rootTaskInfo = getRootTaskInfo();
        if (rootTaskInfo != null) {
            return rootTaskInfo.taskId;
        }
        return -1;
    }

    public final WindowContainerToken getVisibilityBarrierToken() {
        return this.visibilityBarrierToken;
    }

    public final WindowContainerToken getWindowContainerToken() {
        ActivityManager.RunningTaskInfo rootTaskInfo = getRootTaskInfo();
        if (rootTaskInfo != null) {
            return rootTaskInfo.token;
        }
        return null;
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskAppearedListener
    public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        if (getRootTaskInfo() != null) {
            return;
        }
        this.rootTaskInfo = runningTaskInfo;
        addVisibilityBarrier(runningTaskInfo.token);
    }

    @Override // com.android.wm.shell.ShellTaskOrganizer.TaskInfoChangedListener
    public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (Intrinsics.areEqual(runningTaskInfo != null ? runningTaskInfo.token : null, getWindowContainerToken())) {
            this.rootTaskInfo = runningTaskInfo;
        }
    }
}
