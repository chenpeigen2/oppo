package com.android.settingslib.wifi;

import com.android.settingslib.wifi.WifiTracker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ WifiTracker.WifiListenerExecutor f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiTracker.WifiListenerExecutor wifiListenerExecutor = this.f$0;
        wifiListenerExecutor.mDelegatee.onWifiStateChanged(this.f$1);
    }
}
