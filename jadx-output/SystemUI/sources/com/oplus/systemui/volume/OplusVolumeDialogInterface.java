package com.oplus.systemui.volume;

import com.android.systemui.plugins.VolumeDialogController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface OplusVolumeDialogInterface {
    void onAccessibilityModeChanged(Boolean bool);

    void onStateChangedH(VolumeDialogController.State state);

    void onStateChangedH(VolumeDialogController.State state, int i);
}
