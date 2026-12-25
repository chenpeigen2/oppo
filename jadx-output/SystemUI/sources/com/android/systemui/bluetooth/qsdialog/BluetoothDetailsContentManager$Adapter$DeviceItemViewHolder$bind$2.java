package com.android.systemui.bluetooth.qsdialog;

import android.view.View;
import com.android.systemui.bluetooth.qsdialog.DeviceItemClick;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2 implements View.OnClickListener {
    public /* synthetic */ DeviceItem $item;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BluetoothDetailsContentManager this$0;

    public /* synthetic */ BluetoothDetailsContentManager$Adapter$DeviceItemViewHolder$bind$2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                MutableStateFlow mutableStateFlow = this.this$0.mutableDeviceItemClick;
                DeviceItem deviceItem = this.$item;
                view.getClass();
                mutableStateFlow.setValue(new DeviceItemClick(deviceItem, view, DeviceItemClick.Target.ACTION_ICON));
                break;
            default:
                MutableStateFlow mutableStateFlow2 = this.this$0.mutableDeviceItemClick;
                DeviceItem deviceItem2 = this.$item;
                view.getClass();
                mutableStateFlow2.setValue(new DeviceItemClick(deviceItem2, view, DeviceItemClick.Target.ENTIRE_ROW));
                this.this$0.uiEventLogger.log(BluetoothTileDialogUiEvent.DEVICE_CLICKED);
                break;
        }
    }
}
