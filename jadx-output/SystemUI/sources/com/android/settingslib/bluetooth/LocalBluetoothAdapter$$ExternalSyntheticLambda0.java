package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.os.UserHandle;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class LocalBluetoothAdapter$$ExternalSyntheticLambda0 implements Function {
    public /* synthetic */ Context f$0;
    public /* synthetic */ UserHandle f$1;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        BluetoothAdapter adapter;
        BluetoothManager bluetoothManager = (BluetoothManager) this.f$0.createContextAsUser(this.f$1, 0).getSystemService(BluetoothManager.class);
        if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null) {
            return null;
        }
        LocalBluetoothAdapter localBluetoothAdapter = new LocalBluetoothAdapter();
        localBluetoothAdapter.mState = Integer.MIN_VALUE;
        localBluetoothAdapter.mAdapter = adapter;
        VarHandle.storeStoreFence();
        return localBluetoothAdapter;
    }
}
