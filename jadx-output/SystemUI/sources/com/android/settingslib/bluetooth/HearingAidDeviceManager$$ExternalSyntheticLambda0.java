package com.android.settingslib.bluetooth;

import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ HearingAidDeviceManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Map map = HearingAidDeviceManager.mConnectionStatusListeners;
                return ((LocalBluetoothProfile) obj) instanceof HapClientProfile;
            case 1:
                CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
                Map map2 = HearingAidDeviceManager.mConnectionStatusListeners;
                return cachedBluetoothDevice.getBondState() == 12 && cachedBluetoothDevice.isHearingDevice();
            case 2:
                Map map3 = HearingAidDeviceManager.mConnectionStatusListeners;
                return ((LocalBluetoothProfile) obj) instanceof CsipSetCoordinatorProfile;
            case 3:
                Map map4 = HearingAidDeviceManager.mConnectionStatusListeners;
                return ((LocalBluetoothProfile) obj) instanceof CsipSetCoordinatorProfile;
            case 4:
                CachedBluetoothDevice cachedBluetoothDevice2 = (CachedBluetoothDevice) obj;
                Map map5 = HearingAidDeviceManager.mConnectionStatusListeners;
                return !cachedBluetoothDevice2.isConnected() && cachedBluetoothDevice2.getBondState() == 12;
            default:
                return ((CachedBluetoothDevice) obj).isConnected();
        }
    }
}
