package com.android.wm.shell.dagger;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.view.IWindowManager;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopDisplayModeControllerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopWallpaperActivityTokenProvider;
    private final Provider deviceStateManagerProvider;
    private final Provider displayControllerProvider;
    private final Provider inputManagerProvider;
    private final Provider mainExecutorProvider;
    private final Provider mainHandlerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;
    private final Provider windowManagerProvider;

    private WMShellModule_ProvideDesktopDisplayModeControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        this.contextProvider = provider;
        this.shellInitProvider = provider2;
        this.shellCommandHandlerProvider = provider3;
        this.shellControllerProvider = provider4;
        this.transitionsProvider = provider5;
        this.rootTaskDisplayAreaOrganizerProvider = provider6;
        this.windowManagerProvider = provider7;
        this.shellTaskOrganizerProvider = provider8;
        this.desktopWallpaperActivityTokenProvider = provider9;
        this.inputManagerProvider = provider10;
        this.displayControllerProvider = provider11;
        this.mainHandlerProvider = provider12;
        this.mainExecutorProvider = provider13;
        this.desktopStateProvider = provider14;
        this.deviceStateManagerProvider = provider15;
    }

    public static WMShellModule_ProvideDesktopDisplayModeControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15) {
        return new WMShellModule_ProvideDesktopDisplayModeControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
    }

    public static Optional<DesktopDisplayModeController> provideDesktopDisplayModeController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, InputManager inputManager, DisplayController displayController, Handler handler, ShellExecutor shellExecutor, DesktopState desktopState, DeviceStateManager deviceStateManager) {
        Optional<DesktopDisplayModeController> optionalProvideDesktopDisplayModeController = WMShellModule.provideDesktopDisplayModeController(context, shellInit, shellCommandHandler, shellController, transitions, rootTaskDisplayAreaOrganizer, iWindowManager, shellTaskOrganizer, desktopWallpaperActivityTokenProvider, inputManager, displayController, handler, shellExecutor, desktopState, deviceStateManager);
        optionalProvideDesktopDisplayModeController.getClass();
        return optionalProvideDesktopDisplayModeController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopDisplayModeController> get() {
        return provideDesktopDisplayModeController((Context) this.contextProvider.get(), (ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellController) this.shellControllerProvider.get(), (Transitions) this.transitionsProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (IWindowManager) this.windowManagerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (DesktopWallpaperActivityTokenProvider) this.desktopWallpaperActivityTokenProvider.get(), (InputManager) this.inputManagerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Handler) this.mainHandlerProvider.get(), (ShellExecutor) this.mainExecutorProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DeviceStateManager) this.deviceStateManagerProvider.get());
    }
}
