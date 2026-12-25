package com.oplus.systemui.volume.subDisplay;

import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusVolumeDialogComponentSubDisplay {
    private final VolumeDialogImplSubDisplay dialog;

    public OplusVolumeDialogComponentSubDisplay(VolumeDialogImplSubDisplay volumeDialogImplSubDisplay) throws Resources.NotFoundException {
        this.dialog = volumeDialogImplSubDisplay;
        if (volumeDialogImplSubDisplay != null) {
            volumeDialogImplSubDisplay.init();
        }
    }

    public final VolumeDialogImplSubDisplay getDialog() {
        return this.dialog;
    }
}
