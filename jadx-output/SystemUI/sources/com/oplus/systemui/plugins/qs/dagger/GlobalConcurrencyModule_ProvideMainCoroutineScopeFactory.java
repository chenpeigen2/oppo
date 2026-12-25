package com.oplus.systemui.plugins.qs.dagger;

import dagger.internal.Factory;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class GlobalConcurrencyModule_ProvideMainCoroutineScopeFactory implements Factory {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class InstanceHolder {
        public static final GlobalConcurrencyModule_ProvideMainCoroutineScopeFactory INSTANCE = new GlobalConcurrencyModule_ProvideMainCoroutineScopeFactory();
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public CoroutineScope get() {
        CoroutineScope coroutineScopeProvideMainCoroutineScope = GlobalConcurrencyModule.INSTANCE.provideMainCoroutineScope();
        coroutineScopeProvideMainCoroutineScope.getClass();
        return coroutineScopeProvideMainCoroutineScope;
    }
}
