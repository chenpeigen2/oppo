package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.ContextInstance;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepStaticTileConfigRepository_Factory implements Factory {
    public DoubleCheck bgDispatcherProvider;
    public Provider contextInstanceProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SepStaticTileConfigRepository get() {
        return new SepStaticTileConfigRepository((ContextInstance) this.contextInstanceProvider.get(), (CoroutineDispatcher) this.bgDispatcherProvider.get());
    }
}
