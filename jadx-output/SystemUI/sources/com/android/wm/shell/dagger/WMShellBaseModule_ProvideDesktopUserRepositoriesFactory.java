package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.Lazy;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideDesktopUserRepositoriesFactory implements Factory {
    private final Provider desktopStateProvider;
    private final Provider desktopUserRepositoriesProvider;

    private WMShellBaseModule_ProvideDesktopUserRepositoriesFactory(Provider provider, Provider provider2) {
        this.desktopStateProvider = provider;
        this.desktopUserRepositoriesProvider = provider2;
    }

    public static WMShellBaseModule_ProvideDesktopUserRepositoriesFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideDesktopUserRepositoriesFactory(provider, provider2);
    }

    public static Optional<DesktopUserRepositories> provideDesktopUserRepositories(DesktopState desktopState, Optional<Lazy> optional) {
        Optional<DesktopUserRepositories> optionalProvideDesktopUserRepositories = WMShellBaseModule.provideDesktopUserRepositories(desktopState, optional);
        optionalProvideDesktopUserRepositories.getClass();
        return optionalProvideDesktopUserRepositories;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopUserRepositories> get() {
        return provideDesktopUserRepositories((DesktopState) this.desktopStateProvider.get(), (Optional) this.desktopUserRepositoriesProvider.get());
    }
}
