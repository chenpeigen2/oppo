package com.android.systemui.volume.dialog.shared.model;

import android.content.Context;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class VolumeDialogStreamModelKt {
    public static final String streamLabel(VolumeDialogStreamModel volumeDialogStreamModel, Context context) {
        return volumeDialogStreamModel.getRemoteLabel() != null ? volumeDialogStreamModel.getRemoteLabel() : context.getResources().getString(volumeDialogStreamModel.getName());
    }
}
