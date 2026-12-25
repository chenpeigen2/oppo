package com.oplus.systemui.volume;

import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplusos.systemui.common.feature.VolumeFeatureOption;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusVolumeDialogImpl$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ OplusVolumeDialogImpl f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.f$0;
        if (!this.f$1) {
            VolumeFeatureOption.INSTANCE.getClass();
            if (VolumeFeatureOption.isOplusSuperVolume()) {
                OplusVolumeRow activeRow = oplusVolumeDialogImpl.getActiveRow();
                oplusVolumeDialogImpl.mSuperVolumeRepository.showSuperVolume(activeRow.isSuperVolume, activeRow);
            }
        }
        oplusVolumeDialogImpl.mOplusVolumeDialogView.tryFlushPendingSideStructuralUpdate();
    }
}
