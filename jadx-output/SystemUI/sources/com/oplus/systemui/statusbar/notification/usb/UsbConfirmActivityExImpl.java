package com.oplus.systemui.statusbar.notification.usb;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.hardware.usb.UsbAccessory;
import android.hardware.usb.UsbDevice;
import android.os.UserHandle;
import android.util.Log;
import com.android.settingslib.oplus.IntentUtils;
import com.android.systemui.statusbar.notification.usb.UsbConfirmActivityEx;
import com.android.systemui.usb.UsbDialogHelper;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.systemui.usb.OplusUsbAOASkipPackages;
import com.oplus.systemui.usb.OplusUsbBackend;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UsbConfirmActivityExImpl extends UsbConfirmActivityEx {
    public static final Companion Companion = new Companion();
    private static final String FROM_SYSTEM_UI_KEY = "fromSystemUi";
    private static final String TAG = "UsbConfirmActivityExImpl";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.statusbar.notification.usb.UsbConfirmActivityEx
    public boolean shouldBlockDialog(Context context) {
        return OplusUsbBackend.getInstance(context).shouldBlockService();
    }

    @Override // com.android.systemui.statusbar.notification.usb.UsbConfirmActivityEx
    public boolean shouldSkipAOADialog(String str) {
        return OplusUsbAOASkipPackages.INSTANCE.shouldSkipAOADialog(str);
    }

    @Override // com.android.systemui.statusbar.notification.usb.UsbConfirmActivityEx
    public void startActivity(Context context, Intent intent, ResolveInfo resolveInfo, UsbDialogHelper usbDialogHelper) {
        String str = resolveInfo.getComponentInfo().packageName;
        usbDialogHelper.grantUidAccessPermission();
        usbDialogHelper.clearDefaultPackage();
        Intent intent2 = new Intent();
        UsbDevice usbDevice = (UsbDevice) IntentUtils.getParcelableExtra(intent, "device");
        UsbAccessory usbAccessory = (UsbAccessory) IntentUtils.getParcelableExtra(intent, AFConstants.EXTRA_ACCESSORY);
        if (usbDevice != null) {
            intent2.setAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
            intent2.putExtra("device", usbDevice);
        } else if (usbAccessory != null) {
            intent2.setAction("android.hardware.usb.action.USB_ACCESSORY_ATTACHED");
            intent2.putExtra(AFConstants.EXTRA_ACCESSORY, usbAccessory);
        }
        intent2.putExtra(FROM_SYSTEM_UI_KEY, true);
        intent2.addFlags(50331648);
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        if (activityInfo == null || activityInfo.applicationInfo == null) {
            Log.e(TAG, "resolveInfo.activityInfo or resolveInfo.activityInfo.applicationInfo is null");
        } else {
            ActivityInfo activityInfo2 = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo2.applicationInfo.packageName, activityInfo2.name)).getClass();
        }
        int iMyUserId = UserHandle.myUserId();
        try {
            Log.d(TAG, "startActivity for packageName:" + str);
            context.startActivityAsUser(intent2, null, UserHandle.of(iMyUserId));
        } catch (ActivityNotFoundException e) {
            Log.e(TAG, "startActivity failed for ocar", e);
        }
    }
}
