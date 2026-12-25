package com.android.wm.shell.dagger;

import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WMShellCoroutinesModule_ProvideBackgroundCoroutineContextFactory implements Factory {
    private final Provider backgroundDispatcherProvider;
    private final WMShellCoroutinesModule module;

    private WMShellCoroutinesModule_ProvideBackgroundCoroutineContextFactory(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        this.module = wMShellCoroutinesModule;
        this.backgroundDispatcherProvider = provider;
    }

    public static WMShellCoroutinesModule_ProvideBackgroundCoroutineContextFactory create(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        return new WMShellCoroutinesModule_ProvideBackgroundCoroutineContextFactory(wMShellCoroutinesModule, provider);
    }

    public static CoroutineContext provideBackgroundCoroutineContext(WMShellCoroutinesModule wMShellCoroutinesModule, MainCoroutineDispatcher mainCoroutineDispatcher) {
        CoroutineContext coroutineContextProvideBackgroundCoroutineContext = wMShellCoroutinesModule.provideBackgroundCoroutineContext(mainCoroutineDispatcher);
        coroutineContextProvideBackgroundCoroutineContext.getClass();
        return coroutineContextProvideBackgroundCoroutineContext;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CoroutineContext get() {
        return provideBackgroundCoroutineContext(this.module, (MainCoroutineDispatcher) this.backgroundDispatcherProvider.get());
    }
}
