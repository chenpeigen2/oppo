package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideShellDesktopStateFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider focusTransitionObserverProvider;
    private final Provider shellControllerProvider;
    private final Provider shellTaskOrganizerProvider;

    private WMShellModule_ProvideShellDesktopStateFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.desktopStateProvider = provider;
        this.desktopUserRepositoriesProvider = provider2;
        this.focusTransitionObserverProvider = provider3;
        this.shellControllerProvider = provider4;
        this.shellTaskOrganizerProvider = provider5;
    }

    public static WMShellModule_ProvideShellDesktopStateFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        return new WMShellModule_ProvideShellDesktopStateFactory(provider, provider2, provider3, provider4, provider5);
    }

    public static ShellDesktopState provideShellDesktopState(DesktopState desktopState, DesktopUserRepositories desktopUserRepositories, FocusTransitionObserver focusTransitionObserver, ShellController shellController, ShellTaskOrganizer shellTaskOrganizer) {
        ShellDesktopState shellDesktopStateProvideShellDesktopState = WMShellModule.provideShellDesktopState(desktopState, desktopUserRepositories, focusTransitionObserver, shellController, shellTaskOrganizer);
        shellDesktopStateProvideShellDesktopState.getClass();
        return shellDesktopStateProvideShellDesktopState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public ShellDesktopState get() {
        return provideShellDesktopState((DesktopState) this.desktopStateProvider.get(), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (FocusTransitionObserver) this.focusTransitionObserverProvider.get(), (ShellController) this.shellControllerProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get());
    }
}
