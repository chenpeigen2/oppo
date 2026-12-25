package com.android.systemui.accessibility.hearingaid;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.bluetooth.qsdialog.DeviceItem;
import com.android.systemui.statusbar.phone.SystemUIDialog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HearingDevicesDialogDelegate f$0;
    public /* synthetic */ DeviceItem f$1;

    public /* synthetic */ HearingDevicesListAdapter$DeviceItemViewHolder$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SystemUIDialog systemUIDialog;
        switch (this.$r8$classId) {
            case 0:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.f$0;
                DeviceItem deviceItem = this.f$1;
                int i = hearingDevicesDialogDelegate.mLaunchSourceId;
                HearingDevicesUiEventLogger hearingDevicesUiEventLogger = hearingDevicesDialogDelegate.mUiEventLogger;
                CachedBluetoothDevice cachedBluetoothDevice = deviceItem.getCachedBluetoothDevice();
                int iOrdinal = deviceItem.getType().ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 3) {
                        hearingDevicesUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_SET_ACTIVE, i);
                        cachedBluetoothDevice.setActive();
                        break;
                    } else if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            hearingDevicesUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_CONNECT, i);
                            cachedBluetoothDevice.connect$1();
                            break;
                        }
                    }
                }
                hearingDevicesUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_DISCONNECT, i);
                cachedBluetoothDevice.disconnect();
                break;
            default:
                HearingDevicesDialogDelegate hearingDevicesDialogDelegate2 = this.f$0;
                DeviceItem deviceItem2 = this.f$1;
                hearingDevicesDialogDelegate2.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_GEAR_CLICK, hearingDevicesDialogDelegate2.mLaunchSourceId);
                Bundle bundle = new Bundle();
                bundle.putString("device_address", deviceItem2.getCachedBluetoothDevice().getAddress());
                Intent intentPutExtra = new Intent("com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS").setPackage(hearingDevicesDialogDelegate2.mQSSettingsPackageRepository.getSettingsPackageName()).putExtra(":settings:show_fragment_args", bundle);
                ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = hearingDevicesDialogDelegate2.mDialogTransitionAnimator.createActivityTransitionController(view);
                if (controllerCreateActivityTransitionController == null && (systemUIDialog = hearingDevicesDialogDelegate2.mDialog) != null) {
                    systemUIDialog.dismiss();
                }
                hearingDevicesDialogDelegate2.mActivityStarter.postStartActivityDismissingKeyguard(intentPutExtra, 0, controllerCreateActivityTransitionController);
                break;
        }
    }
}
