package com.oplus.systemui.recents;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SecondaryHomeServiceExImpl$secondaryOverviewServiceConnection$1 implements ServiceConnection {
    public /* synthetic */ SecondaryHomeServiceExImpl this$0;

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        Log.w("SecondaryHomeService", "Binding died of '" + componentName + "', try reconnecting");
        SecondaryHomeServiceExImpl secondaryHomeServiceExImpl = this.this$0;
        secondaryHomeServiceExImpl.currentBoundedUserId = -1;
        secondaryHomeServiceExImpl.retryConnectionWithBackoff$1();
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        Log.w("SecondaryHomeService", "Null binding of '" + componentName + "', try reconnecting");
        SecondaryHomeServiceExImpl secondaryHomeServiceExImpl = this.this$0;
        secondaryHomeServiceExImpl.currentBoundedUserId = -1;
        secondaryHomeServiceExImpl.retryConnectionWithBackoff$1();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    @Override // android.content.ServiceConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onServiceConnected(android.content.ComponentName r5, android.os.IBinder r6) throws android.os.RemoteException {
        /*
            r4 = this;
            java.lang.String r5 = "Overview proxy service connected"
            java.lang.String r0 = "SecondaryHomeService"
            android.util.Log.d(r0, r5)
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0
            r1 = 0
            r5.connectionBackoffAttempts = r1
            android.os.Handler r5 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getHandler$p(r5)
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r2 = r4.this$0
            java.lang.Runnable r2 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getDeferredConnectionCallback$p(r2)
            r5.removeCallbacks(r2)
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0     // Catch: android.os.RemoteException -> La2
            android.os.IBinder$DeathRecipient r5 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getOverviewServiceDeathRcpt$p(r5)     // Catch: android.os.RemoteException -> La2
            r6.linkToDeath(r5, r1)     // Catch: android.os.RemoteException -> La2
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0
            com.android.systemui.settings.UserTracker r1 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getUserTracker$p(r5)
            int r1 = r1.getUserId()
            r5.currentBoundedUserId = r1
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0
            com.oplus.systemui.ISecondaryOverviewProxy r6 = com.oplus.systemui.ISecondaryOverviewProxy.Stub.asInterface(r6)
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$setSecondaryOverviewProxy$p(r5, r6)
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0
            android.os.Bundle r5 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getBundle$p(r5)
            r6 = 0
            if (r5 == 0) goto L77
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r1 = r4.this$0
            com.oplus.systemui.ISecondarySystemUiProxy r2 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getSecondarySysUiProxy$p(r1)
            android.os.IBinder r2 = r2.asBinder()
            java.lang.String r3 = "extra_secondary_sysui_proxy"
            r5.putBinder(r3, r2)
            java.lang.String r5 = "SecondOverviewProxyService connected, initializing overview proxy"
            android.util.Log.d(r0, r5)     // Catch: android.os.RemoteException -> L64
            com.oplus.systemui.ISecondaryOverviewProxy r5 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getSecondaryOverviewProxy$p(r1)     // Catch: android.os.RemoteException -> L64
            if (r5 == 0) goto L66
            android.os.Bundle r2 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getBundle$p(r1)     // Catch: android.os.RemoteException -> L64
            r5.onInitialize(r2)     // Catch: android.os.RemoteException -> L64
            kotlin.Unit r5 = kotlin.Unit.INSTANCE     // Catch: android.os.RemoteException -> L64
            goto L75
        L64:
            r5 = move-exception
            goto L68
        L66:
            r5 = r6
            goto L75
        L68:
            r2 = -1
            r1.currentBoundedUserId = r2
            java.lang.String r1 = "Failed to call onInitialize()"
            int r5 = android.util.Log.e(r0, r1, r5)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
        L75:
            if (r5 != 0) goto L8c
        L77:
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r5 == 0) goto L8c
            java.lang.String r5 = "Common"
            boolean r5 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r5)
            if (r5 == 0) goto L8c
            java.lang.String r5 = "SystemUi--Common"
            java.lang.String r0 = "SecondaryHomeService-->onServiceConnected: bundle is null"
            android.util.Log.d(r5, r0)
        L8c:
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0
            r5.notifyConnectionChanged$1()
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0
            java.lang.Runnable r5 = com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$getLatchForOnUserChanging$p(r5)
            if (r5 == 0) goto La1
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r4 = r4.this$0
            r5.run()
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl.access$setLatchForOnUserChanging$p(r4, r6)
        La1:
            return
        La2:
            r5 = move-exception
            java.lang.String r6 = "Lost connection to secondaryHome service"
            android.util.Log.e(r0, r6, r5)
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r5 = r4.this$0
            java.lang.String r6 = "Lost connection to launcher service"
            r5.disconnectFromSecondaryHomeService(r6)
            com.oplus.systemui.recents.SecondaryHomeServiceExImpl r4 = r4.this$0
            r4.retryConnectionWithBackoff$1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.recents.SecondaryHomeServiceExImpl$secondaryOverviewServiceConnection$1.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.w("SecondaryHomeService", "Service disconnected");
        this.this$0.currentBoundedUserId = -1;
    }
}
