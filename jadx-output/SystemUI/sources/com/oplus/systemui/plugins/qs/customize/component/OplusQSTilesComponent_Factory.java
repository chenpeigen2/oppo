package com.oplus.systemui.plugins.qs.customize.component;

import androidx.recyclerview.widget.COUIRecyclerView;
import com.android.systemui.plugins.qs.OplusSeparateQSPlugin;
import com.oplus.systemui.plugins.qs.OplusQSRootView;
import com.oplus.systemui.plugins.qs.animator.QSPanelAnimatorManager;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.helper.RecyclerViewDragHelper;
import com.oplus.systemui.plugins.qs.customize.viewmodel.TileEditViewModel;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewModule_Companion_ProvidesIndicatorFactory;
import com.oplus.systemui.plugins.qs.dagger.SeparateQSViewModule_Companion_ProvidesOtherTilesContainerFactory;
import com.oplus.systemui.plugins.qs.editmodeswitch.EditModeSwitchAnimationManager;
import com.oplus.systemui.qs.base.widget.OplusQSPageIndicator;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusQSTilesComponent_Factory implements Factory {
    public Provider dragHelperProvider;
    public Provider editModeSwitchAnimationManagerProvider;
    public Provider editViewModelProvider;
    public SeparateQSViewModule_Companion_ProvidesIndicatorFactory indicatorViewProvider;
    public Provider qsPanelAnimatorManagerProvider;
    public InstanceFactory qsRootViewProvider;
    public SeparateQSViewModule_Companion_ProvidesOtherTilesContainerFactory recyclerViewProvider;
    public InstanceFactory stubProvider;

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public OplusQSTilesComponent get() {
        return new OplusQSTilesComponent((COUIRecyclerView) this.recyclerViewProvider.get(), (OplusQSPageIndicator) this.indicatorViewProvider.get(), (TileEditViewModel) this.editViewModelProvider.get(), (OplusQSRootView) this.qsRootViewProvider.get(), (QSPanelAnimatorManager) this.qsPanelAnimatorManagerProvider.get(), (EditModeSwitchAnimationManager) this.editModeSwitchAnimationManagerProvider.get(), (RecyclerViewDragHelper) this.dragHelperProvider.get(), (OplusSeparateQSPlugin.IStub) this.stubProvider.get());
    }
}
