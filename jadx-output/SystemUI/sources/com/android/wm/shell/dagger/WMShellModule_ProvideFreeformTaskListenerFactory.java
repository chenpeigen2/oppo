package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.DesktopModeLoggerTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.freeform.FreeformTaskListener;
import com.android.wm.shell.freeform.TaskChangeListener;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFreeformTaskListenerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopModeLoggerTransitionObserverProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider launchAdjacentControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider taskChangeListenerProvider;
    private final Provider windowDecorViewModelProvider;

    private WMShellModule_ProvideFreeformTaskListenerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.desktopUserRepositoriesProvider = provider4;
        this.desktopTasksControllerProvider = provider5;
        this.desktopModeLoggerTransitionObserverProvider = provider6;
        this.launchAdjacentControllerProvider = provider7;
        this.windowDecorViewModelProvider = provider8;
        this.taskChangeListenerProvider = provider9;
        this.desktopStateProvider = provider10;
    }

    public static WMShellModule_ProvideFreeformTaskListenerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new WMShellModule_ProvideFreeformTaskListenerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static FreeformTaskListener provideFreeformTaskListener(Context context, ShellInit shellInit, ShellTaskOrganizer shellTaskOrganizer, Optional<DesktopUserRepositories> optional, Optional<DesktopTasksController> optional2, DesktopModeLoggerTransitionObserver desktopModeLoggerTransitionObserver, LaunchAdjacentController launchAdjacentController, WindowDecorViewModel windowDecorViewModel, Optional<TaskChangeListener> optional3, DesktopState desktopState) {
        FreeformTaskListener freeformTaskListenerProvideFreeformTaskListener = WMShellModule.provideFreeformTaskListener(context, shellInit, shellTaskOrganizer, optional, optional2, desktopModeLoggerTransitionObserver, launchAdjacentController, windowDecorViewModel, optional3, desktopState);
        freeformTaskListenerProvideFreeformTaskListener.getClass();
        return freeformTaskListenerProvideFreeformTaskListener;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public FreeformTaskListener get() {
        return provideFreeformTaskListener((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Optional) this.desktopUserRepositoriesProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (DesktopModeLoggerTransitionObserver) this.desktopModeLoggerTransitionObserverProvider.get(), (LaunchAdjacentController) this.launchAdjacentControllerProvider.get(), (WindowDecorViewModel) this.windowDecorViewModelProvider.get(), (Optional) this.taskChangeListenerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
