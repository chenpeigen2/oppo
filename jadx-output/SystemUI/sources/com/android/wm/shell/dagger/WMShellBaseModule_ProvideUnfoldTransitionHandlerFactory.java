package com.android.wm.shell.dagger;

import com.android.wm.shell.unfold.ShellUnfoldProgressProvider;
import com.android.wm.shell.unfold.UnfoldTransitionHandler;
import dagger.Lazy;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import java.util.Optional;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellBaseModule_ProvideUnfoldTransitionHandlerFactory implements Factory {
    private final Provider handlerProvider;
    private final Provider progressProvider;

    private WMShellBaseModule_ProvideUnfoldTransitionHandlerFactory(Provider provider, Provider provider2) {
        this.progressProvider = provider;
        this.handlerProvider = provider2;
    }

    public static WMShellBaseModule_ProvideUnfoldTransitionHandlerFactory create(Provider provider, Provider provider2) {
        return new WMShellBaseModule_ProvideUnfoldTransitionHandlerFactory(provider, provider2);
    }

    public static Optional<UnfoldTransitionHandler> provideUnfoldTransitionHandler(Optional<ShellUnfoldProgressProvider> optional, Lazy lazy) {
        Optional<UnfoldTransitionHandler> optionalProvideUnfoldTransitionHandler = WMShellBaseModule.provideUnfoldTransitionHandler(optional, lazy);
        optionalProvideUnfoldTransitionHandler.getClass();
        return optionalProvideUnfoldTransitionHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Optional<UnfoldTransitionHandler> get() {
        return provideUnfoldTransitionHandler((Optional) this.progressProvider.get(), DoubleCheck.lazy(this.handlerProvider));
    }
}
