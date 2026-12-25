package com.android.wm.shell.dagger;

import com.android.wm.shell.desktopmode.api.DesktopMode;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import dagger.Lazy;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvidesDesktopModeFactory implements Factory {
    private final Provider desktopModeProvider;
    private final Provider desktopStateProvider;

    private WMShellBaseModule_ProvidesDesktopModeFactory(Provider provider, Provider provider2) {
        this.desktopStateProvider = provider;
        this.desktopModeProvider = provider2;
    }

    public static WMShellBaseModule_ProvidesDesktopModeFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvidesDesktopModeFactory(provider, provider2);
    }

    public static Optional<DesktopMode> providesDesktopMode(DesktopState desktopState, Optional<Lazy> optional) {
        Optional<DesktopMode> optionalProvidesDesktopMode = WMShellBaseModule.providesDesktopMode(desktopState, optional);
        optionalProvidesDesktopMode.getClass();
        return optionalProvidesDesktopMode;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<DesktopMode> get() {
        return providesDesktopMode((DesktopState) this.desktopStateProvider.get(), (Optional) this.desktopModeProvider.get());
    }
}
