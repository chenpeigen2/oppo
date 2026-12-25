package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothDevice;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CsipDeviceManager$$ExternalSyntheticLambda3 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CsipDeviceManager f$0;

    public /* synthetic */ CsipDeviceManager$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return CsipDeviceManager.isDeviceConnected((CachedBluetoothDevice) obj);
            default:
                return !BluetoothUtils.hasConnectedBroadcastSourceForBtDevice((BluetoothDevice) obj, this.f$0.mBtManager);
        }
    }
}
