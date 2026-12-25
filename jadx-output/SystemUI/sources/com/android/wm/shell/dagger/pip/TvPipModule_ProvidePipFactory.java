package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.tv.TvPipController;
import com.android.wm.shell.pip2.tv.TvPipController;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPipModule_ProvidePipFactory implements Factory {
    private final Provider pip1Provider;
    private final Provider pip2Provider;

    private TvPipModule_ProvidePipFactory(Provider provider, Provider provider2) {
        this.pip1Provider = provider;
        this.pip2Provider = provider2;
    }

    public static TvPipModule_ProvidePipFactory create(Provider provider, Provider provider2) {
        return new TvPipModule_ProvidePipFactory(provider, provider2);
    }

    public static Optional<Pip> providePip(Optional<TvPipController.TvPipImpl> optional, Optional<TvPipController.TvPipImpl> optional2) {
        Optional<Pip> optionalProvidePip = TvPipModule.providePip(optional, optional2);
        optionalProvidePip.getClass();
        return optionalProvidePip;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<Pip> get() {
        return providePip((Optional) this.pip1Provider.get(), (Optional) this.pip2Provider.get());
    }
}
