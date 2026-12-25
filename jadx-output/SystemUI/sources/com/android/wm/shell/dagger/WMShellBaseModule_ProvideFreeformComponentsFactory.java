package com.android.wm.shell.dagger;

import com.android.wm.shell.freeform.FreeformComponents;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideFreeformComponentsFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider freeformComponentsProvider;

    private WMShellBaseModule_ProvideFreeformComponentsFactory(Provider provider, Provider provider2) {
        this.freeformComponentsProvider = provider;
        this.desktopStateProvider = provider2;
    }

    public static WMShellBaseModule_ProvideFreeformComponentsFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideFreeformComponentsFactory(provider, provider2);
    }

    public static Optional<FreeformComponents> provideFreeformComponents(Optional<FreeformComponents> optional, DesktopState desktopState) {
        Optional<FreeformComponents> optionalProvideFreeformComponents = WMShellBaseModule.provideFreeformComponents(optional, desktopState);
        optionalProvideFreeformComponents.getClass();
        return optionalProvideFreeformComponents;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<FreeformComponents> get() {
        return provideFreeformComponents((Optional) this.freeformComponentsProvider.get(), (DesktopState) this.desktopStateProvider.get());
    }
}
