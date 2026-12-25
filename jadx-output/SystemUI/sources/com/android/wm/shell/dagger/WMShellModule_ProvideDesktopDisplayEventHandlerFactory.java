package com.android.wm.shell.dagger;

import android.app.KeyguardManager;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopDisplayEventHandler;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.data.DesktopRepositoryInitializer;
import com.android.wm.shell.desktopmode.desktopfirst.DesktopDisplayModeController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopDisplayEventHandlerFactory implements Factory {
    private final Provider desksOrganizerProvider;
    private final Provider desksTransitionObserverProvider;
    private final Provider desktopDisplayModeControllerProvider;
    private final Provider desktopRepositoryInitializerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider displayControllerProvider;
    private final Provider keyguardManagerProvider;
    private final Provider mainScopeProvider;
    private final Provider rootTaskDisplayAreaOrganizerProvider;
    private final Provider shellControllerProvider;
    private final Provider shellInitProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopDisplayEventHandlerFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14) {
        this.shellInitProvider = provider;
        this.mainScopeProvider = provider2;
        this.shellControllerProvider = provider3;
        this.displayControllerProvider = provider4;
        this.rootTaskDisplayAreaOrganizerProvider = provider5;
        this.desksOrganizerProvider = provider6;
        this.desktopUserRepositoriesProvider = provider7;
        this.desktopTasksControllerProvider = provider8;
        this.desktopDisplayModeControllerProvider = provider9;
        this.desktopRepositoryInitializerProvider = provider10;
        this.desksTransitionObserverProvider = provider11;
        this.desktopStateProvider = provider12;
        this.transitionsProvider = provider13;
        this.keyguardManagerProvider = provider14;
    }

    public static WMShellModule_ProvideDesktopDisplayEventHandlerFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14) {
        return new WMShellModule_ProvideDesktopDisplayEventHandlerFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14);
    }

    public static Optional<DesktopDisplayEventHandler> provideDesktopDisplayEventHandler(ShellInit shellInit, CoroutineScope coroutineScope, ShellController shellController, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, DesksOrganizer desksOrganizer, Optional<DesktopUserRepositories> optional, Optional<DesktopTasksController> optional2, Optional<DesktopDisplayModeController> optional3, DesktopRepositoryInitializer desktopRepositoryInitializer, Optional<DesksTransitionObserver> optional4, DesktopState desktopState, Transitions transitions, KeyguardManager keyguardManager) {
        Optional<DesktopDisplayEventHandler> optionalProvideDesktopDisplayEventHandler = WMShellModule.provideDesktopDisplayEventHandler(shellInit, coroutineScope, shellController, displayController, rootTaskDisplayAreaOrganizer, desksOrganizer, optional, optional2, optional3, desktopRepositoryInitializer, optional4, desktopState, transitions, keyguardManager);
        optionalProvideDesktopDisplayEventHandler.getClass();
        return optionalProvideDesktopDisplayEventHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopDisplayEventHandler> get() {
        return provideDesktopDisplayEventHandler((ShellInit) this.shellInitProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (ShellController) this.shellControllerProvider.get(), (DisplayController) this.displayControllerProvider.get(), (RootTaskDisplayAreaOrganizer) this.rootTaskDisplayAreaOrganizerProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (Optional) this.desktopUserRepositoriesProvider.get(), (Optional) this.desktopTasksControllerProvider.get(), (Optional) this.desktopDisplayModeControllerProvider.get(), (DesktopRepositoryInitializer) this.desktopRepositoryInitializerProvider.get(), (Optional) this.desksTransitionObserverProvider.get(), (DesktopState) this.desktopStateProvider.get(), (Transitions) this.transitionsProvider.get(), (KeyguardManager) this.keyguardManagerProvider.get());
    }
}
