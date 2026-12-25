package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogCsdWarningInteractor {
    private final Flow csdWarning;
    private final VolumeDialogStateInteractor stateInteractor;

    public VolumeDialogCsdWarningInteractor(VolumeDialogStateInteractor volumeDialogStateInteractor) {
        this.stateInteractor = volumeDialogStateInteractor;
        Flow volumeDialogState = volumeDialogStateInteractor.getVolumeDialogState();
        VolumeDialogCsdWarningInteractor$special$$inlined$map$1 volumeDialogCsdWarningInteractor$special$$inlined$map$1 = new VolumeDialogCsdWarningInteractor$special$$inlined$map$1();
        volumeDialogCsdWarningInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = volumeDialogState;
        VarHandle.storeStoreFence();
        this.csdWarning = FlowKt.transformLatest(volumeDialogCsdWarningInteractor$special$$inlined$map$1, new VolumeDialogCsdWarningInteractor$special$$inlined$flatMapLatest$1(3, null));
    }

    public final Flow getCsdWarning() {
        return this.csdWarning;
    }

    public final void onCsdWarningDismissed() {
        this.stateInteractor.setCsdWarning(VolumeDialogCsdWarningModel.Invisible.INSTANCE);
    }
}
