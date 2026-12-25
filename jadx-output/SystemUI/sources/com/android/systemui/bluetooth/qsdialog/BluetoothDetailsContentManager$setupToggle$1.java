package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import android.widget.CompoundButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDetailsContentManager$setupToggle$1 implements CompoundButton.OnCheckedChangeListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothDetailsContentManager this$0;

    public /* synthetic */ BluetoothDetailsContentManager$setupToggle$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mutableBluetoothStateToggle.setValue(Boolean.valueOf(z));
                compoundButton.setEnabled(false);
                View view = this.this$0.bluetoothToggleLayout;
                if (view != null) {
                    view.setEnabled(false);
                }
                this.this$0.logger.logBluetoothState(BluetoothStateStage.USER_TOGGLED, String.valueOf(z));
                this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_TOGGLE_CLICKED);
                break;
            default:
                this.this$0.mutableBluetoothAutoOnToggle.setValue(Boolean.valueOf(z));
                this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.BLUETOOTH_AUTO_ON_TOGGLE_CLICKED);
                break;
        }
    }
}
