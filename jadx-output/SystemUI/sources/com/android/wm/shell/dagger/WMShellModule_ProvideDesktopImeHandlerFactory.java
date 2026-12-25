package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopImeHandler;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopImeHandlerFactory implements Factory {
    private final Provider animExecutorProvider;
    private final Provider contextProvider;
    private final Provider desktopModeWindowDecorViewModelProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider displayImeControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopImeHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        this.desktopUserRepositoriesProvider = provider;
        this.focusTransitionObserverProvider = provider2;
        this.displayImeControllerProvider = provider3;
        this.desktopModeWindowDecorViewModelProvider = provider4;
        this.displayControllerProvider = provider5;
        this.shellTaskOrganizerProvider = provider6;
        this.transitionsProvider = provider7;
        this.mainExecutorProvider = provider8;
        this.animExecutorProvider = provider9;
        this.contextProvider = provider10;
        this.shellInitProvider = provider11;
        this.desktopStateProvider = provider12;
    }

    public static WMShellModule_ProvideDesktopImeHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
        return new WMShellModule_ProvideDesktopImeHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12);
    }

    public static Optional<DesktopImeHandler> provideDesktopImeHandler(Optional<DesktopUserRepositories> optional, FocusTransitionObserver focusTransitionObserver, DisplayImeController displayImeController, Optional<DesktopModeWindowDecorViewModel> optional2, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, Context context, ShellInit shellInit, DesktopState desktopState) {
        Optional<DesktopImeHandler> optionalProvideDesktopImeHandler = WMShellModule.provideDesktopImeHandler(optional, focusTransitionObserver, displayImeController, optional2, displayController, shellTaskOrganizer, transitions, shellExecutor, shellExecutor2, context, shellInit, desktopState);
        optionalProvideDesktopImeHandler.getClass();
        return optionalProvideDesktopImeHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopImeHandler> get() {
        return provideDesktopImeHandler((Optional) this.desktopUserRepositoriesProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (DisplayImeController) this.displayImeControllerProvider.get(), (Optional) this.desktopModeWindowDecorViewModelProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (ShellExecutor) this.animExecutorProvider.get(), (Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
