package com.android.systemui.bluetooth.qsdialog;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.DiffUtil;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BluetoothDetailsContentManager$Adapter$diffUtilCallback$1 extends DiffUtil.ItemCallback {
    public /* synthetic */ BluetoothDetailsContentManager this$0;

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areContentsTheSame(Object obj, Object obj2) {
        DeviceItem deviceItem = (DeviceItem) obj;
        DeviceItem deviceItem2 = (DeviceItem) obj2;
        if (deviceItem.getType() != deviceItem2.getType() || !Intrinsics.areEqual(deviceItem.getCachedBluetoothDevice(), deviceItem2.getCachedBluetoothDevice()) || !Intrinsics.areEqual(deviceItem.getDeviceName(), deviceItem2.getDeviceName()) || !Intrinsics.areEqual(deviceItem.getConnectionSummary(), deviceItem2.getConnectionSummary()) || deviceItem.isActive != deviceItem2.isActive) {
            return false;
        }
        Pair<Drawable, String> iconWithDescription = deviceItem.getIconWithDescription();
        String second = iconWithDescription != null ? iconWithDescription.getSecond() : null;
        Pair<Drawable, String> iconWithDescription2 = deviceItem2.getIconWithDescription();
        if (Intrinsics.areEqual(second, iconWithDescription2 != null ? iconWithDescription2.getSecond() : null)) {
            return (!this.this$0.isInDialog || Intrinsics.areEqual(deviceItem.getBackground(), deviceItem2.getBackground())) && deviceItem.isEnabled == deviceItem2.isEnabled && Intrinsics.areEqual(deviceItem.getActionAccessibilityLabel(), deviceItem2.getActionAccessibilityLabel()) && deviceItem.getActionIconAccessibilityLabelRes() == deviceItem2.getActionIconAccessibilityLabelRes();
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final boolean areItemsTheSame(Object obj, Object obj2) {
        return Intrinsics.areEqual(((DeviceItem) obj).getCachedBluetoothDevice(), ((DeviceItem) obj2).getCachedBluetoothDevice());
    }
}
