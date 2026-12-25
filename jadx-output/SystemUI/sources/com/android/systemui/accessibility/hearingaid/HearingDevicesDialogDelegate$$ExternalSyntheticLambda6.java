package com.android.systemui.accessibility.hearingaid;

import android.content.Context;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.bluetooth.qsdialog.DeviceItemFactory;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda6 implements Function {
    public /* synthetic */ HearingDevicesDialogDelegate f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
        CachedBluetoothDevice cachedBluetoothDevice = (CachedBluetoothDevice) obj;
        Context context = hearingDevicesDialogDelegate.mDialog.getContext();
        if (cachedBluetoothDevice == null) {
            return null;
        }
        int mode = hearingDevicesDialogDelegate.mAudioManager.getMode();
        boolean z = true;
        if (mode != 1 && mode != 2 && mode != 3) {
            z = false;
        }
        for (DeviceItemFactory deviceItemFactory : hearingDevicesDialogDelegate.mHearingDeviceItemFactoryList) {
            if (deviceItemFactory.isFilterMatched(context, cachedBluetoothDevice, z)) {
                return deviceItemFactory.create(context, cachedBluetoothDevice);
            }
        }
        return null;
    }
}
