package com.android.wifitrackerlib;

import com.android.wifitrackerlib.WifiEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class HotspotNetworkEntry$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                WifiEntry.ConnectCallback connectCallback = ((HotspotNetworkEntry) obj).mConnectCallback;
                if (connectCallback != null) {
                    connectCallback.onConnectResult(2);
                    break;
                }
                break;
            case 1:
                WifiEntry.ConnectCallback connectCallback2 = ((HotspotNetworkEntry) obj).mConnectCallback;
                if (connectCallback2 != null) {
                    connectCallback2.onConnectResult(0);
                    break;
                }
                break;
            default:
                ((WifiEntry.ConnectCallback) obj).onConnectResult(2);
                break;
        }
    }
}
