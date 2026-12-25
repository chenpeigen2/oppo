package com.oplus.systemui.plugins.qs.customize.viewmodel;

import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileDataViewModelMapper_Factory;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.AllTilesInteractor;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.PanelPluginInteractor;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileConfigRepoSwitcher;
import com.oplus.systemui.plugins.qs.customize.viewmodel.interactor.TileEditInteractor;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class TileEditViewModel_Factory implements Factory {
    public DoubleCheck allTilesInteractorProvider;
    public InstanceFactory contextInstanceProvider;
    public DoubleCheck panelPluginInteractorProvider;
    public DoubleCheck separateQSHostAdapterProvider;
    public DoubleCheck statisticHandlerProvider;
    public DoubleCheck tileConfigRepoSwitcherProvider;
    public DoubleCheck tileEditInteractorProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public TileEditViewModel get() {
        return new TileEditViewModel((PanelPluginInteractor) this.panelPluginInteractorProvider.get(), (TileEditInteractor) this.tileEditInteractorProvider.get(), (SepQSHostAdapter) this.separateQSHostAdapterProvider.get(), (TileDataViewModelMapper) TileDataViewModelMapper_Factory.InstanceHolder.INSTANCE.get(), (AllTilesInteractor) this.allTilesInteractorProvider.get(), (TileConfigRepoSwitcher) this.tileConfigRepoSwitcherProvider.get(), (StatisticHandler) this.statisticHandlerProvider.get(), (ContextInstance) this.contextInstanceProvider.get());
    }
}
