package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionHandler;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionObserver;
import com.android.wm.shell.desktopmode.multidesks.DesksController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.pinnedlayer.phone.PinnedLayerController;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFreeformFallbackTransitionObserverFactory implements Factory {
    private final Provider desksControllerProvider;
    private final Provider desksOrganizerProvider;
    private final Provider desktopConfigProvider;
    private final Provider desktopStateProvider;
    private final Provider desktopTasksControllerLazyProvider;
    private final Provider desktopUserRepositoriesProvider;
    private final Provider freeformFallbackTransitionHandlerProvider;
    private final Provider mainScopeImmediateProvider;
    private final Provider pinnedLayerControllerProvider;
    private final Provider transitionsProvider;

    private WMShellModule_ProvideFreeformFallbackTransitionObserverFactory(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.transitionsProvider = provider;
        this.mainScopeImmediateProvider = provider2;
        this.pinnedLayerControllerProvider = provider3;
        this.desktopTasksControllerLazyProvider = provider4;
        this.desktopUserRepositoriesProvider = provider5;
        this.desksOrganizerProvider = provider6;
        this.desksControllerProvider = provider7;
        this.desktopConfigProvider = provider8;
        this.freeformFallbackTransitionHandlerProvider = provider9;
        this.desktopStateProvider = provider10;
    }

    public static WMShellModule_ProvideFreeformFallbackTransitionObserverFactory create(Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        return new WMShellModule_ProvideFreeformFallbackTransitionObserverFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
    }

    public static Optional<FreeformFallbackTransitionObserver> provideFreeformFallbackTransitionObserver(Transitions transitions, CoroutineScope coroutineScope, Optional<PinnedLayerController> optional, Lazy lazy, DesktopUserRepositories desktopUserRepositories, DesksOrganizer desksOrganizer, DesksController desksController, DesktopConfig desktopConfig, Optional<FreeformFallbackTransitionHandler> optional2, DesktopState desktopState) {
        Optional<FreeformFallbackTransitionObserver> optionalProvideFreeformFallbackTransitionObserver = WMShellModule.provideFreeformFallbackTransitionObserver(transitions, coroutineScope, optional, lazy, desktopUserRepositories, desksOrganizer, desksController, desktopConfig, optional2, desktopState);
        optionalProvideFreeformFallbackTransitionObserver.getClass();
        return optionalProvideFreeformFallbackTransitionObserver;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<FreeformFallbackTransitionObserver> get() {
        return provideFreeformFallbackTransitionObserver((Transitions) this.transitionsProvider.get(), (CoroutineScope) this.mainScopeImmediateProvider.get(), (Optional) this.pinnedLayerControllerProvider.get(), DoubleCheck.lazy(this.desktopTasksControllerLazyProvider), (DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesksOrganizer) this.desksOrganizerProvider.get(), (DesksController) this.desksControllerProvider.get(), (DesktopConfig) this.desktopConfigProvider.get(), (Optional) this.freeformFallbackTransitionHandlerProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
