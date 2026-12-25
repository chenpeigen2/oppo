package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda2 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ CachedBluetoothDevice$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return ((Integer) obj).intValue() > -1;
            case 1:
                return ((CachedBluetoothDevice) obj).getDevice().isConnected();
            case 2:
                return ((LocalBluetoothProfile) obj) instanceof LeAudioProfile;
            case 3:
                return ((LocalBluetoothProfile) obj) instanceof HidProfile;
            default:
                LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) obj;
                return (localBluetoothProfile instanceof HearingAidProfile) || (localBluetoothProfile instanceof HapClientProfile);
        }
    }
}
