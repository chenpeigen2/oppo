package com.android.systemui.accessibility.hearingaid;

import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUiController;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesDialogDelegate$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ HearingDevicesDialogDelegate$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
                CachedBluetoothDevice activeHearingDevice = HearingDevicesDialogDelegate.getActiveHearingDevice((List) this.f$1);
                HearingDevicesInputRoutingController hearingDevicesInputRoutingController = hearingDevicesDialogDelegate.mInputRoutingController;
                if (hearingDevicesInputRoutingController != null) {
                    hearingDevicesInputRoutingController.setDevice(activeHearingDevice);
                    HearingDevicesInputRoutingController hearingDevicesInputRoutingController2 = hearingDevicesDialogDelegate.mInputRoutingController;
                    HearingDevicesDialogDelegate$$ExternalSyntheticLambda11 hearingDevicesDialogDelegate$$ExternalSyntheticLambda11 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda11(0);
                    hearingDevicesDialogDelegate$$ExternalSyntheticLambda11.f$0 = hearingDevicesDialogDelegate;
                    VarHandle.storeStoreFence();
                    hearingDevicesInputRoutingController2.isInputRoutingControlAvailable(hearingDevicesDialogDelegate$$ExternalSyntheticLambda11);
                }
                PresetUiController presetUiController = hearingDevicesDialogDelegate.mPresetUiController;
                if (presetUiController != null) {
                    presetUiController.loadDevice(activeHearingDevice);
                }
                AmbientVolumeUiController ambientVolumeUiController = hearingDevicesDialogDelegate.mAmbientUiController;
                if (ambientVolumeUiController != null) {
                    ambientVolumeUiController.loadDevice(activeHearingDevice);
                    break;
                }
                break;
            case 1:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate2 = this.f$0;
                List list = (List) this.f$1;
                HearingDevicesListAdapter hearingDevicesListAdapter = hearingDevicesDialogDelegate2.mDeviceListAdapter;
                if (hearingDevicesListAdapter != null) {
                    hearingDevicesListAdapter.mItemList.clear();
                    hearingDevicesListAdapter.mItemList.addAll(list);
                    hearingDevicesListAdapter.notifyDataSetChanged();
                    break;
                }
                break;
            default:
                HearingDevicesDialogDelegate.m5443$r8$lambda$ESeXBO2Lv2399_HTX4CodKtqIk(this.f$0, (SystemUIDialog) this.f$1);
                break;
        }
    }
}
