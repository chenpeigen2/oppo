package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda15 implements BiConsumer {
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ int f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        int i = this.f$1;
        ambientVolumeUiController.mLocalDataManager.updateGroupAmbient((BluetoothDevice) obj2, i);
    }
}
