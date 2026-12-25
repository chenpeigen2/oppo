package com.oplus.systemui.statusbar.icon.ui.viewmodel;

import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusNotificationIconAreaViewModel$icons$1$2 implements Function2 {
    public /* synthetic */ OplusNotificationIconAreaViewModel this$0;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7 A[LOOP:0: B:20:0x0056->B:42:0x00b7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11) {
        /*
            r9 = this;
            com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData r10 = (com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData) r10
            com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData r11 = (com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconsViewData) r11
            com.oplus.systemui.statusbar.icon.ui.viewmodel.OplusNotificationIconAreaViewModel r9 = r9.this$0
            java.util.List r10 = r10.getVisibleIcons()
            java.util.List r0 = r11.getVisibleIcons()
            int r11 = r11.getIconLimit()
            r9.getClass()
            boolean r9 = r0.isEmpty()
            java.lang.String r1 = "SystemUi--Notification"
            java.lang.String r2 = "Notification"
            r3 = 1
            r4 = 0
            if (r9 == 0) goto L3a
            boolean r9 = r10.isEmpty()
            if (r9 == 0) goto L3a
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r9 == 0) goto Ld9
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r9 == 0) goto Ld9
            java.lang.String r9 = "OplusNotificationIconAreaViewModel-->checkNeedFreshIcon: false, empty"
            android.util.Log.d(r1, r9)
            goto Ld9
        L3a:
            r9 = r0
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto Ld8
            int r9 = r10.size()
            int r5 = r0.size()
            if (r9 != r5) goto Ld8
            int r9 = r0.size()
            if (r9 <= r11) goto L54
            goto L55
        L54:
            r11 = r9
        L55:
            r9 = r4
        L56:
            if (r9 >= r11) goto Lba
            java.lang.Object r5 = r0.get(r9)
            com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconInfo r5 = (com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconInfo) r5
            android.graphics.drawable.Icon r5 = r5.getSourceIcon()
            java.lang.Object r6 = r10.get(r9)
            com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconInfo r6 = (com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconInfo) r6
            android.graphics.drawable.Icon r6 = r6.getSourceIcon()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            if (r7 == 0) goto L74
        L72:
            r5 = r3
            goto Lb4
        L74:
            int r7 = r5.getType()
            int r8 = r6.getType()
            if (r7 == r8) goto L80
        L7e:
            r5 = r4
            goto Lb4
        L80:
            int r7 = r5.getType()
            r8 = 2
            if (r7 == r8) goto L9b
            r8 = 4
            if (r7 == r8) goto L8e
            r8 = 6
            if (r7 == r8) goto L8e
            goto L7e
        L8e:
            java.lang.String r5 = r5.getUriString()
            java.lang.String r6 = r6.getUriString()
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)
            goto Lb4
        L9b:
            java.lang.String r7 = r5.getResPackage()
            java.lang.String r8 = r6.getResPackage()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r8)
            if (r7 == 0) goto L7e
            int r5 = r5.getResId()
            int r6 = r6.getResId()
            if (r5 != r6) goto L7e
            goto L72
        Lb4:
            if (r5 != 0) goto Lb7
            goto Ld8
        Lb7:
            int r9 = r9 + 1
            goto L56
        Lba:
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r9 == 0) goto Ld9
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r9 == 0) goto Ld9
            int r9 = r10.size()
            java.lang.String r10 = ", showIconNum: "
            java.lang.String r0 = "OplusNotificationIconAreaViewModel-->"
            java.lang.String r2 = "checkNeedFreshIcon: false, size: "
            java.lang.String r9 = com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(r2, r9, r11, r10, r0)
            android.util.Log.d(r1, r9)
            goto Ld9
        Ld8:
            r4 = r3
        Ld9:
            r9 = r4 ^ 1
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.icon.ui.viewmodel.OplusNotificationIconAreaViewModel$icons$1$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
