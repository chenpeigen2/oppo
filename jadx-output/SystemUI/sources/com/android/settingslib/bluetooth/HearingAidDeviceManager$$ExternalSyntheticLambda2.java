package com.android.settingslib.bluetooth;

import androidx.collection.ArraySet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class HearingAidDeviceManager$$ExternalSyntheticLambda2 implements Function {
    public /* synthetic */ HearingAidDeviceManager f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        Map map = HearingAidDeviceManager.mConnectionStatusListeners;
        ArraySet arraySet = new ArraySet(0);
        arraySet.add(cachedBluetoothDevice);
        Set<CachedBluetoothDevice> memberDevice = cachedBluetoothDevice.getMemberDevice();
        if (memberDevice.isEmpty()) {
            CachedBluetoothDevice subDevice = cachedBluetoothDevice.getSubDevice();
            if (subDevice != null) {
                arraySet.add(subDevice);
            }
        } else {
            arraySet.addAll(memberDevice);
        }
        return arraySet.stream();
    }
}
