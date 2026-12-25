package com.oplus.systemui.volume.repository;

import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.OplusVolumeControllerEx;
import com.oplus.systemui.volume.OplusVolumeDialogInterface;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusVolumeRepositoryEx {
    void setController(VolumeDialogController volumeDialogController, OplusVolumeControllerEx oplusVolumeControllerEx);

    void setViewImpl(OplusVolumeDialogInterface oplusVolumeDialogInterface);
}
