package com.android.systemui.volume.dialog.utils;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface VolumeTracer {
    void traceVisibilityEnd(VolumeDialogVisibilityModel volumeDialogVisibilityModel);

    void traceVisibilityStart(VolumeDialogVisibilityModel volumeDialogVisibilityModel);
}
