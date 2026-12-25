package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import android.view.IWindowManager;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideWindowDecorViewModelFactory implements Factory {
    private final Provider bgExecutorProvider;
    private final Provider contextProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopModeWindowDecorViewModelProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider interactionJankMonitorProvider;
    private final Provider mainChoreographerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellInitProvider;
    private final Provider syncQueueProvider;
    private final Provider taskOrganizerProvider;
    private final Provider transitionsProvider;
    private final Provider windowDecorViewHostSupplierProvider;
    private final Provider windowManagerProvider;

    private WMShellModule_ProvideWindowDecorViewModelFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18) {
        this.contextProvider = provider;
        this.mainExecutorProvider = provider2;
        this.mainHandlerProvider = provider3;
        this.mainChoreographerProvider = provider4;
        this.bgExecutorProvider = provider5;
        this.shellInitProvider = provider6;
        this.windowManagerProvider = provider7;
        this.taskOrganizerProvider = provider8;
        this.displayControllerProvider = provider9;
        this.syncQueueProvider = provider10;
        this.transitionsProvider = provider11;
        this.rootTaskDisplayAreaOrganizerProvider = provider12;
        this.focusTransitionObserverProvider = provider13;
        this.windowDecorViewHostSupplierProvider = provider14;
        this.desktopModeWindowDecorViewModelProvider = provider15;
        this.desktopStateProvider = provider16;
        this.desktopConfigProvider = provider17;
        this.interactionJankMonitorProvider = provider18;
    }

    public static WMShellModule_ProvideWindowDecorViewModelFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18) {
        return new WMShellModule_ProvideWindowDecorViewModelFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18);
    }

    public static WindowDecorViewModel provideWindowDecorViewModel(Context context, ShellExecutor shellExecutor, Handler handler, Choreographer choreographer, ShellExecutor shellExecutor2, ShellInit shellInit, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, FocusTransitionObserver focusTransitionObserver, WindowDecorViewHostSupplier<WindowDecorViewHost> windowDecorViewHostSupplier, Optional<DesktopModeWindowDecorViewModel> optional, DesktopState desktopState, DesktopConfig desktopConfig, InteractionJankMonitor interactionJankMonitor) {
        WindowDecorViewModel windowDecorViewModelProvideWindowDecorViewModel = WMShellModule.provideWindowDecorViewModel(context, shellExecutor, handler, choreographer, shellExecutor2, shellInit, iWindowManager, shellTaskOrganizer, displayController, syncTransactionQueue, transitions, rootTaskDisplayAreaOrganizer, focusTransitionObserver, windowDecorViewHostSupplier, optional, desktopState, desktopConfig, interactionJankMonitor);
        windowDecorViewModelProvideWindowDecorViewModel.getClass();
        return windowDecorViewModelProvideWindowDecorViewModel;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public WindowDecorViewModel get() {
        return provideWindowDecorViewModel((Context) this.contextProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (Handler) this.mainHandlerProvider.get(), (Choreographer) this.mainChoreographerProvider.get(), (ShellExecutor) this.bgExecutorProvider.get(), (ShellInit) this.shellInitProvider.get(), (IWindowManager) this.windowManagerProvider.get(), (ShellTaskOrganizer) this.taskOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (SyncTransactionQueue) this.syncQueueProvider.get(), (Transitions) this.transitionsProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (WindowDecorViewHostSupplier) this.windowDecorViewHostSupplierProvider.get(), (Optional) this.desktopModeWindowDecorViewModelProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DesktopConfig) this.desktopConfigProvider.get(), (InteractionJankMonitor) this.interactionJankMonitorProvider.get());
    }
}
