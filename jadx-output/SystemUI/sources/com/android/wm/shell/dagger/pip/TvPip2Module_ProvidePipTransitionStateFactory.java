package com.android.wm.shell.dagger.pip;

import android.os.Handler;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TvPip2Module_ProvidePipTransitionStateFactory implements Factory {
    private final Provider handlerProvider;

    private TvPip2Module_ProvidePipTransitionStateFactory(Provider provider) {
        this.handlerProvider = provider;
    }

    public static TvPip2Module_ProvidePipTransitionStateFactory create(Provider provider) {
        return new TvPip2Module_ProvidePipTransitionStateFactory(provider);
    }

    public static PipTransitionState providePipTransitionState(Handler handler) {
        PipTransitionState pipTransitionStateProvidePipTransitionState = TvPip2Module.providePipTransitionState(handler);
        pipTransitionStateProvidePipTransitionState.getClass();
        return pipTransitionStateProvidePipTransitionState;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public PipTransitionState get() {
        return providePipTransitionState((Handler) this.handlerProvider.get());
    }
}
