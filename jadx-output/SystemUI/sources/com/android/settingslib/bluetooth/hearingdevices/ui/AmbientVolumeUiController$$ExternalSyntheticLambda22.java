package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import com.android.systemui.accessibility.hearingaid.AmbientVolumeLayout;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda22 implements Runnable {
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ BluetoothDevice f$3;

    @Override // java.lang.Runnable
    public final void run() {
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        BluetoothDevice bluetoothDevice = this.f$3;
        AmbientVolumeLayout ambientVolumeLayout = (AmbientVolumeLayout) ambientVolumeUiController.mAmbientLayout;
        ambientVolumeLayout.setSliderMuteState(i, i2);
        if (i2 == 0) {
            ambientVolumeUiController.loadLocalDataToUi(bluetoothDevice);
        }
        if (ambientVolumeLayout.mExpanded) {
            return;
        }
        AmbientVolumeUiController$$ExternalSyntheticLambda24 ambientVolumeUiController$$ExternalSyntheticLambda24 = new AmbientVolumeUiController$$ExternalSyntheticLambda24();
        ambientVolumeUiController$$ExternalSyntheticLambda24.f$0 = ambientVolumeUiController;
        ambientVolumeUiController$$ExternalSyntheticLambda24.f$1 = i2;
        VarHandle.storeStoreFence();
        ambientVolumeUiController.postDelayedOnMainThread(ambientVolumeUiController$$ExternalSyntheticLambda24, 1200L);
    }
}
