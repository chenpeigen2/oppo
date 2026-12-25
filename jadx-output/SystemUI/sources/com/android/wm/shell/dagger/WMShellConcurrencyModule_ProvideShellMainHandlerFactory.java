package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellConcurrencyModule_ProvideShellMainHandlerFactory implements Factory {
    private final Provider contextProvider;
    private final Provider mainThreadProvider;
    private final Provider sysuiMainHandlerProvider;

    private WMShellConcurrencyModule_ProvideShellMainHandlerFactory(Provider provider, Provider provider2, Provider provider3) {
        this.contextProvider = provider;
        this.mainThreadProvider = provider2;
        this.sysuiMainHandlerProvider = provider3;
    }

    public static WMShellConcurrencyModule_ProvideShellMainHandlerFactory create(Provider provider, Provider provider2, Provider provider3) {
        return new WMShellConcurrencyModule_ProvideShellMainHandlerFactory(provider, provider2, provider3);
    }

    public static Handler provideShellMainHandler(Context context, HandlerThread handlerThread, Handler handler) {
        Handler handlerProvideShellMainHandler = WMShellConcurrencyModule.provideShellMainHandler(context, handlerThread, handler);
        handlerProvideShellMainHandler.getClass();
        return handlerProvideShellMainHandler;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public Handler get() {
        return provideShellMainHandler((Context) this.contextProvider.get(), (HandlerThread) this.mainThreadProvider.get(), (Handler) this.sysuiMainHandlerProvider.get());
    }
}
