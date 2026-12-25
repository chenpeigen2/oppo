package com.android.systemui.accessibility.hearingaid;

import com.android.settingslib.bluetooth.BluetoothUtils;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesChecker$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesChecker f$0;

    public /* synthetic */ HearingDevicesChecker$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        HearingDevicesChecker hearingDevicesChecker = this.f$0;
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        switch (i) {
            case 0:
                if (cachedBluetoothDevice.isHearingDevice() && cachedBluetoothDevice.getBondState() != 10 && !BluetoothUtils.isExclusivelyManagedBluetoothDevice(hearingDevicesChecker.mContext, cachedBluetoothDevice.getDevice())) {
                    break;
                }
                break;
            default:
                if (BluetoothUtils.isActiveMediaDevice(cachedBluetoothDevice) && BluetoothUtils.isAvailableHearingDevice(cachedBluetoothDevice) && !BluetoothUtils.isExclusivelyManagedBluetoothDevice(hearingDevicesChecker.mContext, cachedBluetoothDevice.getDevice())) {
                    break;
                }
                break;
        }
        return true;
    }
}
