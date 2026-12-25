package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepTileConfigRepository_Factory implements Factory {
    public Provider bgDispatcherProvider;
    public Provider dbTileRepositoryProvider;
    public Provider sepUserTileRepositoryProvider;
    public Provider separateQsTileLoggerProvider;
    public Provider superPowerTileConfigRepositoryProvider;
    public DoubleCheck wellBeingTileConfigRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SepTileConfigRepository get() {
        return new SepTileConfigRepository((SepUserTileConfigRepository.Factory) this.sepUserTileRepositoryProvider.get(), (SepSuperPowerTileConfigRepository) this.superPowerTileConfigRepositoryProvider.get(), (SepWellBeingTileConfigRepository) this.wellBeingTileConfigRepositoryProvider.get(), (SepEditDBTileRepository) this.dbTileRepositoryProvider.get(), (CoroutineDispatcher) this.bgDispatcherProvider.get(), (SeparateQsTileListLogBuffer) this.separateQsTileLoggerProvider.get());
    }
}
