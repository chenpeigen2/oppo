package com.oplus.systemui.plugins.qs.customize.viewmodel.interactor;

import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepMoreTileConfigRepository;
import com.oplus.systemui.plugins.qs.customize.data.repo.SepStaticTileConfigRepository;
import com.oplus.systemui.plugins.qs.customize.viewmodel.SepQSHostAdapter;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AllTilesInteractor_Factory implements Factory {
    public Provider bgDispatcherProvider;
    public Provider contextInstanceProvider;
    public Provider mainScopeProvider;
    public DoubleCheck moreTileConfigRepoProvider;
    public Provider panelPluginInteractorProvider;
    public Provider separateQSHostAdapterProvider;
    public Provider separateQsPluginStubProvider;
    public Provider staticTileConfigRepoProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AllTilesInteractor get() {
        return new AllTilesInteractor((ContextInstance) this.contextInstanceProvider.get(), (OplusSeparateQSPlugin.IStub) this.separateQsPluginStubProvider.get(), (PanelPluginInteractor) this.panelPluginInteractorProvider.get(), (SepQSHostAdapter) this.separateQSHostAdapterProvider.get(), (SepMoreTileConfigRepository) this.moreTileConfigRepoProvider.get(), (SepStaticTileConfigRepository) this.staticTileConfigRepoProvider.get(), (CoroutineScope) this.mainScopeProvider.get(), (CoroutineDispatcher) this.bgDispatcherProvider.get());
    }
}
