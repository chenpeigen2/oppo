package com.android.wm.shell.dagger;

import com.android.wm.shell.startingsurface.StartingWindowTypeAlgorithm;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideStartingWindowTypeAlgorithmFactory implements Factory {
    private final Provider startingWindowTypeAlgorithmProvider;

    private WMShellBaseModule_ProvideStartingWindowTypeAlgorithmFactory(Provider provider) {
        this.startingWindowTypeAlgorithmProvider = provider;
    }

    public static WMShellBaseModule_ProvideStartingWindowTypeAlgorithmFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideStartingWindowTypeAlgorithmFactory(provider);
    }

    public static StartingWindowTypeAlgorithm provideStartingWindowTypeAlgorithm(Optional<StartingWindowTypeAlgorithm> optional) {
        StartingWindowTypeAlgorithm startingWindowTypeAlgorithmProvideStartingWindowTypeAlgorithm = WMShellBaseModule.provideStartingWindowTypeAlgorithm(optional);
        startingWindowTypeAlgorithmProvideStartingWindowTypeAlgorithm.getClass();
        return startingWindowTypeAlgorithmProvideStartingWindowTypeAlgorithm;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public StartingWindowTypeAlgorithm get() {
        return provideStartingWindowTypeAlgorithm((Optional) this.startingWindowTypeAlgorithmProvider.get());
    }
}
