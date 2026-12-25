package com.android.systemui.qs.tiles;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda2 implements CachedBluetoothDevice.Callback {
    public /* synthetic */ BluetoothTile f$0;

    @Override // com.android.settingslib.bluetooth.CachedBluetoothDevice.Callback
    public final void onDeviceAttributesChanged() {
        this.f$0.refreshState(null);
    }
}
