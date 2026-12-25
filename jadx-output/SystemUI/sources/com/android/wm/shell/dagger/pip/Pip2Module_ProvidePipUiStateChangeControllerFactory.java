package com.android.wm.shell.dagger.pip;

import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.pip2.phone.PipUiStateChangeController;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipUiStateChangeControllerFactory implements Factory {
    private final Provider pipDisplayLayoutStateProvider;
    private final Provider pipTransitionStateProvider;

    private Pip2Module_ProvidePipUiStateChangeControllerFactory(Provider provider, Provider provider2) {
        this.pipTransitionStateProvider = provider;
        this.pipDisplayLayoutStateProvider = provider2;
    }

    public static Pip2Module_ProvidePipUiStateChangeControllerFactory create(Provider provider, Provider provider2) {
        return new Pip2Module_ProvidePipUiStateChangeControllerFactory(provider, provider2);
    }

    public static PipUiStateChangeController providePipUiStateChangeController(PipTransitionState pipTransitionState, PipDisplayLayoutState pipDisplayLayoutState) {
        PipUiStateChangeController pipUiStateChangeControllerProvidePipUiStateChangeController = Pip2Module.providePipUiStateChangeController(pipTransitionState, pipDisplayLayoutState);
        pipUiStateChangeControllerProvidePipUiStateChangeController.getClass();
        return pipUiStateChangeControllerProvidePipUiStateChangeController;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipUiStateChangeController get() {
        return providePipUiStateChangeController((PipTransitionState) this.pipTransitionStateProvider.get(), (PipDisplayLayoutState) this.pipDisplayLayoutStateProvider.get());
    }
}
