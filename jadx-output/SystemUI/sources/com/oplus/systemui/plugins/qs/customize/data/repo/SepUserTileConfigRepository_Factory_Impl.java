package com.oplus.systemui.plugins.qs.customize.data.repo;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.customize.SeparateQsTileListLogBuffer;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepUserTileConfigRepository_Factory_Impl implements SepUserTileConfigRepository.Factory {
    public C2170SepUserTileConfigRepository_Factory delegateFactory;

    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.SepUserTileConfigRepository.Factory
    public final SepUserTileConfigRepository create(int i, MutableSharedFlow mutableSharedFlow) {
        C2170SepUserTileConfigRepository_Factory c2170SepUserTileConfigRepository_Factory = this.delegateFactory;
        return new SepUserTileConfigRepository(i, (SepDefaultGridInfoRepository) c2170SepUserTileConfigRepository_Factory.sepDefaultGridInfoRepositoryProvider.get(), (SepDefaultTileSpecRepository) c2170SepUserTileConfigRepository_Factory.sepDefaultTileSpecRepoProvider.get(), (SepStaticTileConfigRepository) c2170SepUserTileConfigRepository_Factory.staticTileConfigRepoProvider.get(), (SepEditDBTileRepository) c2170SepUserTileConfigRepository_Factory.sepEditDBTileRepositoryProvider.get(), (OplusSeparateQSPlugin.IStub) c2170SepUserTileConfigRepository_Factory.pluginStubProvider.get(), (SepTileMatchedStateSharedPreferenceRepository) c2170SepUserTileConfigRepository_Factory.matchedStateRepositoryProvider.get(), (SepRestoreTileConfig) c2170SepUserTileConfigRepository_Factory.sepRestoreTileConfigProvider.get(), (CoroutineScope) c2170SepUserTileConfigRepository_Factory.mainScopeProvider.get(), (CoroutineDispatcher) c2170SepUserTileConfigRepository_Factory.bgDispatcherProvider.get(), mutableSharedFlow, (SeparateQsTileListLogBuffer) c2170SepUserTileConfigRepository_Factory.separateQsTileLoggerProvider.get());
    }
}
