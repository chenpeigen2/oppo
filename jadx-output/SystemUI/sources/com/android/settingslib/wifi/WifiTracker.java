package com.android.settingslib.wifi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkKey;
import android.net.NetworkRequest;
import android.net.NetworkScoreManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkScoreCache;
import android.net.wifi.hotspot2.OsuProvider;
import android.net.wifi.hotspot2.PasspointConfiguration;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.widget.Toast;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.lifecycle.LifecycleObserver;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class WifiTracker implements LifecycleObserver {
    static final long MAX_SCAN_RESULT_AGE_MILLIS = 15000;
    public static boolean sVerboseLogging;
    public final ConnectivityManager mConnectivityManager;
    public final Context mContext;
    public final IntentFilter mFilter;
    public WifiInfo mLastInfo;
    public NetworkInfo mLastNetworkInfo;
    public final WifiListenerExecutor mListener;
    public long mMaxSpeedLabelScoreCacheAge;
    public WifiTrackerNetworkCallback mNetworkCallback;
    public final NetworkRequest mNetworkRequest;
    public final NetworkScoreManager mNetworkScoreManager;
    public boolean mNetworkScoringUiEnabled;
    public boolean mRegistered;
    Scanner mScanner;
    public WifiNetworkScoreCache mScoreCache;
    public final WifiManager mWifiManager;
    Handler mWorkHandler;
    public final AtomicBoolean mConnected = new AtomicBoolean(false);
    public final Object mLock = new Object();
    public final List mInternalAccessPoints = new ArrayList();
    public final Set mRequestedScores = new ArraySet();
    public boolean mStaleScanResults = true;
    public boolean mLastScanSucceeded = true;
    public final HashMap mScanResultCache = new HashMap();
    final BroadcastReceiver mReceiver = new BroadcastReceiver() { // from class: com.android.settingslib.wifi.WifiTracker.2
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (!"android.net.wifi.WIFI_STATE_CHANGED".equals(action)) {
                if ("android.net.wifi.SCAN_RESULTS".equals(action)) {
                    WifiTracker wifiTracker = WifiTracker.this;
                    wifiTracker.mStaleScanResults = false;
                    wifiTracker.mLastScanSucceeded = intent.getBooleanExtra("resultsUpdated", true);
                    WifiTracker.this.fetchScansAndConfigsAndUpdateAccessPoints();
                    return;
                }
                if ("android.net.wifi.CONFIGURED_NETWORKS_CHANGE".equals(action) || "android.net.wifi.LINK_CONFIGURATION_CHANGED".equals(action)) {
                    WifiTracker.this.fetchScansAndConfigsAndUpdateAccessPoints();
                    return;
                }
                if ("android.net.wifi.STATE_CHANGE".equals(action)) {
                    WifiTracker.m5407$$Nest$mupdateNetworkInfo(WifiTracker.this, (NetworkInfo) intent.getParcelableExtra("networkInfo"));
                    WifiTracker.this.fetchScansAndConfigsAndUpdateAccessPoints();
                    return;
                } else {
                    if ("android.net.wifi.RSSI_CHANGED".equals(action)) {
                        WifiTracker.m5407$$Nest$mupdateNetworkInfo(WifiTracker.this, null);
                        return;
                    }
                    return;
                }
            }
            WifiTracker wifiTracker2 = WifiTracker.this;
            int intExtra = intent.getIntExtra("wifi_state", 4);
            if (WifiTracker.isVerboseLoggingEnabled()) {
                ExifInterface$$ExternalSyntheticOutline1.m(intExtra, "updateWifiState: ", "WifiTracker");
            }
            if (intExtra == 3) {
                synchronized (wifiTracker2.mLock) {
                    Scanner scanner = wifiTracker2.mScanner;
                    if (scanner != null) {
                        if (WifiTracker.isVerboseLoggingEnabled()) {
                            Log.d("WifiTracker", "Scanner resume");
                        }
                        if (!scanner.hasMessages(0)) {
                            scanner.sendEmptyMessage(0);
                        }
                    }
                }
            } else {
                wifiTracker2.clearAccessPointsAndConditionallyUpdate();
                wifiTracker2.mLastInfo = null;
                wifiTracker2.mLastNetworkInfo = null;
                synchronized (wifiTracker2.mLock) {
                    Scanner scanner2 = wifiTracker2.mScanner;
                    if (scanner2 != null) {
                        if (WifiTracker.isVerboseLoggingEnabled()) {
                            Log.d("WifiTracker", "Scanner pause");
                        }
                        scanner2.mRetry = 0;
                        scanner2.removeMessages(0);
                    }
                }
                wifiTracker2.mStaleScanResults = true;
            }
            wifiTracker2.mListener.onWifiStateChanged(intExtra);
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    class Scanner extends Handler {
        public int mRetry = 0;

        public Scanner() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            WifiTracker wifiTracker = WifiTracker.this;
            if (wifiTracker.mWifiManager.startScan()) {
                this.mRetry = 0;
            } else {
                int i = this.mRetry + 1;
                this.mRetry = i;
                if (i >= 3) {
                    this.mRetry = 0;
                    Context context = wifiTracker.mContext;
                    if (context != null) {
                        Toast.makeText(context, R.string.wifi_fail_to_scan, 1).show();
                        return;
                    }
                    return;
                }
            }
            sendEmptyMessageDelayed(0, 10000L);
        }

        public boolean isScanning() {
            return hasMessages(0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface WifiListener {
        void onAccessPointsChanged();

        void onConnectedChanged();

        void onWifiStateChanged(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class WifiListenerExecutor implements WifiListener {
        public WifiListener mDelegatee;
        public /* synthetic */ WifiTracker this$0;

        @Override // com.android.settingslib.wifi.WifiTracker.WifiListener
        public final void onAccessPointsChanged() {
            WifiListener wifiListener = this.mDelegatee;
            Objects.requireNonNull(wifiListener);
            WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 = new WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0(0);
            wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0.f$0 = wifiListener;
            VarHandle.storeStoreFence();
            runAndLog("Invoking onAccessPointsChanged callback", wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0);
        }

        @Override // com.android.settingslib.wifi.WifiTracker.WifiListener
        public final void onConnectedChanged() {
            WifiListener wifiListener = this.mDelegatee;
            Objects.requireNonNull(wifiListener);
            WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0 = new WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0(1);
            wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0.f$0 = wifiListener;
            VarHandle.storeStoreFence();
            runAndLog("Invoking onConnectedChanged callback", wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda0);
        }

        @Override // com.android.settingslib.wifi.WifiTracker.WifiListener
        public final void onWifiStateChanged(int i) {
            WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1 wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1 = new WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1();
            wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1.f$0 = this;
            wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            runAndLog(String.format("Invoking onWifiStateChanged callback with state %d", Integer.valueOf(i)), wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda1);
        }

        public final void runAndLog(String str, Runnable runnable) {
            WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda3 wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda3 = new WifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda3();
            wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda3.f$0 = this;
            wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda3.f$1 = str;
            wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda3.f$2 = runnable;
            VarHandle.storeStoreFence();
            ThreadUtils.postOnMainThread(wifiTracker$WifiListenerExecutor$$ExternalSyntheticLambda3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class WifiTrackerNetworkCallback extends ConnectivityManager.NetworkCallback {
        public WifiTrackerNetworkCallback() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            if (network.equals(WifiTracker.this.mWifiManager.getCurrentNetwork())) {
                WifiTracker.m5407$$Nest$mupdateNetworkInfo(WifiTracker.this, null);
            }
        }
    }

    /* renamed from: -$$Nest$mupdateNetworkInfo, reason: not valid java name */
    public static void m5407$$Nest$mupdateNetworkInfo(WifiTracker wifiTracker, NetworkInfo networkInfo) {
        WifiManager wifiManager = wifiTracker.mWifiManager;
        if (wifiManager == null || !wifiManager.isWifiEnabled()) {
            wifiTracker.clearAccessPointsAndConditionallyUpdate();
            return;
        }
        if (networkInfo != null) {
            wifiTracker.mLastNetworkInfo = networkInfo;
            if (Log.isLoggable("WifiTracker", 3)) {
                Log.d("WifiTracker", "mLastNetworkInfo set: " + wifiTracker.mLastNetworkInfo);
            }
            if (networkInfo.isConnected() != wifiTracker.mConnected.getAndSet(networkInfo.isConnected())) {
                wifiTracker.mListener.onConnectedChanged();
            }
        }
        wifiTracker.mLastInfo = wifiTracker.mWifiManager.getConnectionInfo();
        if (Log.isLoggable("WifiTracker", 3)) {
            Log.d("WifiTracker", "mLastInfo set as: " + wifiTracker.mLastInfo);
        }
        WifiInfo wifiInfo = wifiTracker.mLastInfo;
        WifiConfiguration wifiConfiguration = null;
        if (wifiInfo != null) {
            int networkId = wifiInfo.getNetworkId();
            List<WifiConfiguration> configuredNetworks = wifiTracker.mWifiManager.getConfiguredNetworks();
            if (configuredNetworks != null) {
                Iterator<WifiConfiguration> it = configuredNetworks.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    WifiConfiguration next = it.next();
                    if (wifiTracker.mLastInfo != null && networkId == next.networkId) {
                        wifiConfiguration = next;
                        break;
                    }
                }
            }
        }
        synchronized (wifiTracker.mLock) {
            try {
                boolean z = false;
                boolean z2 = false;
                for (int size = ((ArrayList) wifiTracker.mInternalAccessPoints).size() - 1; size >= 0; size--) {
                    AccessPoint accessPoint = (AccessPoint) ((ArrayList) wifiTracker.mInternalAccessPoints).get(size);
                    boolean zIsActive = accessPoint.isActive();
                    if (accessPoint.update(wifiConfiguration, wifiTracker.mLastInfo, wifiTracker.mLastNetworkInfo)) {
                        if (zIsActive != accessPoint.isActive()) {
                            z = true;
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                    }
                    if (accessPoint.update(wifiTracker.mScoreCache, wifiTracker.mNetworkScoringUiEnabled, wifiTracker.mMaxSpeedLabelScoreCacheAge)) {
                        z = true;
                        z2 = true;
                    }
                }
                if (z) {
                    Collections.sort(wifiTracker.mInternalAccessPoints);
                }
                if (z2 && !wifiTracker.mStaleScanResults) {
                    wifiTracker.mListener.onAccessPointsChanged();
                }
            } finally {
            }
        }
    }

    public WifiTracker(Context context, WifiListener wifiListener, WifiManager wifiManager, ConnectivityManager connectivityManager, NetworkScoreManager networkScoreManager, IntentFilter intentFilter) {
        boolean z = false;
        this.mContext = context;
        this.mWifiManager = wifiManager;
        WifiListenerExecutor wifiListenerExecutor = new WifiListenerExecutor();
        wifiListenerExecutor.this$0 = this;
        wifiListenerExecutor.mDelegatee = wifiListener;
        VarHandle.storeStoreFence();
        this.mListener = wifiListenerExecutor;
        this.mConnectivityManager = connectivityManager;
        if (wifiManager != null && wifiManager.isVerboseLoggingEnabled()) {
            z = true;
        }
        sVerboseLogging = z;
        this.mFilter = intentFilter;
        this.mNetworkRequest = new NetworkRequest.Builder().clearCapabilities().addCapability(15).addTransportType(1).build();
        this.mNetworkScoreManager = networkScoreManager;
        HandlerThread handlerThread = new HandlerThread("WifiTracker{" + Integer.toHexString(System.identityHashCode(this)) + "}", 10);
        handlerThread.start();
        setWorkThread(handlerThread);
    }

    public static AccessPoint getCachedByKey(String str, List list) {
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            AccessPoint accessPoint = (AccessPoint) listIterator.next();
            if (accessPoint.getKey().equals(str)) {
                listIterator.remove();
                return accessPoint;
            }
        }
        return null;
    }

    public static boolean isVerboseLoggingEnabled() {
        return sVerboseLogging;
    }

    public final void clearAccessPointsAndConditionallyUpdate() {
        synchronized (this.mLock) {
            try {
                if (!this.mInternalAccessPoints.isEmpty()) {
                    this.mInternalAccessPoints.clear();
                    if (!this.mStaleScanResults) {
                        this.mListener.onAccessPointsChanged();
                    }
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fetchScansAndConfigsAndUpdateAccessPoints() {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.wifi.WifiTracker.fetchScansAndConfigsAndUpdateAccessPoints():void");
    }

    public void forceUpdate() {
        this.mLastInfo = this.mWifiManager.getConnectionInfo();
        this.mLastNetworkInfo = this.mConnectivityManager.getNetworkInfo(this.mWifiManager.getCurrentNetwork());
        fetchScansAndConfigsAndUpdateAccessPoints();
    }

    public List<AccessPoint> getAccessPoints() {
        ArrayList arrayList;
        synchronized (this.mLock) {
            arrayList = new ArrayList(this.mInternalAccessPoints);
        }
        return arrayList;
    }

    public final AccessPoint getCachedOrCreate(List list, List list2) {
        Context context = this.mContext;
        ScanResult scanResult = (ScanResult) list.get(0);
        int i = AccessPoint.$r8$clinit;
        AccessPoint cachedByKey = getCachedByKey(AccessPoint.getKey(AccessPoint.getSecurity(context, scanResult), scanResult.SSID, scanResult.BSSID), list2);
        if (cachedByKey != null) {
            cachedByKey.setScanResults(list);
            return cachedByKey;
        }
        Context context2 = this.mContext;
        AccessPoint accessPoint = new AccessPoint();
        accessPoint.mLock = new Object();
        accessPoint.mScanResults = new ArraySet();
        accessPoint.mExtraScanResults = new ArraySet();
        accessPoint.mScoredNetworkCache = new HashMap();
        accessPoint.networkId = -1;
        accessPoint.pskType = 0;
        accessPoint.mEapType = 0;
        accessPoint.mRssi = Integer.MIN_VALUE;
        accessPoint.mSpeed = 0;
        accessPoint.mIsScoredNetworkMetered = false;
        accessPoint.mPasspointConfigurationVersion = 0;
        accessPoint.mIsPskSaeTransitionMode = false;
        accessPoint.mIsOweTransitionMode = false;
        accessPoint.mContext = context2;
        accessPoint.setScanResults(list);
        accessPoint.updateKey();
        VarHandle.storeStoreFence();
        return accessPoint;
    }

    public WifiManager getManager() {
        return this.mWifiManager;
    }

    public int getNumSavedNetworks() {
        Context context = this.mContext;
        WifiManager wifiManager = this.mWifiManager;
        ArrayList arrayList = new ArrayList();
        for (WifiConfiguration wifiConfiguration : wifiManager.getConfiguredNetworks()) {
            if (!wifiConfiguration.isPasspoint() && !wifiConfiguration.isEphemeral()) {
                arrayList.add(new AccessPoint(context, wifiConfiguration));
            }
        }
        try {
            List<PasspointConfiguration> passpointConfigurations = wifiManager.getPasspointConfigurations();
            if (passpointConfigurations != null) {
                Iterator<PasspointConfiguration> it = passpointConfigurations.iterator();
                while (it.hasNext()) {
                    arrayList.add(new AccessPoint(context, it.next()));
                }
            }
        } catch (UnsupportedOperationException unused) {
        }
        return arrayList.size();
    }

    public final void onStart() {
        forceUpdate();
        this.mNetworkScoreManager.registerNetworkScoreCache(1, this.mScoreCache, 2);
        this.mNetworkScoringUiEnabled = Settings.Global.getInt(this.mContext.getContentResolver(), "network_scoring_ui_enabled", 0) == 1;
        this.mMaxSpeedLabelScoreCacheAge = Settings.Global.getLong(this.mContext.getContentResolver(), "speed_label_cache_eviction_age_millis", 1200000L);
        synchronized (this.mLock) {
            try {
                if (this.mScanner == null) {
                    this.mScanner = new Scanner();
                }
                WifiManager wifiManager = this.mWifiManager;
                if (wifiManager != null && wifiManager.isWifiEnabled()) {
                    Scanner scanner = this.mScanner;
                    if (isVerboseLoggingEnabled()) {
                        scanner.getClass();
                        Log.d("WifiTracker", "Scanner resume");
                    }
                    if (!scanner.hasMessages(0)) {
                        scanner.sendEmptyMessage(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.mRegistered) {
            return;
        }
        this.mContext.registerReceiver(this.mReceiver, this.mFilter, null, this.mWorkHandler, 2);
        WifiTrackerNetworkCallback wifiTrackerNetworkCallback = new WifiTrackerNetworkCallback();
        this.mNetworkCallback = wifiTrackerNetworkCallback;
        this.mConnectivityManager.registerNetworkCallback(this.mNetworkRequest, wifiTrackerNetworkCallback, this.mWorkHandler);
        this.mRegistered = true;
    }

    public final void onStop() {
        if (this.mRegistered) {
            this.mContext.unregisterReceiver(this.mReceiver);
            this.mConnectivityManager.unregisterNetworkCallback(this.mNetworkCallback);
            this.mRegistered = false;
        }
        this.mNetworkScoreManager.unregisterNetworkScoreCache(1, this.mScoreCache);
        synchronized (this.mLock) {
            ((ArraySet) this.mRequestedScores).clear();
        }
        synchronized (this.mLock) {
            try {
                Scanner scanner = this.mScanner;
                if (scanner != null) {
                    if (isVerboseLoggingEnabled()) {
                        Log.d("WifiTracker", "Scanner pause");
                    }
                    scanner.mRetry = 0;
                    scanner.removeMessages(0);
                    this.mScanner = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mStaleScanResults = true;
        this.mWorkHandler.removeCallbacksAndMessages(null);
    }

    public final void requestScoresForNetworkKeys(Collection collection) {
        if (collection.isEmpty()) {
            return;
        }
        if (Log.isLoggable("WifiTracker", 3)) {
            Log.d("WifiTracker", "Requesting scores for Network Keys: " + collection);
        }
        this.mNetworkScoreManager.requestScores((NetworkKey[]) collection.toArray(new NetworkKey[((ArrayList) collection).size()]));
        synchronized (this.mLock) {
            ((ArraySet) this.mRequestedScores).addAll(collection);
        }
    }

    public void setWorkThread(HandlerThread handlerThread) {
        this.mWorkHandler = new Handler(handlerThread.getLooper());
        this.mScoreCache = new WifiNetworkScoreCache(this.mContext, new WifiNetworkScoreCache.CacheListener(this.mWorkHandler) { // from class: com.android.settingslib.wifi.WifiTracker.1
            public final void networkCacheUpdated(List list) {
                WifiTracker wifiTracker = WifiTracker.this;
                if (wifiTracker.mRegistered) {
                    synchronized (wifiTracker.mLock) {
                        boolean z = false;
                        for (int i = 0; i < ((ArrayList) wifiTracker.mInternalAccessPoints).size(); i++) {
                            try {
                                if (((AccessPoint) ((ArrayList) wifiTracker.mInternalAccessPoints).get(i)).update(wifiTracker.mScoreCache, wifiTracker.mNetworkScoringUiEnabled, wifiTracker.mMaxSpeedLabelScoreCacheAge)) {
                                    z = true;
                                }
                            } finally {
                            }
                        }
                        if (z) {
                            Collections.sort(wifiTracker.mInternalAccessPoints);
                            if (!wifiTracker.mStaleScanResults) {
                                wifiTracker.mListener.onAccessPointsChanged();
                            }
                        }
                    }
                }
            }
        });
    }

    public List<AccessPoint> updateOsuAccessPoints(Map<OsuProvider, List<ScanResult>> map, List<AccessPoint> list) {
        ArrayList arrayList = new ArrayList();
        Set setKeySet = this.mWifiManager.getMatchingPasspointConfigsForOsuProviders(map.keySet()).keySet();
        for (OsuProvider osuProvider : map.keySet()) {
            if (!setKeySet.contains(osuProvider)) {
                List<ScanResult> list2 = map.get(osuProvider);
                int i = AccessPoint.$r8$clinit;
                AccessPoint cachedByKey = getCachedByKey("OSU:" + osuProvider.getFriendlyName() + ',' + osuProvider.getServerUri(), list);
                if (cachedByKey == null) {
                    Context context = this.mContext;
                    cachedByKey = new AccessPoint();
                    cachedByKey.mLock = new Object();
                    cachedByKey.mScanResults = new ArraySet();
                    cachedByKey.mExtraScanResults = new ArraySet();
                    cachedByKey.mScoredNetworkCache = new HashMap();
                    cachedByKey.networkId = -1;
                    cachedByKey.pskType = 0;
                    cachedByKey.mEapType = 0;
                    cachedByKey.mRssi = Integer.MIN_VALUE;
                    cachedByKey.mSpeed = 0;
                    cachedByKey.mIsScoredNetworkMetered = false;
                    cachedByKey.mPasspointConfigurationVersion = 0;
                    cachedByKey.mIsPskSaeTransitionMode = false;
                    cachedByKey.mIsOweTransitionMode = false;
                    cachedByKey.mContext = context;
                    cachedByKey.mOsuProvider = osuProvider;
                    cachedByKey.setScanResults(list2);
                    cachedByKey.updateKey();
                    VarHandle.storeStoreFence();
                } else {
                    cachedByKey.setScanResults(list2);
                }
                arrayList.add(cachedByKey);
            }
        }
        return arrayList;
    }

    public List<AccessPoint> updatePasspointAccessPoints(List<Pair<WifiConfiguration, Map<Integer, List<ScanResult>>>> list, List<AccessPoint> list2) {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        for (Pair<WifiConfiguration, Map<Integer, List<ScanResult>>> pair : list) {
            WifiConfiguration wifiConfiguration = (WifiConfiguration) pair.first;
            if (arraySet.add(wifiConfiguration.FQDN)) {
                List list3 = (List) ((Map) pair.second).get(0);
                List list4 = (List) ((Map) pair.second).get(1);
                int i = AccessPoint.$r8$clinit;
                AccessPoint cachedByKey = getCachedByKey(wifiConfiguration.isPasspoint() ? FileProvider$$ExternalSyntheticOutline0.m("PASSPOINT:", wifiConfiguration.getKey()) : AccessPoint.getKey(AccessPoint.getSecurity(wifiConfiguration), AccessPoint.removeDoubleQuotes(wifiConfiguration.SSID), wifiConfiguration.BSSID), list2);
                if (cachedByKey == null) {
                    Context context = this.mContext;
                    cachedByKey = new AccessPoint();
                    cachedByKey.mLock = new Object();
                    cachedByKey.mScanResults = new ArraySet();
                    cachedByKey.mExtraScanResults = new ArraySet();
                    cachedByKey.mScoredNetworkCache = new HashMap();
                    cachedByKey.pskType = 0;
                    cachedByKey.mEapType = 0;
                    cachedByKey.mRssi = Integer.MIN_VALUE;
                    cachedByKey.mSpeed = 0;
                    cachedByKey.mIsScoredNetworkMetered = false;
                    cachedByKey.mPasspointConfigurationVersion = 0;
                    cachedByKey.mIsPskSaeTransitionMode = false;
                    cachedByKey.mIsOweTransitionMode = false;
                    cachedByKey.mContext = context;
                    cachedByKey.networkId = wifiConfiguration.networkId;
                    cachedByKey.mConfig = wifiConfiguration;
                    cachedByKey.mPasspointUniqueId = wifiConfiguration.getKey();
                    cachedByKey.mFqdn = wifiConfiguration.FQDN;
                    cachedByKey.setScanResultsPasspoint(list3, list4);
                    cachedByKey.updateKey();
                } else {
                    cachedByKey.update(wifiConfiguration);
                    cachedByKey.setScanResultsPasspoint(list3, list4);
                }
                arrayList.add(cachedByKey);
            }
        }
        return arrayList;
    }

    public final ArrayMap updateScanResultCache(List list) {
        List list2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ScanResult scanResult = (ScanResult) it.next();
            String str = scanResult.SSID;
            if (str != null && !str.isEmpty()) {
                this.mScanResultCache.put(scanResult.BSSID, scanResult);
            }
        }
        long j = this.mLastScanSucceeded ? MAX_SCAN_RESULT_AGE_MILLIS : 30000L;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it2 = this.mScanResultCache.values().iterator();
        while (it2.hasNext()) {
            if (jElapsedRealtime - (((ScanResult) it2.next()).timestamp / 1000) > j) {
                it2.remove();
            }
        }
        ArrayMap arrayMap = new ArrayMap();
        for (ScanResult scanResult2 : this.mScanResultCache.values()) {
            String str2 = scanResult2.SSID;
            if (str2 != null && str2.length() != 0 && !scanResult2.capabilities.contains("[IBSS]")) {
                Context context = this.mContext;
                int i = AccessPoint.$r8$clinit;
                String key = AccessPoint.getKey(AccessPoint.getSecurity(context, scanResult2), scanResult2.SSID, scanResult2.BSSID);
                if (arrayMap.containsKey(key)) {
                    list2 = (List) arrayMap.get(key);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayMap.put(key, arrayList);
                    list2 = arrayList;
                }
                list2.add(scanResult2);
            }
        }
        return arrayMap;
    }
}
