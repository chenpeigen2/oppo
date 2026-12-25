package com.oplus.systemui.plugins.qs.dagger;

import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalConcurrencyModule_ProvideBgCoroutineScopeFactory implements Factory {
    public Provider bgDispatcherProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CoroutineScope get() {
        CoroutineScope coroutineScopeProvideBgCoroutineScope = GlobalConcurrencyModule.INSTANCE.provideBgCoroutineScope((CoroutineDispatcher) this.bgDispatcherProvider.get());
        coroutineScopeProvideBgCoroutineScope.getClass();
        return coroutineScopeProvideBgCoroutineScope;
    }
}
