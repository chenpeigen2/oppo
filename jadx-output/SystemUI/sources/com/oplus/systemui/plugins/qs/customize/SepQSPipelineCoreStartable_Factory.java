package com.oplus.systemui.plugins.qs.customize;

import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepTileConfigRepository;
import com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileBackupInteractor;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileResetInteractor;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileRestoreInteractor;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SepQSPipelineCoreStartable_Factory implements Factory {
    public Provider backupInteractorProvider;
    public Provider bgDispatcherProvider;
    public Provider contextInstanceProvider;
    public Provider mainScopeProvider;
    public Provider resetInteractorProvider;
    public DoubleCheck restoreInteractorProvider;
    public Provider sepQsHostProvider;
    public Provider sepTileRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public SepQSPipelineCoreStartable get() {
        return new SepQSPipelineCoreStartable((ContextInstance) this.contextInstanceProvider.get(), (SepQSHostAdapter) this.sepQsHostProvider.get(), (SepTileConfigRepository) this.sepTileRepositoryProvider.get(), (TileResetInteractor) this.resetInteractorProvider.get(), (TileBackupInteractor) this.backupInteractorProvider.get(), (TileRestoreInteractor) this.restoreInteractorProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (CoroutineDispatcher) this.bgDispatcherProvider.get());
    }
}
