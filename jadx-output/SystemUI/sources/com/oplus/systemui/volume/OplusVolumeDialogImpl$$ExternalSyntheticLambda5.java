package com.oplus.systemui.volume;

import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusVolumeDialogImpl$$ExternalSyntheticLambda5 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ OplusVolumeDialogImpl f$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        OplusVolumeDialogImpl oplusVolumeDialogImpl = this.f$0;
        if (DeviceStateController.getInstance().isOpenOrHalfOpen()) {
            return;
        }
        oplusVolumeDialogImpl.dismiss(4);
    }
}
