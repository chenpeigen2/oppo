package com.oplus.systemui.usb;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.heytap.accessory.constant.AFConstants;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class UsbstartReceiver extends BroadcastReceiver {
    public static final int[] SCENE_USB_RELATED;
    public static final ComponentName SERVER_COMPONENT = new ComponentName("com.android.systemui", "com.oplus.systemui.usb.UsbService");

    static {
        SystemProperties.getBoolean("persist.sys.assert.panic", true);
        SCENE_USB_RELATED = new int[]{107, 108, AFConstants.ACTION_DEVICE_RECONNECT, AFConstants.ACTION_DEVICE_INTERNAL_CONNECT, 124, AFConstants.DEVICE_BOND_STATE_NONE, 131};
    }

    public static Context createUserContext(Context context, Intent intent) {
        int intExtra = intent.getIntExtra("currentUser", -1);
        if (intExtra == -1) {
            return context;
        }
        try {
            return context.createPackageContextAsUser(context.getPackageName(), 0, new UserHandle(intExtra));
        } catch (PackageManager.NameNotFoundException e) {
            LogUtil.d(LogUtil.TAG_COMMON, "UsbStartReceiver", "Create package context as user exception : " + e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void handleUsbStateChange(android.content.Context r5, android.content.Intent r6, android.content.Intent r7) {
        /*
            android.content.Context r5 = createUserContext(r5, r6)
            java.lang.String r0 = "UsbStartReceiver"
            java.lang.String r1 = "Common"
            if (r5 != 0) goto L10
            java.lang.String r5 = "handleUsbStateChange userContext is null"
            com.oplusos.systemui.common.util.LogUtil.i(r1, r0, r5)
            return
        L10:
            com.android.systemui.shared.system.ActivityManagerWrapper r2 = com.android.systemui.shared.system.ActivityManagerWrapper.getInstance()
            int r2 = r2.getCurrentUserId()
            int r3 = r5.getUserId()
            if (r3 == r2) goto L35
            java.lang.String r6 = "Don't start the usb service when the user id of the current service is not the current system user id  currentUserId:"
            java.lang.String r7 = "  ,getUserId:"
            java.lang.StringBuilder r6 = androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0.m(r2, r6, r7)
            int r5 = r5.getUserId()
            r6.append(r5)
            java.lang.String r5 = r6.toString()
            com.oplusos.systemui.common.util.LogUtil.i(r1, r0, r5)
            return
        L35:
            r2 = 0
            java.lang.String r3 = "connected"
            boolean r3 = r6.getBooleanExtra(r3, r2)     // Catch: java.lang.Exception -> L43
            java.lang.String r4 = "configured"
            boolean r2 = r6.getBooleanExtra(r4, r2)     // Catch: java.lang.Exception -> L44
            goto L49
        L43:
            r3 = r2
        L44:
            java.lang.String r6 = "handleUsbStateChange Application Security Report"
            com.oplusos.systemui.common.util.LogUtil.d(r1, r0, r6)
        L49:
            java.lang.String r6 = "USB_STATE, connected:"
            java.lang.String r4 = ", configured:"
            java.lang.String r6 = com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m(r6, r4, r3, r2)
            com.oplusos.systemui.common.util.LogUtil.d(r1, r0, r6)
            if (r2 == 0) goto L5b
            int[] r6 = com.oplus.systemui.usb.UsbstartReceiver.SCENE_USB_RELATED
            com.android.systemui.util.JankUtils.gfxSceneEnd(r5, r6)
        L5b:
            com.oplusos.systemui.common.concurrency.OplusUiOffloadThread r6 = com.oplusos.systemui.common.concurrency.OplusUiOffloadThread.getInstance()
            com.oplus.systemui.usb.UsbstartReceiver$$ExternalSyntheticLambda0 r0 = new com.oplus.systemui.usb.UsbstartReceiver$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r2
            r0.f$1 = r5
            r0.f$2 = r7
            r0.f$3 = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            r6.submitOnThreadExecutor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.usb.UsbstartReceiver.handleUsbStateChange(android.content.Context, android.content.Intent, android.content.Intent):void");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Intent intent2 = new Intent();
        intent2.setComponent(SERVER_COMPONENT);
        Log.i("UsbStartReceiver", "receive: " + intent);
        String action = intent.getAction();
        if ("android.hardware.usb.action.USB_STATE".equals(action)) {
            FeatureOption.INSTANCE.getClass();
            if (FeatureOption.isSupportReverseCharging()) {
                Context contextCreateUserContext = createUserContext(context, intent);
                if (contextCreateUserContext == null) {
                    LogUtil.i(LogUtil.TAG_COMMON, "UsbStartReceiver", "USB_STATE userContext is null");
                    return;
                }
                if (OplusUsbBackend.getInstance(contextCreateUserContext).getDataRole() == 1) {
                    LogUtil.d(LogUtil.TAG_COMMON, "UsbStartReceiver", "currentDataRole is host so return");
                    return;
                }
                FlavorOneFeatureOption.INSTANCE.getClass();
                if (FlavorOneFeatureOption.isFlavorOneDevice() && FlavorOneFeatureOption.sIsUsbPortSupport && OplusUsbBackend.getInstance(contextCreateUserContext).getCanChangePowerRole()) {
                    LogUtil.d(LogUtil.TAG_COMMON, "UsbStartReceiver", "UsbPortSupport so return");
                    return;
                } else {
                    intent2.putExtra("canChangePowerRole", OplusUsbBackend.getInstance(context).getCanChangePowerRole() || OplusUsbBackend.getInstance(contextCreateUserContext).getCanChangePowerRole());
                    intent2.putExtra("currentPowerRole", OplusUsbBackend.getInstance(contextCreateUserContext).getPowerRole());
                    intent2.putExtra("currentDataRole", OplusUsbBackend.getInstance(contextCreateUserContext).getDataRole());
                }
            }
            handleUsbStateChange(context, intent, intent2);
            return;
        }
        if (!"android.hardware.usb.action.OPLUS_USB_USER_SWITCH".equals(action)) {
            if ("android.intent.action.ACTION_POWER_DISCONNECTED".equals(action)) {
                context.stopService(intent2);
                SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.oplus.usbselection_shared_prefs", 0).edit();
                editorEdit.putBoolean("hasShow", false);
                editorEdit.apply();
                return;
            }
            return;
        }
        intent2.putExtra("isExchangeUser", true);
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isSupportReverseCharging()) {
            Context contextCreateUserContext2 = createUserContext(context, intent);
            if (contextCreateUserContext2 == null) {
                LogUtil.i(LogUtil.TAG_COMMON, "UsbStartReceiver", "handleUserSwitch userContext is null");
                return;
            }
            int currentUserId = ActivityManagerWrapper.getInstance().getCurrentUserId();
            if (contextCreateUserContext2.getUserId() != currentUserId) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(currentUserId, "handleUserSwitch Don't start the usb service when the user id of the current service is not the current system user id  currentUserId:", "  ,getUserId:");
                sbM.append(contextCreateUserContext2.getUserId());
                LogUtil.i(LogUtil.TAG_COMMON, "UsbStartReceiver", sbM.toString());
                return;
            }
            int dataRole = OplusUsbBackend.getInstance(contextCreateUserContext2).getDataRole();
            boolean z = OplusUsbBackend.getInstance(context).getCanChangePowerRole() || OplusUsbBackend.getInstance(contextCreateUserContext2).getCanChangePowerRole();
            StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m("handleUserSwitch canChangePowerRole:", dataRole, " ,dataRole:", " ,context.getUserId:", z);
            sbM2.append(context.getUserId());
            sbM2.append(" ,userContext.getUserId:");
            sbM2.append(contextCreateUserContext2.getUserId());
            LogUtil.i(LogUtil.TAG_COMMON, "UsbStartReceiver", sbM2.toString());
            intent2.putExtra("canChangePowerRole", z);
            intent2.putExtra("currentPowerRole", OplusUsbBackend.getInstance(contextCreateUserContext2).getPowerRole());
            intent2.putExtra("currentDataRole", dataRole);
            if (dataRole == 1 && z) {
                contextCreateUserContext2.startService(intent2);
                return;
            }
        }
        handleUsbStateChange(context, intent, intent2);
    }
}
