package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.tv.TvPipTransition;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPipModule_ProvidePipTransitionControllerFactory implements Factory {
    private final Provider legacyPipTransitionProvider;
    private final Provider newPipTransitionProvider;

    private TvPipModule_ProvidePipTransitionControllerFactory(Provider provider, Provider provider2) {
        this.legacyPipTransitionProvider = provider;
        this.newPipTransitionProvider = provider2;
    }

    public static TvPipModule_ProvidePipTransitionControllerFactory create(Provider provider, Provider provider2) {
        return new TvPipModule_ProvidePipTransitionControllerFactory(provider, provider2);
    }

    public static PipTransitionController providePipTransitionController(TvPipTransition tvPipTransition, com.android.wm.shell.pip2.tv.TvPipTransition tvPipTransition2) {
        PipTransitionController pipTransitionControllerProvidePipTransitionController = TvPipModule.providePipTransitionController(tvPipTransition, tvPipTransition2);
        pipTransitionControllerProvidePipTransitionController.getClass();
        return pipTransitionControllerProvidePipTransitionController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTransitionController get() {
        return providePipTransitionController((TvPipTransition) this.legacyPipTransitionProvider.get(), (com.android.wm.shell.pip2.tv.TvPipTransition) this.newPipTransitionProvider.get());
    }
}
