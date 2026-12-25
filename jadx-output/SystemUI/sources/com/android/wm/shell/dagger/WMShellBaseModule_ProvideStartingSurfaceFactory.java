package com.android.wm.shell.dagger;

import com.android.wm.shell.startingsurface.StartingSurface;
import com.android.wm.shell.startingsurface.StartingWindowController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideStartingSurfaceFactory implements Factory {
    private final Provider startingWindowControllerProvider;

    private WMShellBaseModule_ProvideStartingSurfaceFactory(Provider provider) {
        this.startingWindowControllerProvider = provider;
    }

    public static WMShellBaseModule_ProvideStartingSurfaceFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideStartingSurfaceFactory(provider);
    }

    public static Optional<StartingSurface> provideStartingSurface(StartingWindowController startingWindowController) {
        Optional<StartingSurface> optionalProvideStartingSurface = WMShellBaseModule.provideStartingSurface(startingWindowController);
        optionalProvideStartingSurface.getClass();
        return optionalProvideStartingSurface;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<StartingSurface> get() {
        return provideStartingSurface((StartingWindowController) this.startingWindowControllerProvider.get());
    }
}
