package com.android.wm.shell.dagger.desktop;

import com.android.wm.shell.desktopmode.DesktopModeShellCommandHandler;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModule_ProvideDesktopModeShellCommandHandlerFactory implements Factory {
    private final Provider controllerProvider;
    private final Provider desktopHomeScreenPeekControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellDesktopStateProvider;
    private final Provider shellInitProvider;
    private final Provider userRepositoriesProvider;

    private DesktopModule_ProvideDesktopModeShellCommandHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.controllerProvider = provider;
        this.focusTransitionObserverProvider = provider2;
        this.userRepositoriesProvider = provider3;
        this.shellDesktopStateProvider = provider4;
        this.shellCommandHandlerProvider = provider5;
        this.shellControllerProvider = provider6;
        this.shellInitProvider = provider7;
        this.desktopHomeScreenPeekControllerProvider = provider8;
    }

    public static DesktopModule_ProvideDesktopModeShellCommandHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        return new DesktopModule_ProvideDesktopModeShellCommandHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
    }

    public static DesktopModeShellCommandHandler provideDesktopModeShellCommandHandler(Optional<DesktopTasksController> optional, FocusTransitionObserver focusTransitionObserver, DesktopUserRepositories desktopUserRepositories, ShellDesktopState shellDesktopState, ShellCommandHandler shellCommandHandler, ShellController shellController, ShellInit shellInit, DesktopHomeScreenPeekController desktopHomeScreenPeekController) {
        DesktopModeShellCommandHandler desktopModeShellCommandHandlerProvideDesktopModeShellCommandHandler = DesktopModule.provideDesktopModeShellCommandHandler(optional, focusTransitionObserver, desktopUserRepositories, shellDesktopState, shellCommandHandler, shellController, shellInit, desktopHomeScreenPeekController);
        desktopModeShellCommandHandlerProvideDesktopModeShellCommandHandler.getClass();
        return desktopModeShellCommandHandlerProvideDesktopModeShellCommandHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesktopModeShellCommandHandler get() {
        return provideDesktopModeShellCommandHandler((Optional) this.controllerProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (DesktopUserRepositories) this.userRepositoriesProvider.get(), (ShellDesktopState) this.shellDesktopStateProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellInit) this.shellInitProvider.get(), (DesktopHomeScreenPeekController) this.desktopHomeScreenPeekControllerProvider.get());
    }
}
