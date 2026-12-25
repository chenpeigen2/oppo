package com.android.systemui.volume;

import com.android.systemui.plugins.VolumeDialog;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class VolumeDialogComponent$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ VolumeDialogComponent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        VolumeDialogComponent volumeDialogComponent = this.f$0;
        VolumeDialog volumeDialog = (VolumeDialog) obj;
        VolumeDialog volumeDialog2 = volumeDialogComponent.mDialog;
        if (volumeDialog2 != null) {
            volumeDialog2.destroy();
        }
        volumeDialogComponent.mDialog = volumeDialog;
        volumeDialog.init(2020, volumeDialogComponent.mVolumeDialogCallback);
    }
}
