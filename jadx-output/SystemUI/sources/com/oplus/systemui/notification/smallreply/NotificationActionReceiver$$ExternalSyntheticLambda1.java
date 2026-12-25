package com.oplus.systemui.notification.smallreply;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NotificationActionReceiver$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ NotificationActionReceiver f$0;
    public /* synthetic */ PendingIntent f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Intent f$5;
    public /* synthetic */ String f$6;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws android.app.PendingIntent.CanceledException {
        /*
            r12 = this;
            com.oplus.systemui.notification.smallreply.NotificationActionReceiver r0 = r12.f$0
            android.app.PendingIntent r1 = r12.f$1
            android.content.Context r2 = r12.f$2
            java.lang.String r3 = r12.f$3
            int r4 = r12.f$4
            android.content.Intent r5 = r12.f$5
            java.lang.String r7 = r12.f$6
            r0.getClass()
            if (r1 == 0) goto Ld8
            boolean r12 = r1.isActivity()
            if (r12 == 0) goto Ld8
            boolean r12 = android.view.OplusScreenDragUtil.isOffsetState()     // Catch: java.lang.Exception -> Lcc
            r6 = 0
            if (r12 != 0) goto La2
            android.content.ContentResolver r12 = r2.getContentResolver()     // Catch: java.lang.Exception -> Lcc
            java.lang.String r8 = "one_handed_mode_activated"
            r9 = -2
            int r12 = android.provider.Settings.Secure.getIntForUser(r12, r8, r6, r9)     // Catch: java.lang.Exception -> Lcc
            r8 = 1
            if (r12 != r8) goto L31
            goto La2
        L31:
            java.lang.String r12 = "com.tencent.mm"
            boolean r12 = r12.equals(r3)     // Catch: java.lang.Exception -> Lcc
            r0 = 0
            if (r12 == 0) goto L65
            android.content.Intent r12 = r1.getIntent()     // Catch: java.lang.Exception -> Lcc
            if (r12 != 0) goto L42
        L40:
            r12 = r0
            goto L53
        L42:
            android.content.Intent r12 = r1.getIntent()     // Catch: java.lang.Exception -> Lcc
            android.os.Bundle r12 = com.android.systemui.util.HeadsUpToZoomUtils.calculateFlexibleWindowBounds(r12, r2, r4)     // Catch: java.lang.Exception -> Lcc
            java.lang.String r9 = "androidx.flexible.ResizeMode"
            int r9 = r12.getInt(r9, r6)     // Catch: java.lang.Exception -> Lcc
            r10 = 4
            if (r9 != r10) goto L40
        L53:
            if (r12 == 0) goto L56
            goto L57
        L56:
            r8 = r6
        L57:
            if (r8 != 0) goto L65
            r1.send()     // Catch: android.app.PendingIntent.CanceledException -> L5d java.lang.Exception -> Lcc
            return
        L5d:
            r0 = move-exception
            r12 = r0
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> Lcc
            r0.<init>(r12)     // Catch: java.lang.Exception -> Lcc
            throw r0     // Catch: java.lang.Exception -> Lcc
        L65:
            android.content.Intent r12 = new android.content.Intent     // Catch: java.lang.Exception -> Lcc
            java.lang.String r8 = "android.intent.action.MAIN"
            r12.<init>(r8, r0)     // Catch: java.lang.Exception -> Lcc
            r12.setPackage(r3)     // Catch: java.lang.Exception -> Lcc
            java.lang.String r0 = "android.intent.category.LAUNCHER"
            r12.addCategory(r0)     // Catch: java.lang.Exception -> Lcc
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r12.addFlags(r0)     // Catch: java.lang.Exception -> Lcc
            android.content.pm.PackageManager r0 = r2.getPackageManager()     // Catch: java.lang.Exception -> Lcc
            java.util.List r12 = r0.queryIntentActivitiesAsUser(r12, r6, r4)     // Catch: java.lang.Exception -> Lcc
            java.lang.String r0 = "opPkg"
            java.lang.String r11 = r5.getStringExtra(r0)     // Catch: java.lang.Exception -> Lcc
            if (r12 == 0) goto Ld8
            int r12 = r12.size()     // Catch: java.lang.Exception -> Lcc
            if (r12 <= 0) goto Ld8
            android.content.Intent r6 = r1.getIntent()     // Catch: java.lang.Exception -> Lcc
            java.lang.Integer r8 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> Lcc
            java.lang.String r9 = r2.getPackageName()     // Catch: java.lang.Exception -> Lcc
            r10 = 21
            com.oplus.systemui.notification.utlils.NotificationZoomStartUtil.startZoomFromNotification(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> Lcc
            return
        La2:
            r1.send()     // Catch: java.lang.Exception -> Lcc
            android.widget.Toast r12 = r0.mToast     // Catch: java.lang.Exception -> Lcc
            r1 = 2131955014(0x7f130d46, float:1.9546544E38)
            if (r12 != 0) goto Lbb
            android.content.res.Resources r12 = r2.getResources()     // Catch: java.lang.Exception -> Lcc
            java.lang.String r12 = r12.getString(r1)     // Catch: java.lang.Exception -> Lcc
            android.widget.Toast r12 = android.widget.Toast.makeText(r2, r12, r6)     // Catch: java.lang.Exception -> Lcc
            r0.mToast = r12     // Catch: java.lang.Exception -> Lcc
            goto Lc6
        Lbb:
            android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Exception -> Lcc
            java.lang.String r1 = r2.getString(r1)     // Catch: java.lang.Exception -> Lcc
            r12.setText(r1)     // Catch: java.lang.Exception -> Lcc
        Lc6:
            android.widget.Toast r12 = r0.mToast     // Catch: java.lang.Exception -> Lcc
            r12.show()     // Catch: java.lang.Exception -> Lcc
            return
        Lcc:
            r0 = move-exception
            r12 = r0
            java.lang.String r0 = "NotificationActionReceiver"
            java.lang.String r1 = "pip reply wrong"
            java.lang.String r2 = "Notification"
            com.oplusos.systemui.common.util.LogUtil.e(r2, r0, r1, r12)
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.notification.smallreply.NotificationActionReceiver$$ExternalSyntheticLambda1.run():void");
    }
}
