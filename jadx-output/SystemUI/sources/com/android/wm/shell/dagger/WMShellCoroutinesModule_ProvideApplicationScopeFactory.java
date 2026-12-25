package com.android.wm.shell.dagger;

import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellCoroutinesModule_ProvideApplicationScopeFactory implements Factory {
    private final Provider applicationDispatcherProvider;
    private final WMShellCoroutinesModule module;

    private WMShellCoroutinesModule_ProvideApplicationScopeFactory(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        this.module = wMShellCoroutinesModule;
        this.applicationDispatcherProvider = provider;
    }

    public static WMShellCoroutinesModule_ProvideApplicationScopeFactory create(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        return new WMShellCoroutinesModule_ProvideApplicationScopeFactory(wMShellCoroutinesModule, provider);
    }

    public static CoroutineScope provideApplicationScope(WMShellCoroutinesModule wMShellCoroutinesModule, MainCoroutineDispatcher mainCoroutineDispatcher) {
        CoroutineScope coroutineScopeProvideApplicationScope = wMShellCoroutinesModule.provideApplicationScope(mainCoroutineDispatcher);
        coroutineScopeProvideApplicationScope.getClass();
        return coroutineScopeProvideApplicationScope;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CoroutineScope get() {
        return provideApplicationScope(this.module, (MainCoroutineDispatcher) this.applicationDispatcherProvider.get());
    }
}
