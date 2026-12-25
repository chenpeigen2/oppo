package com.android.wm.shell.taskview;

import android.annotation.Nullable;
import android.graphics.Rect;
import android.window.WindowContainerToken;
import com.android.internal.protolog.ProtoLogImpl_938057023;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class TaskViewRepository {
    private final ArrayList<TaskViewState> mTaskViews = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public class TaskViewState {
        public Rect mBounds = new Rect();
        final WeakReference<TaskViewTaskController> mTaskView;
        public boolean mVisible;

        public TaskViewState(TaskViewTaskController taskViewTaskController) {
            this.mTaskView = new WeakReference<>(taskViewTaskController);
        }

        @Nullable
        public TaskViewTaskController getTaskView() {
            return this.mTaskView.get();
        }
    }

    private int findAndPrune(TaskViewTaskController taskViewTaskController) {
        for (int size = this.mTaskViews.size() - 1; size >= 0; size--) {
            TaskViewTaskController taskViewTaskController2 = this.mTaskViews.get(size).mTaskView.get();
            if (taskViewTaskController2 == null) {
                this.mTaskViews.remove(size);
            } else if (taskViewTaskController2 == taskViewTaskController) {
                return size;
            }
        }
        return -1;
    }

    public void add(TaskViewTaskController taskViewTaskController) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2851108055160965488L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
        }
        if (contains(taskViewTaskController)) {
            return;
        }
        this.mTaskViews.add(new TaskViewState(taskViewTaskController));
    }

    @Nullable
    public TaskViewState byTaskView(TaskViewTaskController taskViewTaskController) {
        int iFindAndPrune = findAndPrune(taskViewTaskController);
        if (iFindAndPrune < 0) {
            return null;
        }
        return this.mTaskViews.get(iFindAndPrune);
    }

    @Nullable
    public TaskViewState byToken(WindowContainerToken windowContainerToken) {
        for (int size = this.mTaskViews.size() - 1; size >= 0; size--) {
            TaskViewTaskController taskViewTaskController = this.mTaskViews.get(size).mTaskView.get();
            if (taskViewTaskController == null) {
                this.mTaskViews.remove(size);
            } else if (taskViewTaskController.getTaskInfo() != null && taskViewTaskController.getTaskInfo().token.equals(windowContainerToken)) {
                return this.mTaskViews.get(size);
            }
        }
        return null;
    }

    public boolean contains(TaskViewTaskController taskViewTaskController) {
        return findAndPrune(taskViewTaskController) >= 0;
    }

    public void dump(PrintWriter printWriter, String str) {
        printWriter.print(str);
        printWriter.println("TaskViewRepository state:");
        printWriter.print(str);
        printWriter.println("  task view count: " + this.mTaskViews.size());
        ArrayList<TaskViewState> arrayList = this.mTaskViews;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TaskViewState taskViewState = arrayList.get(i);
            i++;
            TaskViewState taskViewState2 = taskViewState;
            printWriter.print(str);
            printWriter.println("    task view: " + taskViewState2.getTaskView());
            printWriter.print(str);
            printWriter.println("      is visible: " + taskViewState2.mVisible);
            printWriter.print(str);
            printWriter.println("      bounds: " + taskViewState2.mBounds);
        }
    }

    public boolean isEmpty() {
        if (this.mTaskViews.isEmpty()) {
            return true;
        }
        int size = this.mTaskViews.size() - 1;
        while (true) {
            ArrayList<TaskViewState> arrayList = this.mTaskViews;
            if (size < 0) {
                return arrayList.isEmpty();
            }
            if (arrayList.get(size).mTaskView.get() == null) {
                this.mTaskViews.remove(size);
            }
            size--;
        }
    }

    public void remove(TaskViewTaskController taskViewTaskController) {
        if (ProtoLogImpl_938057023.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_938057023.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -3605252749967674623L, 1L, Long.valueOf(taskViewTaskController.hashCode()));
        }
        int iFindAndPrune = findAndPrune(taskViewTaskController);
        if (iFindAndPrune < 0) {
            return;
        }
        this.mTaskViews.remove(iFindAndPrune);
    }
}
