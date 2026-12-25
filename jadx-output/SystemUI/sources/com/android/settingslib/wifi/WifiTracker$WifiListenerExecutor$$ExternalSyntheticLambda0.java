package com.android.settingslib.wifi;

import com.android.settingslib.wifi.WifiTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WifiTracker.WifiListener f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WifiTracker.WifiListener wifiListener = this.f$0;
        switch (i) {
            case 0:
                wifiListener.onAccessPointsChanged();
                break;
            default:
                wifiListener.onConnectedChanged();
                break;
        }
    }
}
