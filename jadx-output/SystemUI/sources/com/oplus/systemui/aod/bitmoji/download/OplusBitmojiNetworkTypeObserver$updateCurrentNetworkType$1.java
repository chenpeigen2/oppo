package com.oplus.systemui.aod.bitmoji.download;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1 implements Runnable {
    public /* synthetic */ OplusBitmojiNetworkTypeObserver this$0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025 A[PHI: r2
  0x0025: PHI (r2v11 int) = (r2v9 int), (r2v10 int) binds: [B:12:0x0023, B:15:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r5 = this;
            com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver r0 = r5.this$0
            android.net.ConnectivityManager r0 = com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver.access$getMConnectivityManager$p(r0)
            r1 = 0
            if (r0 == 0) goto Le
            android.net.Network r0 = r0.getActiveNetwork()
            goto Lf
        Le:
            r0 = r1
        Lf:
            com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver r2 = r5.this$0
            android.net.ConnectivityManager r2 = com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver.access$getMConnectivityManager$p(r2)
            if (r2 == 0) goto L1b
            android.net.NetworkCapabilities r1 = r2.getNetworkCapabilities(r0)
        L1b:
            r0 = -1
            if (r1 == 0) goto L2f
            r2 = 0
            boolean r3 = r1.hasTransport(r2)
            if (r3 == 0) goto L27
        L25:
            r0 = r2
            goto L2f
        L27:
            r2 = 1
            boolean r1 = r1.hasTransport(r2)
            if (r1 == 0) goto L2f
            goto L25
        L2f:
            com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver r1 = r5.this$0
            int r2 = r1.mNetworkType
            if (r2 == r0) goto L74
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L55
            java.lang.String r2 = "Aod"
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r2)
            if (r2 == 0) goto L55
            int r1 = r1.mNetworkType
            java.lang.String r2 = " to "
            java.lang.String r3 = "OplusBitmojiNetworkTypeObserver-->"
            java.lang.String r4 = "network type change from "
            java.lang.String r1 = com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(r4, r1, r0, r2, r3)
            java.lang.String r2 = "SystemUi--Aod"
            android.util.Log.d(r2, r1)
        L55:
            com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver r1 = r5.this$0
            r1.mNetworkType = r0
            com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver$OnNetworkTypeChangeListener r0 = com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver.access$getMListener$p(r1)
            if (r0 == 0) goto L74
            com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver r5 = r5.this$0
            android.os.Handler r1 = com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver.access$getMHandler$p(r5)
            com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1$3$1 r2 = new com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1$3$1
            r2.<init>()
            r2.$it = r0
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r1.post(r2)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.aod.bitmoji.download.OplusBitmojiNetworkTypeObserver$updateCurrentNetworkType$1.run():void");
    }
}
