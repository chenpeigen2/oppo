package com.oplus.systemui.keyguard.customize.provider;

import android.content.Context;
import android.os.oplusdevicepolicy.OplusDevicepolicyManager;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class CustomizeSettingsProvider$init$1$1 implements OplusDevicepolicyManager.OplusDevicePolicyObserver {
    public /* synthetic */ Context $it;
    public /* synthetic */ CustomizeSettingsProvider this$0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOplusDevicePolicyUpdate(java.lang.String r6, java.lang.String r7) {
        /*
            r5 = this;
            int r7 = r6.hashCode()
            java.lang.String r0 = "CustomizeSettingsProvider-->"
            java.lang.String r1 = "SystemUi--Keyguard"
            java.lang.String r2 = "Keyguard"
            switch(r7) {
                case -1519930675: goto L96;
                case -878026870: goto L87;
                case -864256377: goto L6f;
                case -586032358: goto L57;
                case 87574960: goto L3e;
                case 1349260213: goto L29;
                case 1993791371: goto Lf;
                default: goto Ld;
            }
        Ld:
            goto L9e
        Lf:
            java.lang.String r7 = "disable_keyguard_forget_password"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L19
            goto L9e
        L19:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r7 = r5.this$0
            android.content.Context r3 = r5.$it
            android.os.customize.OplusCustomizeControlerManager r3 = android.os.customize.OplusCustomizeControlerManager.getInstance(r3)
            boolean r3 = r3.isDisableKeyguardForgetPassword()
            r7.mNeedDisableForgetPassword = r3
            goto Lc0
        L29:
            java.lang.String r7 = "persist.sys.mdm_pictorial_change_disable"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L34
            goto L9e
        L34:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r7 = r5.this$0
            boolean r3 = r7.isNeedDisablePictorial()
            r7.mNeedDisablePictorial = r3
            goto Lc0
        L3e:
            java.lang.String r7 = "disable_keyguard_flashlight_pictorial"
            boolean r3 = r6.equals(r7)
            if (r3 != 0) goto L47
            goto L9e
        L47:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r3 = r5.this$0
            android.content.Context r4 = r5.$it
            android.os.customize.OplusCustomizeControlerManager r4 = android.os.customize.OplusCustomizeControlerManager.getInstance(r4)
            boolean r7 = r4.isDisabledKeyguardPolicy(r7)
            r3.mNeedDisableFlashlightPictorial = r7
            goto Lc0
        L57:
            java.lang.String r7 = "disable_keyguard_none"
            boolean r3 = r6.equals(r7)
            if (r3 != 0) goto L60
            goto L9e
        L60:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r3 = r5.this$0
            android.content.Context r4 = r5.$it
            android.os.customize.OplusCustomizeControlerManager r4 = android.os.customize.OplusCustomizeControlerManager.getInstance(r4)
            boolean r7 = r4.isDisabledKeyguardPolicy(r7)
            r3.mNeedDisableNone = r7
            goto Lc0
        L6f:
            java.lang.String r7 = "disable_keyguard_camera"
            boolean r3 = r6.equals(r7)
            if (r3 != 0) goto L78
            goto L9e
        L78:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r3 = r5.this$0
            android.content.Context r4 = r5.$it
            android.os.customize.OplusCustomizeControlerManager r4 = android.os.customize.OplusCustomizeControlerManager.getInstance(r4)
            boolean r7 = r4.isDisabledKeyguardPolicy(r7)
            r3.mNeedDisableCamera = r7
            goto Lc0
        L87:
            java.lang.String r7 = "hide_keyguard_by_mdm"
            boolean r7 = r6.equals(r7)
            if (r7 != 0) goto L90
            goto L9e
        L90:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r7 = r5.this$0
            r7.isNeedHideKeyguardByMdm()
            goto Lc0
        L96:
            java.lang.String r7 = "disable_keyguard_notification"
            boolean r3 = r6.equals(r7)
            if (r3 != 0) goto Lb2
        L9e:
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto Lc0
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r7 == 0) goto Lc0
            java.lang.String r7 = "key is "
            java.lang.String r3 = "can't get "
            com.oplus.systemui.aod.anim.OplusAODMaskAnimController$getMaskOutAnim$2$$ExternalSyntheticOutline0.m(r7, r6, r3, r0, r1)
            goto Lc0
        Lb2:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r3 = r5.this$0
            android.content.Context r4 = r5.$it
            android.os.customize.OplusCustomizeControlerManager r4 = android.os.customize.OplusCustomizeControlerManager.getInstance(r4)
            boolean r7 = r4.isDisabledKeyguardPolicy(r7)
            r3.mNeedDisableNotification = r7
        Lc0:
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto Ld2
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r7 == 0) goto Ld2
            java.lang.String r7 = "onOplusDevicePolicyUpdate,key="
            com.oplus.keyguard.settings.KeyguardSettingProvider$$ExternalSyntheticOutline0.m(r7, r6, r0, r1)
        Ld2:
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r7 = r5.this$0
            java.util.HashMap r7 = com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider.access$getMListenerHashMap$p(r7)
            r7.getClass()
            java.lang.Object r7 = r7.get(r6)
            if (r7 == 0) goto Lf3
            com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider r5 = r5.this$0
            java.util.HashMap r5 = com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider.access$getMListenerHashMap$p(r5)
            java.lang.Object r5 = r5.get(r6)
            r5.getClass()
            com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager$OnChangeListener r5 = (com.oplus.systemui.keyguard.customize.KeyguardCustomizeManager.OnChangeListener) r5
            r5.onChange()
        Lf3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.customize.provider.CustomizeSettingsProvider$init$1$1.onOplusDevicePolicyUpdate(java.lang.String, java.lang.String):void");
    }

    public final void onOplusDevicePolicyUpdate(String str, List list) {
    }
}
