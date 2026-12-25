package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeBroadcastReceiveState;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BluetoothUtils$$ExternalSyntheticLambda8 implements Predicate {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        BluetoothLeBroadcastReceiveState bluetoothLeBroadcastReceiveState = (BluetoothLeBroadcastReceiveState) obj;
        return bluetoothLeBroadcastReceiveState != null && bluetoothLeBroadcastReceiveState.getBroadcastId() == this.f$0;
    }
}
