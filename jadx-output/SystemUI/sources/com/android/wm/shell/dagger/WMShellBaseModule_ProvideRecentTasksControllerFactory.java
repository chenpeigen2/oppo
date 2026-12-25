package com.android.wm.shell.dagger;

import android.app.ActivityTaskManager;
import android.content.Context;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.TaskStackTransitionObserver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideRecentTasksControllerFactory implements Factory {
    private final Provider activityTaskManagerProvider;
    private final Provider contextProvider;
    private final Provider desktopModeCompatPolicyProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider taskStackListenerProvider;
    private final Provider taskStackTransitionObserverProvider;

    private WMShellBaseModule_ProvideRecentTasksControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellControllerProvider = provider3;
        this.shellCommandHandlerProvider = provider4;
        this.taskStackListenerProvider = provider5;
        this.activityTaskManagerProvider = provider6;
        this.desktopUserRepositoriesProvider = provider7;
        this.taskStackTransitionObserverProvider = provider8;
        this.mainExecutorProvider = provider9;
        this.desktopStateProvider = provider10;
        this.desktopModeCompatPolicyProvider = provider11;
    }

    public static WMShellBaseModule_ProvideRecentTasksControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11) {
        return new WMShellBaseModule_ProvideRecentTasksControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
    }

    public static Optional<RecentTasksController> provideRecentTasksController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, TaskStackListenerImpl taskStackListenerImpl, ActivityTaskManager activityTaskManager, Optional<DesktopUserRepositories> optional, TaskStackTransitionObserver taskStackTransitionObserver, ShellExecutor shellExecutor, DesktopState desktopState, DesktopModeCompatPolicy desktopModeCompatPolicy) {
        Optional<RecentTasksController> optionalProvideRecentTasksController = WMShellBaseModule.provideRecentTasksController(context, shellInit, shellController, shellCommandHandler, taskStackListenerImpl, activityTaskManager, optional, taskStackTransitionObserver, shellExecutor, desktopState, desktopModeCompatPolicy);
        optionalProvideRecentTasksController.getClass();
        return optionalProvideRecentTasksController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<RecentTasksController> get() {
        return provideRecentTasksController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (TaskStackListenerImpl) this.taskStackListenerProvider.get(), (ActivityTaskManager) this.activityTaskManagerProvider.get(), (Optional) this.desktopUserRepositoriesProvider.get(), (TaskStackTransitionObserver) this.taskStackTransitionObserverProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DesktopModeCompatPolicy) this.desktopModeCompatPolicyProvider.get());
    }
}
