package com.oplus.systemui.usb.utils;

import android.os.customize.OplusCustomizeRestrictionManager;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import com.oplus.systemui.usb.UsbService;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class UsbUtils {
    public static String getCustomUSBPolicy() {
        try {
            return OplusDevicepolicyManager.getInstance().getData("persist.sys.usb_transfer_policy", 1);
        } catch (Exception unused) {
            if (!LogUtil.getNormalDebug()) {
                return null;
            }
            LogUtil.d(LogUtil.TAG_NOTIFICATION, "UsbSelection_Utils", "no class named OplusDevicepolicyManager");
            return null;
        }
    }

    public static boolean isDisableUSBDialog() {
        boolean z = false;
        try {
            z = OplusDevicepolicyManager.getInstance().getBoolean("persist.sys.disable_usb_dialog_and_enable_adb", 1, false);
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "UsbSelection_Utils", "isDisableUSBDialog = " + z);
            }
            return z;
        } catch (Exception unused) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "UsbSelection_Utils", "no class named OplusDevicepolicyManager");
            }
            return z;
        }
    }

    public static boolean isOptionDisabled(UsbService usbService) {
        try {
            String customUSBPolicy = getCustomUSBPolicy();
            if (customUSBPolicy != null && !customUSBPolicy.equals("unlimited")) {
                if (LogUtil.getNormalDebug()) {
                    LogUtil.d(LogUtil.TAG_NOTIFICATION, "UsbSelection_Utils", "disabled because of transfer policy = ".concat(customUSBPolicy));
                }
                return true;
            }
        } catch (Exception unused) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_NOTIFICATION, "UsbSelection_Utils", "no class named OplusDevicepolicyManager");
            }
        }
        OplusCustomizeRestrictionManager oplusCustomizeRestrictionManager = OplusCustomizeRestrictionManager.getInstance(usbService);
        return oplusCustomizeRestrictionManager != null && oplusCustomizeRestrictionManager.isUSBFileTransferDisabled();
    }
}
