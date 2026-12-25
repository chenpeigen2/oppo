package com.android.wifitrackerlib;

import com.android.wifitrackerlib.WifiEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class StandardWifiEntry$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WifiEntry.ConnectCallback f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WifiEntry.ConnectCallback connectCallback = this.f$0;
        switch (i) {
            case 0:
                connectCallback.onConnectResult(3);
                break;
            default:
                connectCallback.onConnectResult(1);
                break;
        }
    }
}
