package com.android.wm.shell.dagger;

import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.desktopmode.homescreenpeeking.DesktopHomeScreenPeekController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesksTransitionObserverFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desktopHomeScreenPeekControllerProvider;
    private final Provider desktopModeEventLoggerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider desktopWallpaperActivityTokenProvider;
    private final Provider displayControllerProvider;
    private final Provider mainScopeProvider;
    private final Provider shellControllerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesksTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.desktopUserRepositoriesProvider = provider;
        this.desksOrganizerProvider = provider2;
        this.transitionsProvider = provider3;
        this.desktopWallpaperActivityTokenProvider = provider4;
        this.mainScopeProvider = provider5;
        this.desktopStateProvider = provider6;
        this.desktopModeEventLoggerProvider = provider7;
        this.shellControllerProvider = provider8;
        this.displayControllerProvider = provider9;
        this.desktopHomeScreenPeekControllerProvider = provider10;
    }

    public static WMShellModule_ProvideDesksTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new WMShellModule_ProvideDesksTransitionObserverFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static Optional<DesksTransitionObserver> provideDesksTransitionObserver(DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, Transitions transitions, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, CoroutineScope coroutineScope, DesktopState desktopState, DesktopModeEventLogger desktopModeEventLogger, ShellController shellController, DisplayController displayController, DesktopHomeScreenPeekController desktopHomeScreenPeekController) {
        Optional<DesksTransitionObserver> optionalProvideDesksTransitionObserver = WMShellModule.provideDesksTransitionObserver(desktopUserRepositories, desksOrganizer, transitions, desktopWallpaperActivityTokenProvider, coroutineScope, desktopState, desktopModeEventLogger, shellController, displayController, desktopHomeScreenPeekController);
        optionalProvideDesksTransitionObserver.getClass();
        return optionalProvideDesksTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesksTransitionObserver> get() {
        return provideDesksTransitionObserver((DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (Transitions) this.transitionsProvider.get(), (DesktopWallpaperActivityTokenProvider) this.desktopWallpaperActivityTokenProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (DesktopState) this.desktopStateProvider.get(), (DesktopModeEventLogger) this.desktopModeEventLoggerProvider.get(), (ShellController) this.shellControllerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (DesktopHomeScreenPeekController) this.desktopHomeScreenPeekControllerProvider.get());
    }
}
