package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.ContextInstance;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepMoreTileConfigRepository_Factory implements Factory {
    public Provider bgDispatcherProvider;
    public Provider contextInstanceProvider;
    public Provider staticTileRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SepMoreTileConfigRepository get() {
        return new SepMoreTileConfigRepository((ContextInstance) this.contextInstanceProvider.get(), (SepStaticTileConfigRepository) this.staticTileRepositoryProvider.get(), (CoroutineDispatcher) this.bgDispatcherProvider.get());
    }
}
