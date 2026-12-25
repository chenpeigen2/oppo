package com.oplus.systemui.plugins.qs.customize.component;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.oplus.systemui.plugins.qs.CellAreaProvider;
import com.oplus.systemui.plugins.qs.animator.QSPanelAnimatorManager;
import com.oplus.systemui.plugins.qs.customize.component.proxy.TileOperationHintAction;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper.RecyclerViewDragHelper;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.plugins.qs.editmodeswitch.EditModeSwitchAnimationManager;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSPersonalComponent_Factory implements Factory {
    public DoubleCheck cellAreaProvider;
    public Provider dragHelperProvider;
    public Provider editModeSwitchAnimationManagerProvider;
    public Provider editViewModelProvider;
    public Provider qsPanelAnimatorManagerProvider;
    public Provider recyclerViewProvider;
    public Provider tileOperationHintActionProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSPersonalComponent get() {
        return new OplusQSPersonalComponent((COUIRecyclerView) this.recyclerViewProvider.get(), (TileEditViewModel) this.editViewModelProvider.get(), (TileOperationHintAction) this.tileOperationHintActionProvider.get(), (EditModeSwitchAnimationManager) this.editModeSwitchAnimationManagerProvider.get(), (QSPanelAnimatorManager) this.qsPanelAnimatorManagerProvider.get(), (RecyclerViewDragHelper) this.dragHelperProvider.get(), (CellAreaProvider) this.cellAreaProvider.get());
    }
}
