package com.android.systemui.statusbar.connectivity;

import android.content.Intent;
import com.android.settingslib.wifi.WifiStatusTracker;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiSignalController$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ WifiSignalController f$0;
    public /* synthetic */ Intent f$1;

    @Override // java.lang.Runnable
    public final void run() {
        WifiSignalController wifiSignalController = this.f$0;
        Intent intent = this.f$1;
        WifiStatusTracker wifiStatusTracker = wifiSignalController.mWifiTracker;
        if (wifiStatusTracker.mWifiManager != null) {
            String action = intent.getAction();
            if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                wifiStatusTracker.updateWifiState();
            } else if (action.equals("android.net.wifi.RSSI_CHANGED")) {
                int intExtra = intent.getIntExtra("newRssi", -200);
                wifiStatusTracker.rssi = intExtra;
                wifiStatusTracker.level = wifiStatusTracker.mWifiManager.calculateSignalLevel(intExtra);
            }
        }
        LogUtil.i(LogUtil.TAG_STATUSBAR, wifiSignalController.mTag, "wifi Broadcast action = " + intent.getAction() + " state=" + wifiStatusTracker.state + " enabled=" + wifiStatusTracker.enabled + " connected=" + wifiStatusTracker.connected + " isDefaultNetwork=" + wifiStatusTracker.isDefaultNetwork + " rssi=" + wifiStatusTracker.rssi + " level=" + wifiStatusTracker.level + " statusLabel = " + ((WifiState) wifiSignalController.mCurrentState).statusLabel + " isDirty = " + wifiSignalController.isDirty());
        wifiSignalController.copyWifiStates();
        wifiSignalController.notifyListenersIfNecessary();
    }
}
