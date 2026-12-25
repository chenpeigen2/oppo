package com.android.systemui.qs.tiles;

import android.content.Intent;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.BluetoothController;
import com.android.systemui.statusbar.policy.BluetoothControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ BluetoothTile f$0;

    @Override // java.lang.Runnable
    public final void run() {
        BluetoothTile bluetoothTile = this.f$0;
        BluetoothController bluetoothController = bluetoothTile.mController;
        if (!((BluetoothControllerImpl) bluetoothController).canConfigBluetooth()) {
            bluetoothTile.mActivityStarter.postStartActivityDismissingKeyguard(new Intent("android.settings.BLUETOOTH_SETTINGS"), 0);
            return;
        }
        boolean z = ((QSTile.BooleanState) bluetoothTile.mState).value;
        bluetoothTile.refreshState(z ? QSTileImpl.ARG_SHOW_TRANSIENT_DISABLING : QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
        bluetoothController.setBluetoothEnabled(!z);
    }
}
