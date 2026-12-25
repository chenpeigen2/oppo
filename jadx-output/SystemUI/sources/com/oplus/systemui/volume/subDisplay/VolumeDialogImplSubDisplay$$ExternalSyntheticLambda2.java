package com.oplus.systemui.volume.subDisplay;

import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class VolumeDialogImplSubDisplay$$ExternalSyntheticLambda2 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ VolumeDialogImplSubDisplay f$0;

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        VolumeDialogImplSubDisplay volumeDialogImplSubDisplay = this.f$0;
        if (DeviceStateController.getInstance().isOpenOrHalfOpen()) {
            volumeDialogImplSubDisplay.mHandler.obtainMessage(2, 4, 0).sendToTarget();
        }
    }
}
