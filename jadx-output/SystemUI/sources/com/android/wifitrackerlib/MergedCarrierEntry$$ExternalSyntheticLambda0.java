package com.android.wifitrackerlib;

import com.android.wifitrackerlib.WifiEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MergedCarrierEntry$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MergedCarrierEntry f$0;

    @Override // java.lang.Runnable
    public final void run() {
        WifiEntry.ConnectCallback connectCallback = this.f$0.mConnectCallback;
        if (connectCallback != null) {
            connectCallback.onConnectResult(0);
        }
    }
}
