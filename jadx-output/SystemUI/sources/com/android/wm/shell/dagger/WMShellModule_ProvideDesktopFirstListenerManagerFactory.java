package com.android.wm.shell.dagger;

import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopFirstListenerManager;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellModule_ProvideDesktopFirstListenerManagerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider displayControllerProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellInitProvider;

    private WMShellModule_ProvideDesktopFirstListenerManagerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.desktopStateProvider = provider;
        this.shellInitProvider = provider2;
        this.rootTaskDisplayAreaOrganizerProvider = provider3;
        this.displayControllerProvider = provider4;
    }

    public static WMShellModule_ProvideDesktopFirstListenerManagerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        return new WMShellModule_ProvideDesktopFirstListenerManagerFactory(provider, provider2, provider3, provider4);
    }

    public static Optional<DesktopFirstListenerManager> provideDesktopFirstListenerManager(DesktopState desktopState, ShellInit shellInit, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DisplayController displayController) {
        Optional<DesktopFirstListenerManager> optionalProvideDesktopFirstListenerManager = WMShellModule.provideDesktopFirstListenerManager(desktopState, shellInit, rootTaskDisplayAreaOrganizer, displayController);
        optionalProvideDesktopFirstListenerManager.getClass();
        return optionalProvideDesktopFirstListenerManager;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopFirstListenerManager> get() {
        return provideDesktopFirstListenerManager((DesktopState) this.desktopStateProvider.get(), (ShellInit) this.shellInitProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DisplayController) this.displayControllerProvider.get());
    }
}
