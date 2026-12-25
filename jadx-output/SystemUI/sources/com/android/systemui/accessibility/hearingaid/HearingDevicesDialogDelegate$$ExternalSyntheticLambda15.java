package com.android.systemui.accessibility.hearingaid;

import com.android.systemui.bluetooth.qsdialog.DeviceItem;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda15 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((DeviceItem) obj).getCachedBluetoothDevice();
    }
}
