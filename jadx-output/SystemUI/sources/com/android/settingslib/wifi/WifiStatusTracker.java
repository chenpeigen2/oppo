package com.android.settingslib.wifi;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkKey;
import android.net.NetworkRequest;
import android.net.NetworkScoreManager;
import android.net.ScoredNetwork;
import android.net.TransportInfo;
import android.net.vcn.VcnTransportInfo;
import android.net.vcn.VcnUtils;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkScoreCache;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiStatusTracker {
    public boolean connected;
    public boolean enabled;
    public boolean isCaptivePortal;
    public boolean isCarrierMerged;
    public boolean isDefaultNetwork;
    public int level;
    public AnonymousClass3 mCacheListener;
    public Runnable mCallback;
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public AnonymousClass1 mDefaultNetworkCallback;
    public NetworkCapabilities mDefaultNetworkCapabilities;
    public Handler mHandler;
    public String[] mHistory;
    public int mHistoryIndex;
    public Handler mMainThreadHandler;
    public AnonymousClass1 mNetworkCallback;
    public NetworkRequest mNetworkRequest;
    public NetworkScoreManager mNetworkScoreManager;
    public Set mNetworks;
    public Outer mOuter;
    public int mPrimaryNetworkId;
    public WifiInfo mWifiInfo;
    public WifiManager mWifiManager;
    public WifiNetworkScoreCache mWifiNetworkScoreCache;
    public int rssi;
    public String ssid;
    public int state;
    public String statusLabel;
    public int subId;
    public static final SimpleDateFormat SSDF = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT);
    public static final boolean DEBUG = Log.isLoggable("WifiStatusTracker", 3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.wifi.WifiStatusTracker$1, reason: invalid class name */
    public final class AnonymousClass1 extends ConnectivityManager.NetworkCallback {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ WifiStatusTracker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass1(WifiStatusTracker wifiStatusTracker, int i) {
            super(1);
            this.$r8$classId = i;
            this.this$0 = wifiStatusTracker;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            switch (this.$r8$classId) {
                case 0:
                    WifiInfo mainOrUnderlyingWifiInfo = this.this$0.getMainOrUnderlyingWifiInfo(networkCapabilities);
                    if (networkCapabilities != null && (mainOrUnderlyingWifiInfo != null || networkCapabilities.hasTransport(1))) {
                        String str = WifiStatusTracker.SSDF.format(Long.valueOf(System.currentTimeMillis())) + ",onCapabilitiesChanged: network=" + network + ",networkCapabilities=" + networkCapabilities;
                        WifiStatusTracker wifiStatusTracker = this.this$0;
                        String[] strArr = wifiStatusTracker.mHistory;
                        int i = wifiStatusTracker.mHistoryIndex;
                        strArr[i] = str;
                        wifiStatusTracker.mHistoryIndex = (i + 1) % 32;
                    }
                    if (mainOrUnderlyingWifiInfo != null && mainOrUnderlyingWifiInfo.isPrimary()) {
                        StringBuilder sb = new StringBuilder("mNetworkCallback onCapabilitiesChanged network:");
                        sb.append(network);
                        sb.append(" mPrimaryNetworkId:");
                        Fragment$5$$ExternalSyntheticOutline0.m(this.this$0.mPrimaryNetworkId, "WifiStatusTracker", sb);
                        if (!this.this$0.mNetworks.contains(Integer.valueOf(network.getNetId()))) {
                            this.this$0.mNetworks.add(Integer.valueOf(network.getNetId()));
                        }
                        this.this$0.mPrimaryNetworkId = network.getNetId();
                        WifiStatusTracker.m5406$$Nest$mupdateWifiInfo(this.this$0, mainOrUnderlyingWifiInfo);
                        this.this$0.updateStatusLabel();
                        Handler handler = this.this$0.mMainThreadHandler;
                        WifiStatusTracker$1$$ExternalSyntheticLambda0 wifiStatusTracker$1$$ExternalSyntheticLambda0 = new WifiStatusTracker$1$$ExternalSyntheticLambda0(0);
                        wifiStatusTracker$1$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        handler.post(wifiStatusTracker$1$$ExternalSyntheticLambda0);
                        break;
                    } else {
                        if (this.this$0.mNetworks.contains(Integer.valueOf(network.getNetId()))) {
                            this.this$0.mNetworks.remove(Integer.valueOf(network.getNetId()));
                        }
                        Log.d("WifiStatusTracker", "mNetworkCallback onCapabilitiesChanged return networkId:" + network.getNetId());
                        break;
                    }
                default:
                    boolean z = networkCapabilities.hasTransport(1) && networkCapabilities.getTransportInfo() != null && (networkCapabilities.getTransportInfo() instanceof WifiInfo);
                    if (z) {
                        this.this$0.mNetworkCallback.onCapabilitiesChanged(network, networkCapabilities);
                    }
                    if (WifiStatusTracker.DEBUG) {
                        Log.d("WifiStatusTracker", "mDefaultNetworkCallback onCapabilitiesChanged:" + network + "isWifi:" + z);
                    }
                    WifiStatusTracker wifiStatusTracker2 = this.this$0;
                    wifiStatusTracker2.mDefaultNetworkCapabilities = networkCapabilities;
                    wifiStatusTracker2.updateStatusLabel();
                    Handler handler2 = this.this$0.mMainThreadHandler;
                    WifiStatusTracker$2$$ExternalSyntheticLambda0 wifiStatusTracker$2$$ExternalSyntheticLambda0 = new WifiStatusTracker$2$$ExternalSyntheticLambda0(0);
                    wifiStatusTracker$2$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler2.post(wifiStatusTracker$2$$ExternalSyntheticLambda0);
                    break;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            switch (this.$r8$classId) {
                case 0:
                    String str = WifiStatusTracker.SSDF.format(Long.valueOf(System.currentTimeMillis())) + ",onLost: network=" + network;
                    WifiStatusTracker wifiStatusTracker = this.this$0;
                    String[] strArr = wifiStatusTracker.mHistory;
                    int i = wifiStatusTracker.mHistoryIndex;
                    strArr[i] = str;
                    wifiStatusTracker.mHistoryIndex = (i + 1) % 32;
                    StringBuilder sb = new StringBuilder("mNetworkCallback onLost network:");
                    sb.append(network.getNetId());
                    sb.append(" mPrimaryNetworkId:");
                    Fragment$5$$ExternalSyntheticOutline0.m(this.this$0.mPrimaryNetworkId, "WifiStatusTracker", sb);
                    if (this.this$0.mNetworks.contains(Integer.valueOf(network.getNetId()))) {
                        this.this$0.mNetworks.remove(Integer.valueOf(network.getNetId()));
                    }
                    int netId = network.getNetId();
                    WifiStatusTracker wifiStatusTracker2 = this.this$0;
                    if (netId == wifiStatusTracker2.mPrimaryNetworkId) {
                        WifiStatusTracker.m5406$$Nest$mupdateWifiInfo(wifiStatusTracker2, null);
                        this.this$0.updateStatusLabel();
                        Handler handler = this.this$0.mMainThreadHandler;
                        WifiStatusTracker$1$$ExternalSyntheticLambda0 wifiStatusTracker$1$$ExternalSyntheticLambda0 = new WifiStatusTracker$1$$ExternalSyntheticLambda0(1);
                        wifiStatusTracker$1$$ExternalSyntheticLambda0.f$0 = this;
                        VarHandle.storeStoreFence();
                        handler.post(wifiStatusTracker$1$$ExternalSyntheticLambda0);
                        break;
                    }
                    break;
                default:
                    if (WifiStatusTracker.DEBUG) {
                        Log.d("WifiStatusTracker", "mDefaultNetworkCallback onLost:" + network);
                    }
                    WifiStatusTracker wifiStatusTracker3 = this.this$0;
                    wifiStatusTracker3.mDefaultNetworkCapabilities = null;
                    wifiStatusTracker3.updateStatusLabel();
                    Handler handler2 = this.this$0.mMainThreadHandler;
                    WifiStatusTracker$2$$ExternalSyntheticLambda0 wifiStatusTracker$2$$ExternalSyntheticLambda0 = new WifiStatusTracker$2$$ExternalSyntheticLambda0(1);
                    wifiStatusTracker$2$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    handler2.post(wifiStatusTracker$2$$ExternalSyntheticLambda0);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.wifi.WifiStatusTracker$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 extends WifiNetworkScoreCache.CacheListener {
        public AnonymousClass3(Handler handler) {
            super(handler);
        }

        public final void networkCacheUpdated(List list) {
            WifiStatusTracker.this.updateStatusLabel();
            Handler handler = WifiStatusTracker.this.mMainThreadHandler;
            WifiStatusTracker$$ExternalSyntheticLambda0 wifiStatusTracker$$ExternalSyntheticLambda0 = new WifiStatusTracker$$ExternalSyntheticLambda0(1);
            wifiStatusTracker$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(wifiStatusTracker$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Outer {
    }

    /* renamed from: -$$Nest$mupdateWifiInfo, reason: not valid java name */
    public static void m5406$$Nest$mupdateWifiInfo(WifiStatusTracker wifiStatusTracker, WifiInfo wifiInfo) {
        wifiStatusTracker.updateWifiState();
        wifiStatusTracker.connected = wifiInfo != null;
        if (DEBUG) {
            ChildHelper$$ExternalSyntheticOutline0.m("WifiStatusTracker", new StringBuilder("updateWifiInfo connected:"), wifiStatusTracker.connected);
        }
        wifiStatusTracker.mWifiInfo = wifiInfo;
        String str = null;
        wifiStatusTracker.ssid = null;
        if (wifiInfo != null) {
            if (wifiInfo.isPasspointAp() || wifiStatusTracker.mWifiInfo.isOsuAp()) {
                wifiStatusTracker.ssid = wifiStatusTracker.mWifiInfo.getPasspointProviderFriendlyName();
            } else {
                String ssid = wifiStatusTracker.mWifiInfo.getSSID();
                if (ssid != null && !"<unknown ssid>".equals(ssid)) {
                    str = ssid;
                }
                wifiStatusTracker.ssid = str;
            }
            int rssi = wifiStatusTracker.mWifiInfo.getRssi();
            wifiStatusTracker.rssi = rssi;
            wifiStatusTracker.level = wifiStatusTracker.mWifiManager.calculateSignalLevel(rssi);
            wifiStatusTracker.maybeRequestNetworkScore();
            wifiStatusTracker.mWifiInfo.getWifiStandard();
            wifiStatusTracker.isCarrierMerged = wifiStatusTracker.mWifiInfo.isCarrierMerged();
            wifiStatusTracker.subId = wifiStatusTracker.mWifiInfo.getSubscriptionId();
            wifiStatusTracker.mWifiInfo.getWifiStandard();
            int rssi2 = wifiStatusTracker.mWifiInfo.getRssi();
            wifiStatusTracker.rssi = rssi2;
            wifiStatusTracker.level = wifiStatusTracker.mWifiManager.calculateSignalLevel(rssi2);
            wifiStatusTracker.maybeRequestNetworkScore();
        }
    }

    public final WifiInfo getMainOrUnderlyingWifiInfo(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return null;
        }
        WifiInfo mainWifiInfo = getMainWifiInfo(networkCapabilities);
        if (mainWifiInfo != null || !networkCapabilities.hasTransport(0)) {
            return mainWifiInfo;
        }
        List underlyingNetworks = networkCapabilities.getUnderlyingNetworks();
        if (underlyingNetworks == null) {
            return null;
        }
        Iterator it = underlyingNetworks.iterator();
        while (it.hasNext()) {
            WifiInfo mainWifiInfo2 = getMainWifiInfo(this.mConnectivityManager.getNetworkCapabilities((Network) it.next()));
            if (mainWifiInfo2 != null) {
                return mainWifiInfo2;
            }
        }
        return null;
    }

    public final WifiInfo getMainWifiInfo(NetworkCapabilities networkCapabilities) {
        if (networkCapabilities == null) {
            return null;
        }
        if (!networkCapabilities.hasTransport(1) && !networkCapabilities.hasTransport(0)) {
            return null;
        }
        TransportInfo transportInfo = networkCapabilities.getTransportInfo();
        if (transportInfo instanceof VcnTransportInfo) {
            return VcnUtils.getWifiInfoFromVcnCaps(this.mConnectivityManager, networkCapabilities);
        }
        if (transportInfo instanceof WifiInfo) {
            return (WifiInfo) transportInfo;
        }
        return null;
    }

    public Outer getOuter() {
        return this.mOuter;
    }

    public final void maybeRequestNetworkScore() {
        NetworkKey networkKeyCreateFromWifiInfo = NetworkKey.createFromWifiInfo(this.mWifiInfo);
        if (this.mWifiNetworkScoreCache.getScoredNetwork(networkKeyCreateFromWifiInfo) == null) {
            this.mNetworkScoreManager.requestScores(new NetworkKey[]{networkKeyCreateFromWifiInfo});
        }
    }

    public final void postResults() {
        this.mCallback.run();
    }

    public void setListening(boolean z) {
        AnonymousClass1 anonymousClass1 = this.mDefaultNetworkCallback;
        AnonymousClass1 anonymousClass12 = this.mNetworkCallback;
        Handler handler = this.mHandler;
        NetworkScoreManager networkScoreManager = this.mNetworkScoreManager;
        WifiNetworkScoreCache wifiNetworkScoreCache = this.mWifiNetworkScoreCache;
        if (z) {
            networkScoreManager.registerNetworkScoreCache(1, wifiNetworkScoreCache, 1);
            this.mWifiNetworkScoreCache.registerListener(this.mCacheListener);
            this.mConnectivityManager.registerNetworkCallback(this.mNetworkRequest, anonymousClass12, handler);
            this.mConnectivityManager.registerDefaultNetworkCallback(anonymousClass1, handler);
            return;
        }
        networkScoreManager.unregisterNetworkScoreCache(1, wifiNetworkScoreCache);
        this.mWifiNetworkScoreCache.unregisterListener();
        this.mConnectivityManager.unregisterNetworkCallback(anonymousClass12);
        this.mConnectivityManager.unregisterNetworkCallback(anonymousClass1);
    }

    public final void updateStatusLabel() {
        String speedLabel;
        NetworkCapabilities networkCapabilities;
        Outer outer = this.mOuter;
        if (this.mWifiManager == null) {
            return;
        }
        NetworkCapabilities networkCapabilities2 = this.mDefaultNetworkCapabilities;
        boolean z = networkCapabilities2 != null && (getMainOrUnderlyingWifiInfo(networkCapabilities2) != null || networkCapabilities2.hasTransport(1));
        this.isDefaultNetwork = z;
        NetworkCapabilities networkCapabilities3 = z ? this.mDefaultNetworkCapabilities : this.mConnectivityManager.getNetworkCapabilities(this.mWifiManager.getCurrentNetwork());
        outer.getClass();
        this.isCaptivePortal = false;
        if (networkCapabilities3 != null) {
            if (networkCapabilities3.hasCapability(17)) {
                this.statusLabel = this.mContext.getString(R.string.wifi_status_sign_in_required);
                this.isCaptivePortal = true;
                return;
            }
            if (!networkCapabilities3.hasCapability(16)) {
                Settings.Global.getString(this.mContext.getContentResolver(), "private_dns_mode");
                boolean zIsPrivateDnsBroken = networkCapabilities3.isPrivateDnsBroken();
                Context context = this.mContext;
                if (zIsPrivateDnsBroken) {
                    this.statusLabel = context.getString(R.string.private_dns_broken);
                    return;
                } else {
                    this.statusLabel = context.getString(R.string.wifi_status_no_internet);
                    return;
                }
            }
            if (!this.isDefaultNetwork && (networkCapabilities = this.mDefaultNetworkCapabilities) != null && networkCapabilities.hasTransport(0)) {
                this.statusLabel = this.mContext.getString(R.string.wifi_connected_low_quality);
                return;
            }
        }
        ScoredNetwork scoredNetwork = this.mWifiNetworkScoreCache.getScoredNetwork(NetworkKey.createFromWifiInfo(this.mWifiInfo));
        if (scoredNetwork == null) {
            speedLabel = null;
        } else {
            Context context2 = this.mContext;
            int i = this.rssi;
            int i2 = AccessPoint.$r8$clinit;
            int iCalculateBadge = scoredNetwork.calculateBadge(i);
            speedLabel = AccessPoint.getSpeedLabel(iCalculateBadge >= 5 ? iCalculateBadge < 7 ? 5 : iCalculateBadge < 15 ? 10 : iCalculateBadge < 25 ? 20 : 30 : 0, context2);
        }
        this.statusLabel = speedLabel;
    }

    public final void updateWifiState() {
        int wifiState = this.mWifiManager.getWifiState();
        this.state = wifiState;
        this.enabled = wifiState == 3;
    }
}
