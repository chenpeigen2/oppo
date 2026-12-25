package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogSafetyWarningInteractor {
    private final Flow isShowingSafetyWarning;
    private final VolumeDialogStateInteractor stateInteractor;

    public VolumeDialogSafetyWarningInteractor(VolumeDialogStateInteractor volumeDialogStateInteractor, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor) {
        this.stateInteractor = volumeDialogStateInteractor;
        Flow volumeDialogState = volumeDialogStateInteractor.getVolumeDialogState();
        VolumeDialogSafetyWarningInteractor$special$$inlined$map$1 volumeDialogSafetyWarningInteractor$special$$inlined$map$1 = new VolumeDialogSafetyWarningInteractor$special$$inlined$map$1();
        volumeDialogSafetyWarningInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = volumeDialogState;
        volumeDialogSafetyWarningInteractor$special$$inlined$map$1.$visibilityInteractor$inlined = volumeDialogVisibilityInteractor;
        VarHandle.storeStoreFence();
        this.isShowingSafetyWarning = volumeDialogSafetyWarningInteractor$special$$inlined$map$1;
    }

    public final Flow isShowingSafetyWarning() {
        return this.isShowingSafetyWarning;
    }

    public final void onSafetyWarningDismissed() {
        this.stateInteractor.setSafetyWarning(VolumeDialogSafetyWarningModel.Invisible.INSTANCE);
    }
}
