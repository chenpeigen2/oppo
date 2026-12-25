package com.android.systemui.statusbar.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class PhoneStatusBarPolicy$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ PhoneStatusBarPolicy f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r7 = this;
            com.android.systemui.statusbar.phone.PhoneStatusBarPolicy r0 = r7.f$0
            int r1 = r7.f$1
            int r7 = r7.f$2
            java.lang.String r2 = r0.mSlotManagedProfile
            com.android.systemui.statusbar.phone.ui.StatusBarIconController r3 = r0.mIconController
            java.lang.String r4 = "PhoneStatusBarPolicy"
            if (r1 == 0) goto L30
            com.android.systemui.statusbar.policy.KeyguardStateController r5 = r0.mKeyguardStateController
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r5 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r5
            boolean r6 = r5.mShowing
            if (r6 == 0) goto L1a
            boolean r5 = r5.mOccluded
            if (r5 == 0) goto L30
        L1a:
            android.os.UserManager r5 = r0.mUserManager     // Catch: android.content.res.Resources.NotFoundException -> L21
            java.lang.String r7 = r5.getProfileAccessibilityString(r7)     // Catch: android.content.res.Resources.NotFoundException -> L21
            goto L28
        L21:
            java.lang.String r5 = "Accessibility string not found for userId:"
            androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(r7, r5, r4)
            java.lang.String r7 = ""
        L28:
            r5 = r3
            com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl r5 = (com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl) r5
            r5.setIcon(r2, r1, r7)
            r7 = 1
            goto L31
        L30:
            r7 = 0
        L31:
            boolean r1 = r0.mProfileIconVisible
            if (r1 == r7) goto L44
            java.lang.String r1 = "Statusbar"
            java.lang.String r5 = "updateProfileIcon: showIcon = "
            com.android.systemui.navigationbar.TaskbarDelegate$1$$ExternalSyntheticOutline0.m(r5, r1, r4, r7)
            com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl r3 = (com.android.systemui.statusbar.phone.ui.StatusBarIconControllerImpl) r3
            r3.setIconVisibility(r2, r7)
            r0.mProfileIconVisible = r7
        L44:
            com.android.systemui.statusbar.OplusStatusBarDependencyInstance r7 = com.android.systemui.statusbar.OplusStatusBarDependencyInstance.INSTANCE
            com.android.systemui.statusbar.OplusStatusBarDependencyEx r7 = r7.getOplusStatusBarDependencyEx()
            com.android.systemui.statusbar.phone.OplusPhoneStatusBarPolicyEx r7 = r7.getOplusPhoneStatusBarPolicyEx()
            r7.getClass()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.phone.PhoneStatusBarPolicy$$ExternalSyntheticLambda2.run():void");
    }
}
