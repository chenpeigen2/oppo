package com.android.wm.shell.dagger;

import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellBaseModule_ProvideOptionalDesktopStateFactory implements Factory {
    private final Provider desktopStateProvider;

    private WMShellBaseModule_ProvideOptionalDesktopStateFactory(Provider provider) {
        this.desktopStateProvider = provider;
    }

    public static WMShellBaseModule_ProvideOptionalDesktopStateFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideOptionalDesktopStateFactory(provider);
    }

    public static Optional<DesktopState> provideOptionalDesktopState(DesktopState desktopState) {
        Optional<DesktopState> optionalProvideOptionalDesktopState = WMShellBaseModule.provideOptionalDesktopState(desktopState);
        optionalProvideOptionalDesktopState.getClass();
        return optionalProvideOptionalDesktopState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopState> get() {
        return provideOptionalDesktopState((DesktopState) this.desktopStateProvider.get());
    }
}
