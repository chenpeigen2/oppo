package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.shared.bubbles.BubbleFlagHelper;
import com.android.wm.shell.taskview.TaskView;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BubbleTaskView {
    private final BubbleController bubbleController;
    private ComponentName componentName;
    private TaskView.Listener delegateListener;
    private boolean isCreated;
    private boolean isVisible;
    private final TaskView.Listener listener;
    private int taskId = -1;
    private boolean taskShouldBeRemoved;
    private final TaskView taskView;

    public BubbleTaskView(TaskView taskView, Executor executor, BubbleController bubbleController) {
        this.taskView = taskView;
        this.bubbleController = bubbleController;
        TaskView.Listener listener = new TaskView.Listener() { // from class: com.android.wm.shell.bubbles.BubbleTaskView$listener$1
            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onBackPressedOnTaskRoot(int i) {
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onBackPressedOnTaskRoot(i);
                }
            }

            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onInitialized() {
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onInitialized();
                }
            }

            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onReleased() {
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onReleased();
                }
            }

            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onSurfaceAlreadyCreated() {
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onSurfaceAlreadyCreated();
                }
            }

            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onTaskCreated(int i, ComponentName componentName) {
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onTaskCreated(i, componentName);
                }
                this.this$0.taskId = i;
                this.this$0.isCreated = true;
                this.this$0.componentName = componentName;
                this.this$0.isVisible = true;
            }

            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onTaskInfoChanged(runningTaskInfo);
                }
            }

            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onTaskRemovalStarted(int i) {
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onTaskRemovalStarted(i);
                }
            }

            @Override // com.android.wm.shell.taskview.TaskView.Listener
            public void onTaskVisibilityChanged(int i, boolean z) {
                this.this$0.isVisible = z;
                TaskView.Listener delegateListener = this.this$0.getDelegateListener();
                if (delegateListener != null) {
                    delegateListener.onTaskVisibilityChanged(i, z);
                }
            }
        };
        this.listener = listener;
        taskView.setListener(executor, listener);
    }

    private final void markTaskAsTrimmable(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        windowContainerTransaction.setTaskTrimmableFromRecents(runningTaskInfo.token, true);
        this.taskView.getController().getTaskOrganizer().applyTransaction(windowContainerTransaction);
    }

    public final void cleanup() {
        ActivityManager.RunningTaskInfo taskInfo = this.taskView.getTaskInfo();
        if (!BubbleFlagHelper.enableRootTaskForBubble()) {
            if (BubbleUtils.isBubbleToFullscreen(taskInfo) || BubbleUtils.isBubbleMovedToAnotherRootTask(taskInfo, this.bubbleController.getBubbleHelper())) {
                this.taskView.unregisterTask();
                return;
            } else {
                this.taskView.removeTask();
                return;
            }
        }
        if (taskInfo != null) {
            Bubble bubble = this.bubbleController.getBubble(taskInfo);
            if (bubble != null && !bubble.isChat() && !this.bubbleController.getBubbleHelper().isAppBubbleTask(taskInfo)) {
                this.taskView.unregisterTask();
                return;
            }
            if (BubbleUtils.isBubbleToFullscreen(taskInfo) || BubbleUtils.isBubbleMovedToAnotherRootTask(taskInfo, this.bubbleController.getBubbleHelper())) {
                this.taskView.unregisterTask();
                return;
            }
            boolean z = this.isCreated;
            TaskView taskView = this.taskView;
            if (z) {
                taskView.removeTask();
            } else {
                taskView.removeTask();
            }
        }
    }

    public final BubbleController getBubbleController() {
        return this.bubbleController;
    }

    public final ComponentName getComponentName() {
        return this.componentName;
    }

    public final TaskView.Listener getDelegateListener() {
        return this.delegateListener;
    }

    public final TaskView.Listener getListener() {
        return this.listener;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public final boolean getTaskShouldBeRemoved() {
        return this.taskShouldBeRemoved;
    }

    public final TaskView getTaskView() {
        return this.taskView;
    }

    public final boolean isCreated() {
        return this.isCreated;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setDelegateListener(TaskView.Listener listener) {
        this.delegateListener = listener;
    }

    public final void setTaskShouldBeRemoved(boolean z) {
        this.taskShouldBeRemoved = z;
    }
}
