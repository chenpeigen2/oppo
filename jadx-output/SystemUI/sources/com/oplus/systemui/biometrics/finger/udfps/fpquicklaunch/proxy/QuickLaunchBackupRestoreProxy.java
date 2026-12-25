package com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.proxy;

import android.content.Context;
import android.util.ArraySet;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting;
import com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class QuickLaunchBackupRestoreProxy extends AbsBackupRestoreProxy {
    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public ArraySet<String> loadKeys(Context context) {
        ArraySet<String> arraySet = new ArraySet<>();
        arraySet.add("fingerprint_quick_launch_switch");
        for (int i = 0; i < 5; i++) {
            arraySet.add("fingerprint_quick_launch_item_position_key_" + i);
        }
        arraySet.add("fingerprint_quick_launch_is_first_enter");
        return arraySet;
    }

    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    public HashMap<String, String> onBackup(Context context) {
        HashMap<String, String> map = new HashMap<>();
        FpQLMoldelWriter fpQLMoldelWriter = new FpQLMoldelWriter(context);
        for (int i = 0; i < 5; i++) {
            String itemJsonString = fpQLMoldelWriter.getItemJsonString(i);
            if (LogUtil.getNormalDebug()) {
                FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onBackup,itemJsonString:", itemJsonString, LogUtil.TAG, getTAG());
            }
            if (itemJsonString == null) {
                itemJsonString = "";
            }
            map.put("fingerprint_quick_launch_item_position_key_" + i, itemJsonString);
        }
        String strValueOf = String.valueOf(FpQLSetting.getInstance(context).mIsFpQuickLaunchEnable);
        boolean zIsFirstEnter = fpQLMoldelWriter.isFirstEnter();
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG, getTAG(), KeyguardLogger$$ExternalSyntheticOutline0.m("onBackup,isFpQuickLaunchEnable:", strValueOf, ",isFirstEnter:", zIsFirstEnter));
        }
        map.put("fingerprint_quick_launch_switch", strValueOf);
        map.put("fingerprint_quick_launch_is_first_enter", String.valueOf(zIsFirstEnter));
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0062  */
    @Override // com.oplus.systemui.common.backuprestore.proxy.AbsBackupRestoreProxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onRestore(android.content.Context r9, java.util.HashMap<java.lang.String, java.lang.String> r10) {
        /*
            r8 = this;
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter r0 = new com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.FpQLMoldelWriter
            r0.<init>(r9)
            r1 = 0
            r2 = r1
        L7:
            r3 = 5
            java.lang.String r4 = "SystemUi--"
            if (r2 >= r3) goto L6d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "fingerprint_quick_launch_item_position_key_"
            r3.<init>(r5)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r8.getSafeStringValue(r10, r3)
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L2e
            java.lang.String r5 = r8.getTAG()
            java.lang.String r6 = "onRestore,itemJsonString:"
            com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m(r6, r3, r4, r5)
        L2e:
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r3 = r0.itemJsonToItem(r2, r3)
            if (r3 != 0) goto L35
            goto L62
        L35:
            int r4 = r3.getViewType()
            if (r4 != 0) goto L3c
            goto L67
        L3c:
            java.lang.String r4 = r3.getPackageName()
            com.oplus.multiapp.OplusMultiAppManager r5 = com.oplus.multiapp.OplusMultiAppManager.getInstance()
            int r6 = r3.getUserId()
            boolean r5 = r5.isMultiAppUserId(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 != 0) goto L67
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper$Companion r6 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper.Companion
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.FpQLHelper r6 = r6.getInstance(r9)
            int r7 = r3.getUserId()
            boolean r4 = r6.isAppUnavailable(r4, r5, r7)
            if (r4 == 0) goto L67
        L62:
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo r3 = new com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.model.ItemInfo
            r3.<init>(r1, r2)
        L67:
            r0.addOrUpdateItemToProvider(r3, r2)
            int r2 = r2 + 1
            goto L7
        L6d:
            java.lang.String r1 = "fingerprint_quick_launch_switch"
            boolean r1 = r8.getSafeBooleanValue(r10, r1)
            java.lang.String r2 = "fingerprint_quick_launch_is_first_enter"
            boolean r10 = r8.getSafeBooleanValue(r10, r2)
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L8f
            java.lang.String r8 = r8.getTAG()
            java.lang.String r2 = "onRestore,isFpQuickLaunchEnable:"
            java.lang.String r3 = ",isFirstEnter:"
            java.lang.String r2 = com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m(r2, r3, r1, r10)
            com.oplusos.systemui.common.util.LogUtil.d(r4, r8, r2)
        L8f:
            r0.setIsFirstEnter(r10)
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting r8 = com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting.getInstance(r9)
            r8.getClass()
            com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.setting.FpQLSetting.setFpQuickLaunchEnable(r9, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.proxy.QuickLaunchBackupRestoreProxy.onRestore(android.content.Context, java.util.HashMap):void");
    }
}
