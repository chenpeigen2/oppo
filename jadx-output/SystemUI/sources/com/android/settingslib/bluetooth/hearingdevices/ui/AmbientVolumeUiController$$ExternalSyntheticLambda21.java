package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import com.android.settingslib.bluetooth.hearingdevices.AmbientVolumeController$$ExternalSyntheticLambda4;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda21 implements Consumer {
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        int i = this.f$1;
        List ambientControls = ambientVolumeUiController.mVolumeController.getAmbientControls((BluetoothDevice) obj);
        AmbientVolumeController$$ExternalSyntheticLambda4 ambientVolumeController$$ExternalSyntheticLambda4 = new AmbientVolumeController$$ExternalSyntheticLambda4();
        ambientVolumeController$$ExternalSyntheticLambda4.f$0 = i;
        VarHandle.storeStoreFence();
        ambientControls.forEach(ambientVolumeController$$ExternalSyntheticLambda4);
    }
}
