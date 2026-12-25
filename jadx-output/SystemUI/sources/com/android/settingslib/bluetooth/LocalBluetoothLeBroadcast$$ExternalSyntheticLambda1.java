package com.android.settingslib.bluetooth;

import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class LocalBluetoothLeBroadcast$$ExternalSyntheticLambda1 implements Predicate {
    public /* synthetic */ int f$0;
    public /* synthetic */ CachedBluetoothDevice f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        LocalBluetoothProfile localBluetoothProfile = (LocalBluetoothProfile) obj;
        return localBluetoothProfile.getProfileId() != this.f$0 && localBluetoothProfile.getConnectionStatus(this.f$1.getDevice()) == 2;
    }
}
