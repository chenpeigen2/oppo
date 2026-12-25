package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopImmersiveControllerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopImmersiveControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.shellInitProvider = provider;
        this.transitionsProvider = provider2;
        this.desktopUserRepositoriesProvider = provider3;
        this.displayControllerProvider = provider4;
        this.shellTaskOrganizerProvider = provider5;
        this.shellCommandHandlerProvider = provider6;
        this.desktopStateProvider = provider7;
    }

    public static WMShellModule_ProvideDesktopImmersiveControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new WMShellModule_ProvideDesktopImmersiveControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static Optional<DesktopImmersiveController> provideDesktopImmersiveController(ShellInit shellInit, Transitions transitions, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ShellCommandHandler shellCommandHandler, DesktopState desktopState) {
        Optional<DesktopImmersiveController> optionalProvideDesktopImmersiveController = WMShellModule.provideDesktopImmersiveController(shellInit, transitions, desktopUserRepositories, displayController, shellTaskOrganizer, shellCommandHandler, desktopState);
        optionalProvideDesktopImmersiveController.getClass();
        return optionalProvideDesktopImmersiveController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopImmersiveController> get() {
        return provideDesktopImmersiveController((ShellInit) this.shellInitProvider.get(), (Transitions) this.transitionsProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DisplayController) this.displayControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
