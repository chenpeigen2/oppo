package com.android.wm.shell.dagger;

import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WMShellCoroutinesModule_ProvideMainImmediateScopeFactory implements Factory {
    private final Provider mainDispatcherProvider;
    private final WMShellCoroutinesModule module;

    private WMShellCoroutinesModule_ProvideMainImmediateScopeFactory(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        this.module = wMShellCoroutinesModule;
        this.mainDispatcherProvider = provider;
    }

    public static WMShellCoroutinesModule_ProvideMainImmediateScopeFactory create(WMShellCoroutinesModule wMShellCoroutinesModule, Provider provider) {
        return new WMShellCoroutinesModule_ProvideMainImmediateScopeFactory(wMShellCoroutinesModule, provider);
    }

    public static CoroutineScope provideMainImmediateScope(WMShellCoroutinesModule wMShellCoroutinesModule, MainCoroutineDispatcher mainCoroutineDispatcher) {
        CoroutineScope coroutineScopeProvideMainImmediateScope = wMShellCoroutinesModule.provideMainImmediateScope(mainCoroutineDispatcher);
        coroutineScopeProvideMainImmediateScope.getClass();
        return coroutineScopeProvideMainImmediateScope;
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CoroutineScope get() {
        return provideMainImmediateScope(this.module, (MainCoroutineDispatcher) this.mainDispatcherProvider.get());
    }
}
