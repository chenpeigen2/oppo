package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.LaunchAdjacentController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesksOrganizerFactory implements Factory {
    private final Provider launchAdjacentControllerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellCommandHandlerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellModule_ProvideDesksOrganizerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.shellInitProvider = provider;
        this.shellCommandHandlerProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.launchAdjacentControllerProvider = provider4;
        this.rootTaskDisplayAreaOrganizerProvider = provider5;
    }

    public static WMShellModule_ProvideDesksOrganizerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideDesksOrganizerFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static DesksOrganizer provideDesksOrganizer(ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellTaskOrganizer shellTaskOrganizer, LaunchAdjacentController launchAdjacentController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer) {
        DesksOrganizer desksOrganizerProvideDesksOrganizer = WMShellModule.provideDesksOrganizer(shellInit, shellCommandHandler, shellTaskOrganizer, launchAdjacentController, rootTaskDisplayAreaOrganizer);
        desksOrganizerProvideDesksOrganizer.getClass();
        return desksOrganizerProvideDesksOrganizer;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public DesksOrganizer get() {
        return provideDesksOrganizer((ShellInit) this.shellInitProvider.get(), (ShellCommandHandler) this.shellCommandHandlerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (LaunchAdjacentController) this.launchAdjacentControllerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get());
    }
}
