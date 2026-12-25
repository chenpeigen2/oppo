package com.android.systemui.statusbar.connectivity;

import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import com.android.settingslib.wifi.WifiStatusTracker;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class WifiSignalController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WifiSignalController f$0;

    public /* synthetic */ WifiSignalController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WifiSignalController wifiSignalController = this.f$0;
        switch (i) {
            case 0:
                LogUtil.i(LogUtil.TAG_STATUSBAR, wifiSignalController.mTag, "setWifiEnabled time out, start check wifi status");
                WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda0 = new WifiSignalController$$ExternalSyntheticLambda0(2);
                wifiSignalController$$ExternalSyntheticLambda0.f$0 = wifiSignalController;
                VarHandle.storeStoreFence();
                wifiSignalController.doInBackground(wifiSignalController$$ExternalSyntheticLambda0);
                break;
            case 1:
                WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda02 = new WifiSignalController$$ExternalSyntheticLambda0(3);
                wifiSignalController$$ExternalSyntheticLambda02.f$0 = wifiSignalController;
                VarHandle.storeStoreFence();
                wifiSignalController.doInBackground(wifiSignalController$$ExternalSyntheticLambda02);
                break;
            case 2:
                WifiStatusTracker wifiStatusTracker = wifiSignalController.mWifiTracker;
                if (wifiStatusTracker.mWifiManager != null) {
                    wifiStatusTracker.updateWifiState();
                    NetworkInfo networkInfo = wifiStatusTracker.mConnectivityManager.getNetworkInfo(1);
                    boolean z = networkInfo != null && networkInfo.isConnected();
                    wifiStatusTracker.connected = z;
                    String str = null;
                    wifiStatusTracker.mWifiInfo = null;
                    wifiStatusTracker.ssid = null;
                    if (z) {
                        WifiInfo connectionInfo = wifiStatusTracker.mWifiManager.getConnectionInfo();
                        wifiStatusTracker.mWifiInfo = connectionInfo;
                        if (connectionInfo != null) {
                            if (connectionInfo.isPasspointAp() || wifiStatusTracker.mWifiInfo.isOsuAp()) {
                                wifiStatusTracker.ssid = wifiStatusTracker.mWifiInfo.getPasspointProviderFriendlyName();
                            } else {
                                String ssid = wifiStatusTracker.mWifiInfo.getSSID();
                                if (ssid != null && !"<unknown ssid>".equals(ssid)) {
                                    str = ssid;
                                }
                                wifiStatusTracker.ssid = str;
                            }
                            wifiStatusTracker.isCarrierMerged = wifiStatusTracker.mWifiInfo.isCarrierMerged();
                            wifiStatusTracker.subId = wifiStatusTracker.mWifiInfo.getSubscriptionId();
                            int rssi = wifiStatusTracker.mWifiInfo.getRssi();
                            wifiStatusTracker.rssi = rssi;
                            wifiStatusTracker.level = wifiStatusTracker.mWifiManager.calculateSignalLevel(rssi);
                            wifiStatusTracker.maybeRequestNetworkScore();
                        }
                    }
                    wifiStatusTracker.updateStatusLabel();
                }
                wifiSignalController.copyWifiStates();
                wifiSignalController.notifyListenersIfNecessary();
                break;
            default:
                String str2 = wifiSignalController.mTag;
                StringBuilder sb = new StringBuilder("handleStatusUpdated state=");
                WifiStatusTracker wifiStatusTracker2 = wifiSignalController.mWifiTracker;
                sb.append(wifiStatusTracker2.state);
                sb.append(" enabled=");
                sb.append(wifiStatusTracker2.enabled);
                sb.append(" connected=");
                sb.append(wifiStatusTracker2.connected);
                sb.append(" isDefaultNetwork=");
                sb.append(wifiStatusTracker2.isDefaultNetwork);
                sb.append(" rssi=");
                sb.append(wifiStatusTracker2.rssi);
                sb.append(" level=");
                sb.append(wifiStatusTracker2.level);
                sb.append(" statusLabel=");
                sb.append(wifiStatusTracker2.statusLabel);
                sb.append(" isDirty=");
                sb.append(wifiSignalController.isDirty());
                LogUtil.i(LogUtil.TAG_STATUSBAR, str2, sb.toString());
                wifiSignalController.copyWifiStates();
                wifiSignalController.notifyListenersIfNecessary();
                break;
        }
    }
}
