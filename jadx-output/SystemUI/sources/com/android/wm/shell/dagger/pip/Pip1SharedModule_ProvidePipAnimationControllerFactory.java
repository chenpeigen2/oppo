package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip1SharedModule_ProvidePipAnimationControllerFactory implements Factory {
    private final Provider pipSurfaceTransactionHelperProvider;

    private Pip1SharedModule_ProvidePipAnimationControllerFactory(Provider provider) {
        this.pipSurfaceTransactionHelperProvider = provider;
    }

    public static Pip1SharedModule_ProvidePipAnimationControllerFactory create(Provider provider) {
        return new Pip1SharedModule_ProvidePipAnimationControllerFactory(provider);
    }

    public static PipAnimationController providePipAnimationController(PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        PipAnimationController pipAnimationControllerProvidePipAnimationController = Pip1SharedModule.providePipAnimationController(pipSurfaceTransactionHelper);
        pipAnimationControllerProvidePipAnimationController.getClass();
        return pipAnimationControllerProvidePipAnimationController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipAnimationController get() {
        return providePipAnimationController((PipSurfaceTransactionHelper) this.pipSurfaceTransactionHelperProvider.get());
    }
}
