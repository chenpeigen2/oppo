package com.android.systemui.qs.tiles.dialog;

import android.net.wifi.WifiManager;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class WifiStateWorker$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ WifiStateWorker f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiStateWorker wifiStateWorker = this.f$0;
        boolean z = this.f$1;
        WifiManager wifiManager = wifiStateWorker.mWifiManager;
        if (wifiManager == null) {
            return;
        }
        wifiStateWorker.mWifiState = z ? 2 : 0;
        if (wifiManager.setWifiEnabled(z)) {
            return;
        }
        Log.e("WifiStateWorker", "Failed to WifiManager.setWifiEnabled(" + z + ");");
    }
}
