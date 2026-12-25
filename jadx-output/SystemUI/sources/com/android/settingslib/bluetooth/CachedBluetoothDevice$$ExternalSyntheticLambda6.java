package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda6 implements BluetoothAdapter.OnMetadataChangedListener {
    public /* synthetic */ CachedBluetoothDevice f$0;

    public final void onMetadataChanged(BluetoothDevice bluetoothDevice, int i, byte[] bArr) {
        CachedBluetoothDevice cachedBluetoothDevice = this.f$0;
        if (i == 18 || i == 19 || i == 20 || i == 10 || i == 13 || i == 21 || i == 11 || i == 14 || i == 22 || i == 12 || i == 15 || i == 23) {
            Log.d("CachedBluetoothDevice", "Receiving battery metadata change for device " + bluetoothDevice.getAnonymizedAddress());
            cachedBluetoothDevice.dispatchAttributesChanged();
        }
    }
}
