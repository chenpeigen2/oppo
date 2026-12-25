package com.android.systemui.volume.dialog.captions.ui.viewmodel;

import com.android.systemui.volume.dialog.captions.domain.VolumeDialogCaptionsButtonInteractor;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogCaptionsButtonViewModel {
    private final VolumeDialogCaptionsButtonInteractor interactor;
    private final StateFlow isEnable;
    private final StateFlow isVisible;

    public VolumeDialogCaptionsButtonViewModel(VolumeDialogCaptionsButtonInteractor volumeDialogCaptionsButtonInteractor) {
        this.interactor = volumeDialogCaptionsButtonInteractor;
        this.isVisible = volumeDialogCaptionsButtonInteractor.isVisible();
        this.isEnable = volumeDialogCaptionsButtonInteractor.isEnabled();
    }

    public final StateFlow isEnable() {
        return this.isEnable;
    }

    public final StateFlow isVisible() {
        return this.isVisible;
    }

    public final void onButtonClicked() {
        this.interactor.onButtonClicked();
    }
}
