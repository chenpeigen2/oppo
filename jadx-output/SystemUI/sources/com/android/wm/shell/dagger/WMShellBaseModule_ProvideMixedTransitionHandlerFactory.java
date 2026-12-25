package com.android.wm.shell.dagger;

import com.android.wm.shell.transition.MixedTransitionHandler;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideMixedTransitionHandlerFactory implements Factory {
    private final Provider mixedTransitionHandlerProvider;

    private WMShellBaseModule_ProvideMixedTransitionHandlerFactory(Provider provider) {
        this.mixedTransitionHandlerProvider = provider;
    }

    public static WMShellBaseModule_ProvideMixedTransitionHandlerFactory create(Provider provider) {
        return new WMShellBaseModule_ProvideMixedTransitionHandlerFactory(provider);
    }

    public static Optional<MixedTransitionHandler> provideMixedTransitionHandler(Optional<MixedTransitionHandler> optional) {
        Optional<MixedTransitionHandler> optionalProvideMixedTransitionHandler = WMShellBaseModule.provideMixedTransitionHandler(optional);
        optionalProvideMixedTransitionHandler.getClass();
        return optionalProvideMixedTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<MixedTransitionHandler> get() {
        return provideMixedTransitionHandler((Optional) this.mixedTransitionHandlerProvider.get());
    }
}
