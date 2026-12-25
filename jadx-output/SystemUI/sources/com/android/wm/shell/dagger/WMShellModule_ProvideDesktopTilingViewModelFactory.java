package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopTilingViewModelFactory implements Factory {
    private final Provider bgScopeProvider;
    private final Provider contextProvider;
    private final Provider desktopModeEventLoggerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider mainDispatcherProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainImmediateScopeProvider;
    private final Provider returnToDragStartAnimatorProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider syncQueueProvider;
    private final Provider toggleResizeDesktopTaskTransitionHandlerProvider;
    private final Provider transitionsProvider;
    private final Provider windowDecorTaskResourceLoaderProvider;

    private WMShellModule_ProvideDesktopTilingViewModelFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        this.contextProvider = provider;
        this.mainDispatcherProvider = provider2;
        this.mainImmediateScopeProvider = provider3;
        this.bgScopeProvider = provider4;
        this.displayControllerProvider = provider5;
        this.rootTaskDisplayAreaOrganizerProvider = provider6;
        this.syncQueueProvider = provider7;
        this.transitionsProvider = provider8;
        this.shellTaskOrganizerProvider = provider9;
        this.toggleResizeDesktopTaskTransitionHandlerProvider = provider10;
        this.returnToDragStartAnimatorProvider = provider11;
        this.desktopUserRepositoriesProvider = provider12;
        this.desktopModeEventLoggerProvider = provider13;
        this.windowDecorTaskResourceLoaderProvider = provider14;
        this.focusTransitionObserverProvider = provider15;
        this.mainExecutorProvider = provider16;
        this.desktopStateProvider = provider17;
        this.shellInitProvider = provider18;
        this.shellControllerProvider = provider19;
        this.interactionJankMonitorProvider = provider20;
    }

    public static WMShellModule_ProvideDesktopTilingViewModelFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20) {
        return new WMShellModule_ProvideDesktopTilingViewModelFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20);
    }

    public static DesktopTilingDecorViewModel provideDesktopTilingViewModel(Context context, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SyncTransactionQueue syncTransactionQueue, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, ReturnToDragStartAnimator returnToDragStartAnimator, DesktopUserRepositories desktopUserRepositories, DesktopModeEventLogger desktopModeEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, FocusTransitionObserver focusTransitionObserver, ShellExecutor shellExecutor, DesktopState desktopState, ShellInit shellInit, ShellController shellController, InteractionJankMonitor interactionJankMonitor) {
        DesktopTilingDecorViewModel desktopTilingDecorViewModelProvideDesktopTilingViewModel = WMShellModule.provideDesktopTilingViewModel(context, mainCoroutineDispatcher, coroutineScope, coroutineScope2, displayController, rootTaskDisplayAreaOrganizer, syncTransactionQueue, transitions, shellTaskOrganizer, toggleResizeDesktopTaskTransitionHandler, returnToDragStartAnimator, desktopUserRepositories, desktopModeEventLogger, windowDecorTaskResourceLoader, focusTransitionObserver, shellExecutor, desktopState, shellInit, shellController, interactionJankMonitor);
        desktopTilingDecorViewModelProvideDesktopTilingViewModel.getClass();
        return desktopTilingDecorViewModelProvideDesktopTilingViewModel;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopTilingDecorViewModel get() {
        return provideDesktopTilingViewModel((Context) this.contextProvider.get(), (MainCoroutineDispatcher) this.mainDispatcherProvider.get(), (CoroutineScope) this.mainImmediateScopeProvider.get(), (CoroutineScope) this.bgScopeProvider.get(), (DisplayController) this.displayControllerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ToggleResizeDesktopTaskTransitionHandler) this.toggleResizeDesktopTaskTransitionHandlerProvider.get(), (ReturnToDragStartAnimator) this.returnToDragStartAnimatorProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesktopModeEventLogger) this.desktopModeEventLoggerProvider.get(), (WindowDecorTaskResourceLoader) this.windowDecorTaskResourceLoaderProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (DesktopState) this.desktopStateProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellController) this.shellControllerProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get());
    }
}
