package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class TileRestoreInteractor_Factory implements Factory {
    public Provider bgScopeProvider;
    public Provider contextInstanceProvider;
    public Provider repoSwitcherProvider;
    public Provider staticTileConfigRepositoryProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileRestoreInteractor get() {
        return new TileRestoreInteractor((ContextInstance) this.contextInstanceProvider.get(), (SepStaticTileConfigRepository) this.staticTileConfigRepositoryProvider.get(), (TileConfigRepoSwitcher) this.repoSwitcherProvider.get(), (CoroutineScope) this.bgScopeProvider.get());
    }
}
