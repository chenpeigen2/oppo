package com.android.systemui.qs.tiles;

import android.content.Intent;
import com.android.systemui.animation.Expandable;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel;
import com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsViewModel;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothTile$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothTile f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BluetoothTile$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                BluetoothTile bluetoothTile = this.f$0;
                Expandable expandable = (Expandable) this.f$1;
                if (!bluetoothTile.mFeatureFlags.isEnabled(Flags.BLUETOOTH_QS_TILE_DIALOG)) {
                    boolean z = ((QSTile.BooleanState) bluetoothTile.mState).value;
                    bluetoothTile.refreshState(z ? QSTileImpl.ARG_SHOW_TRANSIENT_DISABLING : QSTileImpl.ARG_SHOW_TRANSIENT_ENABLING);
                    bluetoothTile.mController.setBluetoothEnabled(!z);
                    break;
                } else {
                    ((BluetoothDetailsContentViewModel) bluetoothTile.mDetailsContentViewModel.get()).showDialog(expandable);
                    break;
                }
            default:
                BluetoothTile bluetoothTile2 = this.f$0;
                Consumer consumer = (Consumer) this.f$1;
                Intent intent = BluetoothTile.BLUETOOTH_SETTINGS;
                BluetoothTile$$ExternalSyntheticLambda4 bluetoothTile$$ExternalSyntheticLambda4 = new BluetoothTile$$ExternalSyntheticLambda4();
                bluetoothTile$$ExternalSyntheticLambda4.f$0 = bluetoothTile2;
                VarHandle.storeStoreFence();
                consumer.accept(new BluetoothDetailsViewModel(bluetoothTile$$ExternalSyntheticLambda4, (BluetoothDetailsContentViewModel) bluetoothTile2.mDetailsContentViewModel.get()));
                break;
        }
    }
}
