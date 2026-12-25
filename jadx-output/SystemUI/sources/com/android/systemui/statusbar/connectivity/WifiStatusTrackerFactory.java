package com.android.systemui.statusbar.connectivity;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.NetworkScoreManager;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkScoreCache;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.android.settingslib.wifi.WifiStatusTracker;
import com.android.settingslib.wifi.WifiStatusTracker.AnonymousClass3;
import java.lang.invoke.VarHandle;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WifiStatusTrackerFactory {
    private final ConnectivityManager mConnectivityManager;
    private final Context mContext;
    private final Handler mMainHandler;
    private final NetworkScoreManager mNetworkScoreManager;
    private final WifiManager mWifiManager;

    public WifiStatusTrackerFactory(Context context, WifiManager wifiManager, NetworkScoreManager networkScoreManager, ConnectivityManager connectivityManager, Handler handler) {
        this.mContext = context;
        this.mWifiManager = wifiManager;
        this.mNetworkScoreManager = networkScoreManager;
        this.mConnectivityManager = connectivityManager;
        this.mMainHandler = handler;
    }

    public final WifiStatusTracker createTracker(Runnable runnable, Handler handler) {
        Context context = this.mContext;
        WifiManager wifiManager = this.mWifiManager;
        NetworkScoreManager networkScoreManager = this.mNetworkScoreManager;
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        Handler handler2 = this.mMainHandler;
        WifiStatusTracker wifiStatusTracker = new WifiStatusTracker();
        wifiStatusTracker.mNetworks = new HashSet();
        wifiStatusTracker.mHistory = new String[32];
        wifiStatusTracker.mNetworkRequest = new NetworkRequest.Builder().clearCapabilities().addCapability(15).addTransportType(1).addTransportType(0).build();
        wifiStatusTracker.mNetworkCallback = new WifiStatusTracker.AnonymousClass1(wifiStatusTracker, 0);
        wifiStatusTracker.mDefaultNetworkCallback = new WifiStatusTracker.AnonymousClass1(wifiStatusTracker, 1);
        wifiStatusTracker.mDefaultNetworkCapabilities = null;
        wifiStatusTracker.mOuter = new WifiStatusTracker.Outer();
        wifiStatusTracker.mContext = context;
        wifiStatusTracker.mWifiManager = wifiManager;
        wifiStatusTracker.mWifiNetworkScoreCache = new WifiNetworkScoreCache(context);
        wifiStatusTracker.mNetworkScoreManager = networkScoreManager;
        wifiStatusTracker.mConnectivityManager = connectivityManager;
        wifiStatusTracker.mCallback = runnable;
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("WifiStatusTrackerHandler");
            handlerThread.start();
            wifiStatusTracker.mHandler = new Handler(handlerThread.getLooper());
        } else {
            wifiStatusTracker.mHandler = handler;
        }
        if (handler2 == null) {
            handler2 = new Handler(Looper.getMainLooper());
        }
        wifiStatusTracker.mMainThreadHandler = handler2;
        wifiStatusTracker.mCacheListener = wifiStatusTracker.new AnonymousClass3(wifiStatusTracker.mHandler);
        VarHandle.storeStoreFence();
        return wifiStatusTracker;
    }
}
