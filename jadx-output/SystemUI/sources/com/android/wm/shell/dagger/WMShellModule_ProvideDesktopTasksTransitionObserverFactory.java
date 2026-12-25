package com.android.wm.shell.dagger;

import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.DesktopMixedTransitionHandler;
import com.android.wm.shell.desktopmode.DesktopTasksTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideDesktopTasksTransitionObserverFactory implements Factory {
    private final Provider desktopMixedTransitionHandlerProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider desktopWallpaperActivityTokenProvider;
    private final Provider displayControllerProvider;
    private final Provider pinnedLayerControllerProvider;
    private final Provider shellInitProvider;
    private final Provider shellTaskOrganizerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideDesktopTasksTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.desktopUserRepositoriesProvider = provider;
        this.transitionsProvider = provider2;
        this.shellTaskOrganizerProvider = provider3;
        this.desktopMixedTransitionHandlerProvider = provider4;
        this.desktopWallpaperActivityTokenProvider = provider5;
        this.displayControllerProvider = provider6;
        this.pinnedLayerControllerProvider = provider7;
        this.desktopStateProvider = provider8;
        this.shellInitProvider = provider9;
    }

    public static WMShellModule_ProvideDesktopTasksTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        return new WMShellModule_ProvideDesktopTasksTransitionObserverFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
    }

    public static Optional<DesktopTasksTransitionObserver> provideDesktopTasksTransitionObserver(Optional<DesktopUserRepositories> optional, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, Optional<DesktopMixedTransitionHandler> optional2, DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider, DisplayController displayController, Optional<PinnedLayerController> optional3, DesktopState desktopState, ShellInit shellInit) {
        Optional<DesktopTasksTransitionObserver> optionalProvideDesktopTasksTransitionObserver = WMShellModule.provideDesktopTasksTransitionObserver(optional, transitions, shellTaskOrganizer, optional2, desktopWallpaperActivityTokenProvider, displayController, optional3, desktopState, shellInit);
        optionalProvideDesktopTasksTransitionObserver.getClass();
        return optionalProvideDesktopTasksTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopTasksTransitionObserver> get() {
        return provideDesktopTasksTransitionObserver((Optional) this.desktopUserRepositoriesProvider.get(), (Transitions) this.transitionsProvider.get(), (ShellTaskOrganizer) this.shellTaskOrganizerProvider.get(), (Optional) this.desktopMixedTransitionHandlerProvider.get(), (DesktopWallpaperActivityTokenProvider) this.desktopWallpaperActivityTokenProvider.get(), (DisplayController) this.displayControllerProvider.get(), (Optional) this.pinnedLayerControllerProvider.get(), (DesktopState) this.desktopStateProvider.get(), (ShellInit) this.shellInitProvider.get());
    }
}
