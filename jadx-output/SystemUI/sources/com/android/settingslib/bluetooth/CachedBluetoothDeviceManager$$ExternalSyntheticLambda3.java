package com.android.settingslib.bluetooth;

import android.util.Log;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDeviceManager$$ExternalSyntheticLambda3 implements Predicate {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        boolean zEquals = cachedBluetoothDevice.getDevice().getAddress().equals(this.f$0);
        if (zEquals) {
            Log.d("CachedBluetoothDeviceManager", "Remove instance for identity address " + cachedBluetoothDevice);
        }
        return zEquals;
    }
}
