package com.oplus.systemui.plugins.qs.addtile;

import com.oplus.systemui.plugins.qs.CellAreaProvider;
import com.oplus.systemui.plugins.qs.ContextInstance;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.customize.viewmodel.StatisticHandler;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AddTileComponent_Factory implements Factory {
    public Provider cellAreaProvider;
    public InstanceFactory contextInstanceProvider;
    public Provider editViewModelProvider;
    public InstanceFactory qsRootViewProvider;
    public DoubleCheck statisticHandlerProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public AddTileComponent get() {
        return new AddTileComponent((OplusQSRootView) this.qsRootViewProvider.get(), (TileEditViewModel) this.editViewModelProvider.get(), (CellAreaProvider) this.cellAreaProvider.get(), (StatisticHandler) this.statisticHandlerProvider.get(), (ContextInstance) this.contextInstanceProvider.get());
    }
}
