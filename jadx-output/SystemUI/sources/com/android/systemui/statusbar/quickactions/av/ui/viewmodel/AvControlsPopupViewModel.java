package com.android.systemui.statusbar.quickactions.av.ui.viewmodel;

import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.AvControlsPanelContentViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.BlurDrillInViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.SensorActivityViewModel;
import com.android.systemui.statusbar.quickactions.av.ui.viewmodel.StudioLookDrillInViewModel;
import com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AvControlsPopupViewModel implements StatusBarPopupViewModel {
    private final AvControlsPanelContentViewModel.Factory avControlsPanelContentViewModelFactory;
    private final BlurDrillInViewModel.Factory blurDrillInViewModelFactory;
    private final SensorActivityViewModel.Factory sensorActivityViewModelFactory;
    private final StudioLookDrillInViewModel.Factory studioLookDrillInViewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory extends StatusBarPopupViewModel.Factory.AvControls {
        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.AvControls, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        AvControlsPopupViewModel create();

        @Override // com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory.AvControls, com.android.systemui.statusbar.quickactions.popups.ui.viewmodel.StatusBarPopupViewModel.Factory
        /* synthetic */ StatusBarPopupViewModel create();
    }

    public AvControlsPopupViewModel(AvControlsPanelContentViewModel.Factory factory, SensorActivityViewModel.Factory factory2, BlurDrillInViewModel.Factory factory3, StudioLookDrillInViewModel.Factory factory4) {
        this.avControlsPanelContentViewModelFactory = factory;
        this.sensorActivityViewModelFactory = factory2;
        this.blurDrillInViewModelFactory = factory3;
        this.studioLookDrillInViewModelFactory = factory4;
    }

    public final AvControlsPanelContentViewModel.Factory getAvControlsPanelContentViewModelFactory() {
        return this.avControlsPanelContentViewModelFactory;
    }

    public final BlurDrillInViewModel.Factory getBlurDrillInViewModelFactory() {
        return this.blurDrillInViewModelFactory;
    }

    public final SensorActivityViewModel.Factory getSensorActivityViewModelFactory() {
        return this.sensorActivityViewModelFactory;
    }

    public final StudioLookDrillInViewModel.Factory getStudioLookDrillInViewModelFactory() {
        return this.studioLookDrillInViewModelFactory;
    }
}
