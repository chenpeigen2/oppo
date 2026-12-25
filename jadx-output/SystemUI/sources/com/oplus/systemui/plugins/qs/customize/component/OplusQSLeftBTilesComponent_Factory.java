package com.oplus.systemui.plugins.qs.customize.component;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.systemui.plugins.qs.animator.QSPanelAnimatorManager;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewModule_Companion_ProvidersLeftBTilesContainerFactory;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSLeftBTilesComponent_Factory implements Factory {
    public Provider editViewModelProvider;
    public Provider qsPanelAnimatorManagerProvider;
    public SeparateQSViewModule_Companion_ProvidersLeftBTilesContainerFactory recyclerViewProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSLeftBTilesComponent get() {
        return new OplusQSLeftBTilesComponent((COUIRecyclerView) this.recyclerViewProvider.get(), (TileEditViewModel) this.editViewModelProvider.get(), (QSPanelAnimatorManager) this.qsPanelAnimatorManagerProvider.get());
    }
}
