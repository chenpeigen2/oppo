package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CachedBluetoothDevice$$ExternalSyntheticLambda7 implements Predicate {
    public /* synthetic */ CachedBluetoothDevice f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        CachedBluetoothDevice cachedBluetoothDevice = this.f$0;
        LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) obj;
        if (localBluetoothProfile instanceof LeAudioProfile) {
            return ((LeAudioProfile) localBluetoothProfile).isEnabled(cachedBluetoothDevice.getDevice());
        }
        return false;
    }
}
