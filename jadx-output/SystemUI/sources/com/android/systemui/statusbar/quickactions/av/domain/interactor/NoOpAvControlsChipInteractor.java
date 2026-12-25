package com.android.systemui.statusbar.quickactions.av.domain.interactor;

import com.android.systemui.statusbar.quickactions.av.shared.model.AvControlsChipModel;
import com.android.systemui.statusbar.quickactions.av.shared.model.SensorActivityModel;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NoOpAvControlsChipInteractor implements AvControlsChipInteractor {
    private final StateFlow cameraBlocked;
    private final MutableStateFlow isShowingAvChip;
    private final StateFlow microphoneBlocked;
    private final MutableStateFlow model = StateFlowKt.MutableStateFlow(new AvControlsChipModel((SensorActivityModel.Inactive) null, 3));

    public NoOpAvControlsChipInteractor() {
        Boolean bool = Boolean.FALSE;
        this.isShowingAvChip = StateFlowKt.MutableStateFlow(bool);
        this.cameraBlocked = StateFlowKt.MutableStateFlow(bool);
        this.microphoneBlocked = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void closeApp(String str) {
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public StateFlow getCameraBlocked() {
        return this.cameraBlocked;
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public StateFlow getMicrophoneBlocked() {
        return this.microphoneBlocked;
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void manageApp(String str) {
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public final void openPrivacyDashboard() {
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void setCameraBlocked(boolean z) {
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public void setMicrophoneBlocked(boolean z) {
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public MutableStateFlow getModel() {
        return this.model;
    }

    @Override // com.android.systemui.statusbar.quickactions.av.domain.interactor.AvControlsChipInteractor
    public MutableStateFlow isShowingAvChip() {
        return this.isShowingAvChip;
    }
}
