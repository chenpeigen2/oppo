package com.android.wm.shell.dagger;

import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellCoroutinesModule_ProvideBackgroundCoroutineScopeFactory implements Factory {
    private final Provider backgroundDispatcherProvider;
    private final WMShellCoroutinesModule module;

    private WMShellCoroutinesModule_ProvideBackgroundCoroutineScopeFactory(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        this.module = wMShellCoroutinesModule;
        this.backgroundDispatcherProvider = provider;
    }

    public static WMShellCoroutinesModule_ProvideBackgroundCoroutineScopeFactory create(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        return new WMShellCoroutinesModule_ProvideBackgroundCoroutineScopeFactory(wMShellCoroutinesModule, provider);
    }

    public static CoroutineScope provideBackgroundCoroutineScope(WMShellCoroutinesModule wMShellCoroutinesModule, MainCoroutineDispatcher mainCoroutineDispatcher) {
        CoroutineScope coroutineScopeProvideBackgroundCoroutineScope = wMShellCoroutinesModule.provideBackgroundCoroutineScope(mainCoroutineDispatcher);
        coroutineScopeProvideBackgroundCoroutineScope.getClass();
        return coroutineScopeProvideBackgroundCoroutineScope;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CoroutineScope get() {
        return provideBackgroundCoroutineScope(this.module, (MainCoroutineDispatcher) this.backgroundDispatcherProvider.get());
    }
}
