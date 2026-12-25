package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.FreeformFallbackTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellModule_ProvideFreeformFallbackTransitionHandlerFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;

    private WMShellModule_ProvideFreeformFallbackTransitionHandlerFactory(Provider provider, Provider provider2) {
        this.desktopUserRepositoriesProvider = provider;
        this.desktopStateProvider = provider2;
    }

    public static WMShellModule_ProvideFreeformFallbackTransitionHandlerFactory create(Provider provider, Provider provider2) {
        return new WMShellModule_ProvideFreeformFallbackTransitionHandlerFactory(provider, provider2);
    }

    public static Optional<FreeformFallbackTransitionHandler> provideFreeformFallbackTransitionHandler(DesktopUserRepositories desktopUserRepositories, DesktopState desktopState) {
        Optional<FreeformFallbackTransitionHandler> optionalProvideFreeformFallbackTransitionHandler = WMShellModule.provideFreeformFallbackTransitionHandler(desktopUserRepositories, desktopState);
        optionalProvideFreeformFallbackTransitionHandler.getClass();
        return optionalProvideFreeformFallbackTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<FreeformFallbackTransitionHandler> get() {
        return provideFreeformFallbackTransitionHandler((DesktopUserRepositories) this.desktopUserRepositoriesProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
