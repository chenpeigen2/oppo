package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothDevice;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class AmbientVolumeUiController$$ExternalSyntheticLambda2 implements BiConsumer {
    public /* synthetic */ AmbientVolumeUiController f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        AmbientVolumeUiController ambientVolumeUiController = this.f$0;
        boolean z = this.f$1;
        ambientVolumeUiController.mLocalDataManager.updateAmbientControlExpanded((BluetoothDevice) obj2, z);
    }
}
