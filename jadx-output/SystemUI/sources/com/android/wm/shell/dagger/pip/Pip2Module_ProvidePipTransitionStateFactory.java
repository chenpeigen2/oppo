package com.android.wm.shell.dagger.pip;

import android.os.Handler;
import com.android.wm.shell.common.pip.PipDesktopState;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class Pip2Module_ProvidePipTransitionStateFactory implements Factory {
    private final Provider handlerProvider;
    private final Provider pipDesktopStateProvider;

    private Pip2Module_ProvidePipTransitionStateFactory(Provider provider, Provider provider2) {
        this.handlerProvider = provider;
        this.pipDesktopStateProvider = provider2;
    }

    public static Pip2Module_ProvidePipTransitionStateFactory create(Provider provider, Provider provider2) {
        return new Pip2Module_ProvidePipTransitionStateFactory(provider, provider2);
    }

    public static PipTransitionState providePipTransitionState(Handler handler, PipDesktopState pipDesktopState) {
        PipTransitionState pipTransitionStateProvidePipTransitionState = Pip2Module.providePipTransitionState(handler, pipDesktopState);
        pipTransitionStateProvidePipTransitionState.getClass();
        return pipTransitionStateProvidePipTransitionState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTransitionState get() {
        return providePipTransitionState((Handler) this.handlerProvider.get(), (PipDesktopState) this.pipDesktopStateProvider.get());
    }
}
