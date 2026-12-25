package com.android.systemui.bluetooth.qsdialog;

import java.util.Comparator;
import java.util.List;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceItemInteractor$sort$$inlined$thenBy$1 implements Comparator {
    public /* synthetic */ List $mostRecentlyConnectedDevices$inlined;
    public /* synthetic */ DeviceItemInteractor$sort$$inlined$compareBy$1 $this_thenBy;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.$this_thenBy.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        DeviceItem deviceItem = (DeviceItem) obj;
        List list = this.$mostRecentlyConnectedDevices$inlined;
        Integer numValueOf = list != null ? Integer.valueOf(list.indexOf(deviceItem.getCachedBluetoothDevice().getDevice())) : 0;
        DeviceItem deviceItem2 = (DeviceItem) obj2;
        List list2 = this.$mostRecentlyConnectedDevices$inlined;
        return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, list2 != null ? Integer.valueOf(list2.indexOf(deviceItem2.getCachedBluetoothDevice().getDevice())) : 0);
    }
}
