package com.android.wm.shell.dagger;

import android.app.KeyguardManager;
import android.content.Context;
import android.hardware.input.InputManager;
import android.view.accessibility.AccessibilityManager;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeKeyGestureHandler;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopModeKeyGestureHandlerFactory implements Factory {
    private final Provider accessibilityManagerProvider;
    private final Provider contextProvider;
    private final Provider desktopModeWindowDecorViewModelProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider inputManagerProvider;
    private final Provider keyguardManagerProvider;
    private final Provider mainExecutorProvider;
    private final Provider shellControllerProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellModule_ProvideDesktopModeKeyGestureHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13) {
        this.contextProvider = provider;
        this.desktopModeWindowDecorViewModelProvider = provider2;
        this.desktopTasksControllerProvider = provider3;
        this.desktopUserRepositoriesProvider = provider4;
        this.inputManagerProvider = provider5;
        this.shellTaskOrganizerProvider = provider6;
        this.focusTransitionObserverProvider = provider7;
        this.mainExecutorProvider = provider8;
        this.displayControllerProvider = provider9;
        this.desktopStateProvider = provider10;
        this.accessibilityManagerProvider = provider11;
        this.shellControllerProvider = provider12;
        this.keyguardManagerProvider = provider13;
    }

    public static WMShellModule_ProvideDesktopModeKeyGestureHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13) {
        return new WMShellModule_ProvideDesktopModeKeyGestureHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13);
    }

    public static Optional<DesktopModeKeyGestureHandler> provideDesktopModeKeyGestureHandler(Context context, Optional<DesktopModeWindowDecorViewModel> optional, Optional<DesktopTasksController> optional2, DesktopUserRepositories desktopUserRepositories, InputManager inputManager, ShellTaskOrganizer shellTaskOrganizer, FocusTransitionObserver focusTransitionObserver, ShellExecutor shellExecutor, DisplayController displayController, DesktopState desktopState, AccessibilityManager accessibilityManager, ShellController shellController, KeyguardManager keyguardManager) {
        Optional<DesktopModeKeyGestureHandler> optionalProvideDesktopModeKeyGestureHandler = WMShellModule.provideDesktopModeKeyGestureHandler(context, optional, optional2, desktopUserRepositories, inputManager, shellTaskOrganizer, focusTransitionObserver, shellExecutor, displayController, desktopState, accessibilityManager, shellController, keyguardManager);
        optionalProvideDesktopModeKeyGestureHandler.getClass();
        return optionalProvideDesktopModeKeyGestureHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopModeKeyGestureHandler> get() {
        return provideDesktopModeKeyGestureHandler((Context) this.contextProvider.get(), (Optional) this.desktopModeWindowDecorViewModelProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (InputManager) this.inputManagerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (AccessibilityManager) this.accessibilityManagerProvider.get(), (ShellController) this.shellControllerProvider.get(), (KeyguardManager) this.keyguardManagerProvider.get());
    }
}
