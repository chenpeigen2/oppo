package com.android.wm.shell.taskview;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.shared.annotations.ExternalThread;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class TaskViewFactoryController {
    private final TaskViewFactory mImpl;
    private final ShellExecutor mShellExecutor;
    private final SyncTransactionQueue mSyncQueue;
    private final ShellTaskOrganizer mTaskOrganizer;
    private final TaskViewController mTaskViewController;

    public TaskViewFactoryController(ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor, SyncTransactionQueue syncTransactionQueue) {
        this.mImpl = new TaskViewFactoryImpl(this, 0);
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mShellExecutor = shellExecutor;
        this.mSyncQueue = syncTransactionQueue;
        this.mTaskViewController = null;
    }

    public TaskViewFactory asTaskViewFactory() {
        return this.mImpl;
    }

    public void create(Context context, Executor executor, Consumer<TaskView> consumer) {
        TaskViewController taskViewController = this.mTaskViewController;
        TaskView taskView = new TaskView(context, taskViewController, new TaskViewTaskController(context, this.mTaskOrganizer, taskViewController, this.mSyncQueue));
        TaskViewFactoryController$$ExternalSyntheticLambda0 taskViewFactoryController$$ExternalSyntheticLambda0 = new TaskViewFactoryController$$ExternalSyntheticLambda0();
        taskViewFactoryController$$ExternalSyntheticLambda0.f$0 = consumer;
        taskViewFactoryController$$ExternalSyntheticLambda0.f$1 = taskView;
        VarHandle.storeStoreFence();
        executor.execute(taskViewFactoryController$$ExternalSyntheticLambda0);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class TaskViewFactoryImpl implements TaskViewFactory {
        private TaskViewFactoryImpl() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$create$0(Context context, Executor executor, Consumer consumer) {
            TaskViewFactoryController.this.create(context, executor, consumer);
        }

        @Override // com.android.wm.shell.taskview.TaskViewFactory
        @ExternalThread
        public void create(Context context, Executor executor, Consumer<TaskView> consumer) {
            ShellExecutor shellExecutor = TaskViewFactoryController.this.mShellExecutor;
            TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0 taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0 = new TaskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0();
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$0 = this;
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$1 = context;
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$2 = executor;
            taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0.f$3 = consumer;
            VarHandle.storeStoreFence();
            shellExecutor.execute(taskViewFactoryController$TaskViewFactoryImpl$$ExternalSyntheticLambda0);
        }

        public /* synthetic */ TaskViewFactoryImpl(TaskViewFactoryController taskViewFactoryController, int i) {
            this();
        }
    }

    public TaskViewFactoryController(ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor, SyncTransactionQueue syncTransactionQueue, TaskViewController taskViewController) {
        this.mImpl = new TaskViewFactoryImpl(this, 0);
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mShellExecutor = shellExecutor;
        this.mSyncQueue = syncTransactionQueue;
        this.mTaskViewController = taskViewController;
    }
}
