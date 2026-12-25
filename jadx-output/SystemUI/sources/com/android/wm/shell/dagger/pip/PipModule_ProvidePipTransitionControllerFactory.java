package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipTransition;
import com.android.wm.shell.pip.PipTransitionController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PipModule_ProvidePipTransitionControllerFactory implements Factory {
    private final Provider legacyPipTransitionProvider;
    private final Provider newPipTransitionProvider;

    private PipModule_ProvidePipTransitionControllerFactory(Provider provider, Provider provider2) {
        this.legacyPipTransitionProvider = provider;
        this.newPipTransitionProvider = provider2;
    }

    public static PipModule_ProvidePipTransitionControllerFactory create(Provider provider, Provider provider2) {
        return new PipModule_ProvidePipTransitionControllerFactory(provider, provider2);
    }

    public static PipTransitionController providePipTransitionController(PipTransition pipTransition, com.android.wm.shell.pip2.phone.PipTransition pipTransition2) {
        PipTransitionController pipTransitionControllerProvidePipTransitionController = PipModule.providePipTransitionController(pipTransition, pipTransition2);
        pipTransitionControllerProvidePipTransitionController.getClass();
        return pipTransitionControllerProvidePipTransitionController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTransitionController get() {
        return providePipTransitionController((PipTransition) this.legacyPipTransitionProvider.get(), (com.android.wm.shell.pip2.phone.PipTransition) this.newPipTransitionProvider.get());
    }
}
