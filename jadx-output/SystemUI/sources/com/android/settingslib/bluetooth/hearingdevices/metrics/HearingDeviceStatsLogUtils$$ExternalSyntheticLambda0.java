package com.android.settingslib.bluetooth.hearingdevices.metrics;

import com.android.settingslib.bluetooth.A2dpProfile;
import com.android.settingslib.bluetooth.HapClientProfile;
import com.android.settingslib.bluetooth.HeadsetProfile;
import com.android.settingslib.bluetooth.HearingAidProfile;
import com.android.settingslib.bluetooth.LeAudioProfile;
import com.android.settingslib.bluetooth.LocalBluetoothProfile;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingDeviceStatsLogUtils$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) obj;
        switch (this.$r8$classId) {
            case 0:
                return (localBluetoothProfile instanceof A2dpProfile) || (localBluetoothProfile instanceof HeadsetProfile);
            case 1:
                return localBluetoothProfile instanceof HearingAidProfile;
            case 2:
                return localBluetoothProfile instanceof HapClientProfile;
            case 3:
                return localBluetoothProfile instanceof LeAudioProfile;
            default:
                return (localBluetoothProfile instanceof HapClientProfile) || (localBluetoothProfile instanceof HearingAidProfile);
        }
    }
}
