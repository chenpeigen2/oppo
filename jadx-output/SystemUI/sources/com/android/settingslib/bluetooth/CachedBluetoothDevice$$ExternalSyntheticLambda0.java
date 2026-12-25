package com.android.settingslib.bluetooth;

import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda0 implements Function {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        switch (this.$r8$classId) {
            case 0:
                return cachedBluetoothDevice.getDevice();
            default:
                return Integer.valueOf(cachedBluetoothDevice.getBatteryLevel());
        }
    }
}
