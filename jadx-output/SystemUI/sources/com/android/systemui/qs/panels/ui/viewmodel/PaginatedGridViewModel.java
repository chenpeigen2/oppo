package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import com.android.systemui.inputdevice.domain.interactor.PointerDeviceInteractor;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.EditModeButtonViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PaginatedGridViewModel extends HydratedActivatable implements IconTilesViewModel {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final /* synthetic */ IconTilesViewModel $$delegate_0;
    private final BuildNumberViewModel.Factory buildNumberViewModelFactory;
    private final EditModeButtonViewModel.Factory editModeButtonViewModelFactory;
    private final FalsingInteractor falsingInteractor;
    private final InFirstPageViewModel inFirstPage$receiver;
    private final ReadOnlyProperty showArrowsInPagerDots$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        PaginatedGridViewModel create();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PaginatedGridViewModel.class, "showArrowsInPagerDots", "getShowArrowsInPagerDots()Z", 0);
        Reflection.factory.getClass();
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public PaginatedGridViewModel(IconTilesViewModel iconTilesViewModel, InFirstPageViewModel inFirstPageViewModel, BuildNumberViewModel.Factory factory, EditModeButtonViewModel.Factory factory2, FalsingInteractor falsingInteractor, PointerDeviceInteractor pointerDeviceInteractor) {
        super(3, null, false);
        this.$$delegate_0 = iconTilesViewModel;
        this.buildNumberViewModelFactory = factory;
        this.editModeButtonViewModelFactory = factory2;
        this.falsingInteractor = falsingInteractor;
        this.inFirstPage$receiver = inFirstPageViewModel;
        this.showArrowsInPagerDots$delegate = hydratedStateOf(pointerDeviceInteractor.isAnyPointerDeviceConnected(), (Flow) Boolean.FALSE).provideDelegate(this, $$delegatedProperties[0]);
    }

    public final BuildNumberViewModel.Factory getBuildNumberViewModelFactory() {
        return this.buildNumberViewModelFactory;
    }

    public final EditModeButtonViewModel.Factory getEditModeButtonViewModelFactory() {
        return this.editModeButtonViewModelFactory;
    }

    public final boolean getInFirstPage() {
        return this.inFirstPage$receiver.getInFirstPage();
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public StateFlow getLargeTiles() {
        return this.$$delegate_0.getLargeTiles();
    }

    public final boolean getShowArrowsInPagerDots() {
        return ((Boolean) this.showArrowsInPagerDots$delegate.getValue(this, $$delegatedProperties[0])).booleanValue();
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public boolean isIconTile(TileSpec tileSpec) {
        return this.$$delegate_0.isIconTile(tileSpec);
    }

    public final void registerSideSwipeGesture() {
        this.falsingInteractor.isFalseTouch(15);
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public void resize(TileSpec tileSpec, boolean z) {
        this.$$delegate_0.resize(tileSpec, z);
    }

    public final void setInFirstPage(boolean z) {
        this.inFirstPage$receiver.setInFirstPage(z);
    }
}
