package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDeviceManager$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CachedBluetoothDeviceManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        switch (this.$r8$classId) {
            case 0:
                if (cachedBluetoothDevice.getBondState() == 10) {
                }
                break;
            case 1:
                if (cachedBluetoothDevice.getDevice().getBondState() == 10) {
                }
                break;
            default:
                if (cachedBluetoothDevice.getDevice().getBondState() != 12) {
                }
                break;
        }
        return false;
    }
}
