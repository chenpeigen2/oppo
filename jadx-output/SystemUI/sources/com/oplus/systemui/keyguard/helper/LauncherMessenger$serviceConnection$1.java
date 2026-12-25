package com.oplus.systemui.keyguard.helper;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import com.oplus.systemui.keyguard.helper.LauncherMessenger;
import com.oplus.systemui.keyguard.oneshot.OneShotAnimController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LauncherMessenger$serviceConnection$1 implements ServiceConnection {
    public /* synthetic */ LauncherMessenger this$0;

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        KgdLogUtil.w("LauncherMessenger", "onBindingDied");
        this.this$0.unBindLauncherService();
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        KgdLogUtil.w("LauncherMessenger", "onNullBinding");
        this.this$0.unBindLauncherService();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    @Override // android.content.ServiceConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onServiceConnected(android.content.ComponentName r6, android.os.IBinder r7) {
        /*
            r5 = this;
            java.lang.String r6 = "onServiceConnected RemoteException = "
            java.lang.String r0 = "onServiceConnected RemoteException = "
            com.oplus.systemui.keyguard.helper.LauncherMessenger r5 = r5.this$0
            r1 = 0
            r5.serviceConnecting = r1
            java.lang.Class<com.oplus.systemui.keyguard.helper.LauncherMessenger> r2 = com.oplus.systemui.keyguard.helper.LauncherMessenger.class
            monitor-enter(r2)
            android.os.Messenger r3 = new android.os.Messenger     // Catch: java.lang.Throwable -> L5f
            r3.<init>(r7)     // Catch: java.lang.Throwable -> L5f
            com.oplus.systemui.keyguard.helper.LauncherMessenger.access$setMessenger$p(r5, r3)     // Catch: java.lang.Throwable -> L5f
            android.os.Handler r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getHandler$p(r5)     // Catch: java.lang.Throwable -> L5f
            com.oplus.systemui.keyguard.helper.LauncherMessenger$1 r3 = new com.oplus.systemui.keyguard.helper.LauncherMessenger$1     // Catch: java.lang.Throwable -> L5f
            r4 = 3
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L5f
            r3.this$0 = r5     // Catch: java.lang.Throwable -> L5f
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L5f
            r7.postAtFrontOfQueue(r3)     // Catch: java.lang.Throwable -> L5f
            com.oplus.systemui.keyguard.helper.LauncherMessenger$OnEventListener r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getOnEventListener$p(r5)     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto L33
            com.oplus.systemui.keyguard.oneshot.OneShotAnimController r7 = (com.oplus.systemui.keyguard.oneshot.OneShotAnimController) r7     // Catch: java.lang.Throwable -> L5f
            r7.onServiceConnected()     // Catch: java.lang.Throwable -> L5f
        L33:
            android.os.Message r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessage$p(r5)     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto L7c
            android.os.Messenger r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessenger$p(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            r7.getClass()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            android.os.Message r3 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessage$p(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            r7.send(r3)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            android.os.Message r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessage$p(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            r7.getClass()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            int r7 = r7.what     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            r3 = 1
            if (r7 != r3) goto L63
            android.os.Message r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessage$p(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            r7.getClass()     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            int r7 = r7.arg1     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            if (r7 != r3) goto L63
            goto L64
        L5f:
            r5 = move-exception
            goto Lb2
        L61:
            r7 = move-exception
            goto L6b
        L63:
            r3 = r1
        L64:
            com.oplus.systemui.keyguard.helper.LauncherMessenger.access$setMessage$p(r5)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            com.oplus.systemui.keyguard.helper.LauncherMessenger.access$setLauncherPageHided(r5, r3)     // Catch: java.lang.Throwable -> L5f android.os.RemoteException -> L61
            goto L7c
        L6b:
            java.lang.String r3 = "LauncherMessenger"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L5f
            r4.append(r7)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r7 = r4.toString()     // Catch: java.lang.Throwable -> L5f
            com.oplusos.keyguard.utils.KgdLogUtil.w(r3, r7)     // Catch: java.lang.Throwable -> L5f
        L7c:
            android.os.Message r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessageBackUp$p(r5)     // Catch: java.lang.Throwable -> L5f
            if (r7 == 0) goto Lb0
            android.os.Messenger r7 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessenger$p(r5)     // Catch: java.lang.Throwable -> L94 android.os.RemoteException -> L96
            r7.getClass()     // Catch: java.lang.Throwable -> L94 android.os.RemoteException -> L96
            android.os.Message r0 = com.oplus.systemui.keyguard.helper.LauncherMessenger.access$getMessageBackUp$p(r5)     // Catch: java.lang.Throwable -> L94 android.os.RemoteException -> L96
            r7.send(r0)     // Catch: java.lang.Throwable -> L94 android.os.RemoteException -> L96
            com.oplus.systemui.keyguard.helper.LauncherMessenger.access$setLauncherPageHided(r5, r1)     // Catch: java.lang.Throwable -> L94 android.os.RemoteException -> L96
            goto La8
        L94:
            r6 = move-exception
            goto Lac
        L96:
            r7 = move-exception
            java.lang.String r0 = "LauncherMessenger"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L94
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L94
            r1.append(r7)     // Catch: java.lang.Throwable -> L94
            java.lang.String r6 = r1.toString()     // Catch: java.lang.Throwable -> L94
            com.oplusos.keyguard.utils.KgdLogUtil.w(r0, r6)     // Catch: java.lang.Throwable -> L94
        La8:
            com.oplus.systemui.keyguard.helper.LauncherMessenger.access$setMessageBackUp$p(r5)     // Catch: java.lang.Throwable -> L5f
            goto Lb0
        Lac:
            com.oplus.systemui.keyguard.helper.LauncherMessenger.access$setMessageBackUp$p(r5)     // Catch: java.lang.Throwable -> L5f
            throw r6     // Catch: java.lang.Throwable -> L5f
        Lb0:
            monitor-exit(r2)
            return
        Lb2:
            monitor-exit(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.helper.LauncherMessenger$serviceConnection$1.onServiceConnected(android.content.ComponentName, android.os.IBinder):void");
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        KgdLogUtil.w("LauncherMessenger", "onServiceDisconnected");
        this.this$0.unBindLauncherService();
        LauncherMessenger.OnEventListener onEventListener = this.this$0.onEventListener;
        if (onEventListener != null) {
            ((OneShotAnimController) onEventListener).onServiceDisconnected();
        }
        Handler handler = this.this$0.handler;
        LauncherMessenger launcherMessenger = this.this$0;
        LauncherMessenger.AnonymousClass1 anonymousClass1 = new LauncherMessenger.AnonymousClass1(4);
        anonymousClass1.this$0 = launcherMessenger;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass1, 1000L);
    }
}
