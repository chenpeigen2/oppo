package com.android.wm.shell.dagger.desktop;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DesktopModule_ProvideDesksControllerFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider userRepositoriesProvider;

    private DesktopModule_ProvideDesksControllerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.shellControllerProvider = provider;
        this.userRepositoriesProvider = provider2;
        this.desktopConfigProvider = provider3;
        this.desktopStateProvider = provider4;
        this.displayControllerProvider = provider5;
        this.desksOrganizerProvider = provider6;
        this.shellTaskOrganizerProvider = provider7;
    }

    public static DesktopModule_ProvideDesksControllerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        return new DesktopModule_ProvideDesksControllerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
    }

    public static DesksController provideDesksController(ShellController shellController, DesktopUserRepositories desktopUserRepositories, DesktopConfig desktopConfig, DesktopState desktopState, DisplayController displayController, DesksOrganizer desksOrganizer, ShellTaskOrganizer shellTaskOrganizer) {
        DesksController desksControllerProvideDesksController = DesktopModule.provideDesksController(shellController, desktopUserRepositories, desktopConfig, desktopState, displayController, desksOrganizer, shellTaskOrganizer);
        desksControllerProvideDesksController.getClass();
        return desksControllerProvideDesksController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesksController get() {
        return provideDesksController((ShellController) this.shellControllerProvider.get(), (DesktopUserRepositories) this.userRepositoriesProvider.get(), (DesktopConfig) this.desktopConfigProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get());
    }
}
