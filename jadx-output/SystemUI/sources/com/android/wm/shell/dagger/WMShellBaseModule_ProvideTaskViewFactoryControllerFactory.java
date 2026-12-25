package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.taskview.TaskViewFactoryController;
import com.android.wm.shell.taskview.TaskViewTransitions;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideTaskViewFactoryControllerFactory implements Factory {
    private final Provider mainExecutorProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider syncQueueProvider;
    private final Provider taskViewTransitionsProvider;

    private WMShellBaseModule_ProvideTaskViewFactoryControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.shellTaskOrganizerProvider = provider;
        this.mainExecutorProvider = provider2;
        this.syncQueueProvider = provider3;
        this.taskViewTransitionsProvider = provider4;
    }

    public static WMShellBaseModule_ProvideTaskViewFactoryControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellBaseModule_ProvideTaskViewFactoryControllerFactory(provider, provider2, provider3, provider4);
    }

    public static TaskViewFactoryController provideTaskViewFactoryController(ShellTaskOrganizer shellTaskOrganizer, ShellExecutor shellExecutor, SyncTransactionQueue syncTransactionQueue, TaskViewTransitions taskViewTransitions) {
        TaskViewFactoryController taskViewFactoryControllerProvideTaskViewFactoryController = WMShellBaseModule.provideTaskViewFactoryController(shellTaskOrganizer, shellExecutor, syncTransactionQueue, taskViewTransitions);
        taskViewFactoryControllerProvideTaskViewFactoryController.getClass();
        return taskViewFactoryControllerProvideTaskViewFactoryController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TaskViewFactoryController get() {
        return provideTaskViewFactoryController((ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (TaskViewTransitions) this.taskViewTransitionsProvider.get());
    }
}
