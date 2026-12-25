package com.android.wifitrackerlib;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityDiagnosticsManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.TransportInfo;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.net.wifi.hotspot2.OsuProvider;
import android.net.wifi.hotspot2.PasspointConfiguration;
import android.net.wifi.sharedconnectivity.app.HotspotNetwork;
import android.net.wifi.sharedconnectivity.app.HotspotNetworkConnectionStatus;
import android.net.wifi.sharedconnectivity.app.KnownNetwork;
import android.net.wifi.sharedconnectivity.app.SharedConnectivityManager;
import android.os.Handler;
import android.os.PowerManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.security.advancedprotection.AdvancedProtectionManager;
import android.telephony.SubscriptionManager;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import androidx.core.os.BuildCompat;
import androidx.core.util.Preconditions;
import androidx.lifecycle.Lifecycle;
import com.android.wifitrackerlib.BaseWifiTracker;
import com.android.wifitrackerlib.HotspotNetworkEntry;
import com.android.wifitrackerlib.StandardWifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class WifiPickerTracker extends BaseWifiTracker {
    public List mActiveWifiEntries;
    public WifiEntry mConnectedWifiEntry;
    public final List mHotspotNetworkDataCache;
    public final List mHotspotNetworkEntryCache;
    public final List mKnownNetworkDataCache;
    public final List mKnownNetworkEntryCache;
    public final WifiPickerTrackerCallback mListener;
    public volatile MergedCarrierEntry mMergedCarrierEntry;
    public final ArrayMap mNetworkRequestConfigCache;
    public NetworkRequestEntry mNetworkRequestEntry;
    public int mNumSavedNetworks;
    public final Map mOsuWifiEntryCache;
    public final Map mPasspointConfigCache;
    public final SparseArray mPasspointWifiConfigCache;
    public final Map mPasspointWifiEntryCache;
    public final Map mStandardWifiConfigCache;
    public final List mStandardWifiEntryCache;
    public final Map mSuggestedConfigCache;
    public final List mSuggestedWifiEntryCache;
    public List mWifiEntries;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface WifiPickerTrackerCallback {
        default void onScanRequested() {
        }

        void onWifiEntriesChanged();

        default void onWifiEntriesChanged(int i) {
            onWifiEntriesChanged();
        }

        void onWifiStateChanged();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.android.wifitrackerlib.BaseWifiTracker$1] */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.android.wifitrackerlib.BaseWifiTracker$2] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.android.wifitrackerlib.BaseWifiTracker$2] */
    /* JADX WARN: Type inference failed for: r3v7, types: [com.android.wifitrackerlib.BaseWifiTracker$4] */
    public WifiPickerTracker(WifiTrackerInjector wifiTrackerInjector, Lifecycle lifecycle, Context context, WifiManager wifiManager, ConnectivityManager connectivityManager, Handler handler, Handler handler2, Clock clock, long j, long j2, WifiPickerTrackerCallback wifiPickerTrackerCallback) {
        final int i = 0;
        this.mIsInitialized = false;
        this.mIsScanningDisabled = false;
        this.mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.wifitrackerlib.BaseWifiTracker.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                this.this$0.isVerboseLoggingEnabled();
                int i2 = 0;
                if ("android.net.wifi.WIFI_STATE_CHANGED".equals(action)) {
                    this.this$0.mInjector.mCachedWifiState = intent.getIntExtra("wifi_state", 1);
                    WifiPickerTracker wifiPickerTracker = this.this$0;
                    Scanner scanner = wifiPickerTracker.mScanner;
                    boolean z = wifiPickerTracker.mInjector.getCachedWifiState() == 3;
                    boolean z2 = scanner.mIsWifiEnabled;
                    scanner.mIsWifiEnabled = z;
                    if (scanner.mIsWifiEnabled != z2) {
                        if (scanner.mIsWifiEnabled) {
                            scanner.possiblyStartScanning();
                        } else {
                            Log.i(scanner.this$0.mTag, "Scanning stopped");
                            scanner.removeCallbacksAndMessages(null);
                        }
                    }
                    WifiPickerTracker wifiPickerTracker2 = this.this$0;
                    WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback2 = ((BaseWifiTracker) wifiPickerTracker2).mListener;
                    if (wifiPickerTrackerCallback2 != null) {
                        Handler handler3 = wifiPickerTracker2.mMainHandler;
                        BaseWifiTracker$$ExternalSyntheticLambda5 baseWifiTracker$$ExternalSyntheticLambda5 = new BaseWifiTracker$$ExternalSyntheticLambda5(i2);
                        baseWifiTracker$$ExternalSyntheticLambda5.f$0 = wifiPickerTrackerCallback2;
                        VarHandle.storeStoreFence();
                        handler3.post(baseWifiTracker$$ExternalSyntheticLambda5);
                    }
                    this.this$0.handleWifiStateChangedAction();
                    return;
                }
                if ("android.net.wifi.SCAN_RESULTS".equals(action)) {
                    WifiPickerTracker wifiPickerTracker3 = this.this$0;
                    boolean booleanExtra = intent.getBooleanExtra("resultsUpdated", true);
                    wifiPickerTracker3.conditionallyUpdateScanResults(booleanExtra, booleanExtra);
                    wifiPickerTracker3.updateWifiEntries(1);
                    return;
                }
                if ("android.net.wifi.CONFIGURED_NETWORKS_CHANGE".equals(action)) {
                    WifiPickerTracker wifiPickerTracker4 = this.this$0;
                    wifiPickerTracker4.updateWifiConfigurationsInternal();
                    wifiPickerTracker4.updatePasspointConfigurations(wifiPickerTracker4.mWifiManager.getPasspointConfigurations());
                    wifiPickerTracker4.conditionallyUpdateScanResults(false, false);
                    WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback3 = wifiPickerTracker4.mListener;
                    if (wifiPickerTrackerCallback3 != null) {
                        Handler handler4 = wifiPickerTracker4.mMainHandler;
                        WifiPickerTracker$$ExternalSyntheticLambda36 wifiPickerTracker$$ExternalSyntheticLambda36 = new WifiPickerTracker$$ExternalSyntheticLambda36();
                        wifiPickerTracker$$ExternalSyntheticLambda36.f$0 = wifiPickerTrackerCallback3;
                        VarHandle.storeStoreFence();
                        handler4.post(wifiPickerTracker$$ExternalSyntheticLambda36);
                    }
                    WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback4 = wifiPickerTracker4.mListener;
                    if (wifiPickerTrackerCallback4 != null) {
                        Handler handler5 = wifiPickerTracker4.mMainHandler;
                        WifiPickerTracker$$ExternalSyntheticLambda36 wifiPickerTracker$$ExternalSyntheticLambda362 = new WifiPickerTracker$$ExternalSyntheticLambda36();
                        wifiPickerTracker$$ExternalSyntheticLambda362.f$0 = wifiPickerTrackerCallback4;
                        VarHandle.storeStoreFence();
                        handler5.post(wifiPickerTracker$$ExternalSyntheticLambda362);
                    }
                    wifiPickerTracker4.updateWifiEntries(0);
                    return;
                }
                if ("android.net.wifi.STATE_CHANGE".equals(action)) {
                    WifiPickerTracker wifiPickerTracker5 = this.this$0;
                    WifiInfo connectionInfo = wifiPickerTracker5.mWifiManager.getConnectionInfo();
                    NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                    if (connectionInfo != null) {
                        wifiPickerTracker5.conditionallyCreateConnectedWifiEntry(connectionInfo);
                    }
                    Iterator<WifiEntry> it = wifiPickerTracker5.getAllWifiEntries().iterator();
                    while (it.hasNext()) {
                        it.next().onPrimaryWifiInfoChanged(connectionInfo, networkInfo);
                    }
                    wifiPickerTracker5.updateWifiEntries(0);
                    return;
                }
                if (!"android.net.wifi.RSSI_CHANGED".equals(action)) {
                    if ("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED".equals(action)) {
                        this.this$0.handleDefaultSubscriptionChanged(intent.getIntExtra("subscription", -1));
                    }
                } else {
                    WifiPickerTracker wifiPickerTracker6 = this.this$0;
                    WifiInfo connectionInfo2 = wifiPickerTracker6.mWifiManager.getConnectionInfo();
                    Iterator<WifiEntry> it2 = wifiPickerTracker6.getAllWifiEntries().iterator();
                    while (it2.hasNext()) {
                        it2.next().onPrimaryWifiInfoChanged(connectionInfo2, null);
                    }
                }
            }
        };
        BaseWifiTracker.WifiTrackerLifecycleObserver wifiTrackerLifecycleObserver = new BaseWifiTracker.WifiTrackerLifecycleObserver();
        wifiTrackerLifecycleObserver.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLifecycleObserver = wifiTrackerLifecycleObserver;
        this.mSharedConnectivityManager = null;
        final int i2 = 1;
        this.mNetworkRequest = new NetworkRequest.Builder().clearCapabilities().addCapability(15).addTransportType(1).build();
        this.mNetworkCallback = new ConnectivityManager.NetworkCallback(this) { // from class: com.android.wifitrackerlib.BaseWifiTracker.2
            public final /* synthetic */ WifiPickerTracker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                switch (i) {
                    case 0:
                        this.this$0.handleNetworkCapabilitiesChanged(network, networkCapabilities);
                        return;
                    default:
                        WifiPickerTracker wifiPickerTracker = this.this$0;
                        for (WifiEntry wifiEntry : wifiPickerTracker.getAllWifiEntries()) {
                            synchronized (wifiEntry) {
                                wifiEntry.mDefaultNetwork = network;
                                wifiEntry.mDefaultNetworkCapabilities = networkCapabilities;
                                wifiEntry.notifyOnUpdated();
                            }
                        }
                        wifiPickerTracker.notifyOnWifiEntriesChanged(0);
                        return;
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                switch (i) {
                    case 0:
                        Iterator<WifiEntry> it = this.this$0.getAllWifiEntries().iterator();
                        while (it.hasNext()) {
                            it.next().updateLinkProperties(network, linkProperties);
                        }
                        break;
                    default:
                        super.onLinkPropertiesChanged(network, linkProperties);
                        break;
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                switch (i) {
                    case 0:
                        WifiPickerTracker wifiPickerTracker = this.this$0;
                        Iterator<WifiEntry> it = wifiPickerTracker.getAllWifiEntries().iterator();
                        while (it.hasNext()) {
                            it.next().onNetworkLost(network);
                        }
                        NetworkRequestEntry networkRequestEntry = wifiPickerTracker.mNetworkRequestEntry;
                        if (networkRequestEntry != null && networkRequestEntry.getConnectedState() == 0) {
                            wifiPickerTracker.mNetworkRequestEntry = null;
                        }
                        wifiPickerTracker.updateWifiEntries(0);
                        return;
                    default:
                        WifiPickerTracker wifiPickerTracker2 = this.this$0;
                        for (WifiEntry wifiEntry : wifiPickerTracker2.getAllWifiEntries()) {
                            synchronized (wifiEntry) {
                                wifiEntry.mDefaultNetwork = null;
                                wifiEntry.mDefaultNetworkCapabilities = null;
                                wifiEntry.notifyOnUpdated();
                            }
                        }
                        wifiPickerTracker2.notifyOnWifiEntriesChanged(0);
                        return;
                }
            }
        };
        this.mDefaultNetworkCallback = new ConnectivityManager.NetworkCallback(this) { // from class: com.android.wifitrackerlib.BaseWifiTracker.2
            public final /* synthetic */ WifiPickerTracker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                switch (i2) {
                    case 0:
                        this.this$0.handleNetworkCapabilitiesChanged(network, networkCapabilities);
                        return;
                    default:
                        WifiPickerTracker wifiPickerTracker = this.this$0;
                        for (WifiEntry wifiEntry : wifiPickerTracker.getAllWifiEntries()) {
                            synchronized (wifiEntry) {
                                wifiEntry.mDefaultNetwork = network;
                                wifiEntry.mDefaultNetworkCapabilities = networkCapabilities;
                                wifiEntry.notifyOnUpdated();
                            }
                        }
                        wifiPickerTracker.notifyOnWifiEntriesChanged(0);
                        return;
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                switch (i2) {
                    case 0:
                        Iterator<WifiEntry> it = this.this$0.getAllWifiEntries().iterator();
                        while (it.hasNext()) {
                            it.next().updateLinkProperties(network, linkProperties);
                        }
                        break;
                    default:
                        super.onLinkPropertiesChanged(network, linkProperties);
                        break;
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                switch (i2) {
                    case 0:
                        WifiPickerTracker wifiPickerTracker = this.this$0;
                        Iterator<WifiEntry> it = wifiPickerTracker.getAllWifiEntries().iterator();
                        while (it.hasNext()) {
                            it.next().onNetworkLost(network);
                        }
                        NetworkRequestEntry networkRequestEntry = wifiPickerTracker.mNetworkRequestEntry;
                        if (networkRequestEntry != null && networkRequestEntry.getConnectedState() == 0) {
                            wifiPickerTracker.mNetworkRequestEntry = null;
                        }
                        wifiPickerTracker.updateWifiEntries(0);
                        return;
                    default:
                        WifiPickerTracker wifiPickerTracker2 = this.this$0;
                        for (WifiEntry wifiEntry : wifiPickerTracker2.getAllWifiEntries()) {
                            synchronized (wifiEntry) {
                                wifiEntry.mDefaultNetwork = null;
                                wifiEntry.mDefaultNetworkCapabilities = null;
                                wifiEntry.notifyOnUpdated();
                            }
                        }
                        wifiPickerTracker2.notifyOnWifiEntriesChanged(0);
                        return;
                }
            }
        };
        this.mConnectivityDiagnosticsCallback = new ConnectivityDiagnosticsManager.ConnectivityDiagnosticsCallback() { // from class: com.android.wifitrackerlib.BaseWifiTracker.4
            @Override // android.net.ConnectivityDiagnosticsManager.ConnectivityDiagnosticsCallback
            public final void onConnectivityReportAvailable(ConnectivityDiagnosticsManager.ConnectivityReport connectivityReport) {
                for (WifiEntry wifiEntry : this.this$0.getAllWifiEntries()) {
                    synchronized (wifiEntry) {
                        if (connectivityReport.getNetwork().equals(wifiEntry.mNetwork)) {
                            wifiEntry.mConnectivityReport = connectivityReport;
                            wifiEntry.notifyOnUpdated();
                        }
                    }
                }
            }
        };
        this.mSharedConnectivityCallback = null;
        this.mInjector = wifiTrackerInjector;
        BaseWifiTracker$$ExternalSyntheticLambda0 baseWifiTracker$$ExternalSyntheticLambda0 = new BaseWifiTracker$$ExternalSyntheticLambda0();
        baseWifiTracker$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mVerboseLoggingListener = baseWifiTracker$$ExternalSyntheticLambda0;
        this.mContext = context;
        this.mWifiManager = wifiManager;
        this.mConnectivityManager = connectivityManager;
        this.mConnectivityDiagnosticsManager = (ConnectivityDiagnosticsManager) context.getSystemService(ConnectivityDiagnosticsManager.class);
        this.mPowerManager = (PowerManager) context.getSystemService(PowerManager.class);
        BuildCompat buildCompat = BuildCompat.INSTANCE;
        this.mSharedConnectivityManager = (SharedConnectivityManager) context.getSystemService(SharedConnectivityManager.class);
        BaseWifiTracker.AnonymousClass5 anonymousClass5 = new BaseWifiTracker.AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSharedConnectivityCallback = anonymousClass5;
        wifiTrackerInjector.getClass();
        BaseWifiTracker.AnonymousClass6 anonymousClass6 = new BaseWifiTracker.AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWifiStateChangedListener = anonymousClass6;
        this.mMainHandler = handler;
        this.mWorkerHandler = handler2;
        this.mScanIntervalMillis = j2;
        super.mListener = wifiPickerTrackerCallback;
        this.mTag = "WifiPickerTracker";
        ScanResultUpdater scanResultUpdater = new ScanResultUpdater();
        scanResultUpdater.mScanResultsBySsidAndBssid = new ArrayMap();
        scanResultUpdater.mLock = new Object();
        scanResultUpdater.mMaxScanAgeMillis = j;
        scanResultUpdater.mClock = clock;
        VarHandle.storeStoreFence();
        this.mScanResultUpdater = scanResultUpdater;
        this.mScanner = new BaseWifiTracker.Scanner(this, handler2.getLooper());
        this.mLifecycle = new WeakReference(lifecycle);
        if (lifecycle != null) {
            BaseWifiTracker$$ExternalSyntheticLambda1 baseWifiTracker$$ExternalSyntheticLambda1 = new BaseWifiTracker$$ExternalSyntheticLambda1(0);
            baseWifiTracker$$ExternalSyntheticLambda1.f$0 = this;
            baseWifiTracker$$ExternalSyntheticLambda1.f$1 = lifecycle;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$$ExternalSyntheticLambda1);
        }
        this.mAapmManager = (AdvancedProtectionManager) context.getSystemService(AdvancedProtectionManager.class);
        BaseWifiTracker.AnonymousClass7 anonymousClass7 = new BaseWifiTracker.AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        this.mAapmCallback = anonymousClass7;
        this.mActiveWifiEntries = new ArrayList();
        this.mWifiEntries = new ArrayList();
        this.mStandardWifiConfigCache = new ArrayMap();
        this.mSuggestedConfigCache = new ArrayMap();
        this.mNetworkRequestConfigCache = new ArrayMap();
        this.mStandardWifiEntryCache = new ArrayList();
        this.mSuggestedWifiEntryCache = new ArrayList();
        this.mPasspointConfigCache = new ArrayMap();
        this.mPasspointWifiConfigCache = new SparseArray();
        this.mPasspointWifiEntryCache = new ArrayMap();
        this.mOsuWifiEntryCache = new ArrayMap();
        this.mKnownNetworkDataCache = new ArrayList();
        this.mKnownNetworkEntryCache = new ArrayList();
        this.mHotspotNetworkDataCache = new ArrayList();
        this.mHotspotNetworkEntryCache = new ArrayList();
        this.mListener = wifiPickerTrackerCallback;
    }

    public final void conditionallyCreateConnectedWifiEntry(WifiInfo wifiInfo) {
        WifiConfiguration wifiConfiguration;
        Handler handler = this.mMainHandler;
        WifiTrackerInjector wifiTrackerInjector = this.mInjector;
        if (wifiInfo != null && !wifiInfo.isPasspointAp() && !wifiInfo.isOsuAp()) {
            int networkId = wifiInfo.getNetworkId();
            Iterator it = ((ArrayMap) this.mStandardWifiConfigCache).values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                List list = (List) it.next();
                Stream map = list.stream().map(new WifiPickerTracker$$ExternalSyntheticLambda1(9));
                WifiPickerTracker$$ExternalSyntheticLambda10 wifiPickerTracker$$ExternalSyntheticLambda10 = new WifiPickerTracker$$ExternalSyntheticLambda10();
                wifiPickerTracker$$ExternalSyntheticLambda10.f$0 = networkId;
                VarHandle.storeStoreFence();
                if (map.filter(wifiPickerTracker$$ExternalSyntheticLambda10).count() != 0) {
                    WifiConfiguration wifiConfiguration2 = (WifiConfiguration) list.get(0);
                    StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey = new StandardWifiEntry.StandardWifiEntryKey(wifiConfiguration2, UserHandle.getUserHandleForUid(wifiConfiguration2.creatorUid).equals(UserHandle.of(ActivityManager.getCurrentUser())));
                    Iterator it2 = this.mStandardWifiEntryCache.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            this.mStandardWifiEntryCache.add(new StandardWifiEntry(this.mInjector, this.mMainHandler, standardWifiEntryKey, list, null, this.mWifiManager));
                            break;
                        } else if (standardWifiEntryKey.equals(((StandardWifiEntry) it2.next()).getStandardWifiEntryKey())) {
                            break;
                        }
                    }
                }
            }
        }
        if (wifiInfo != null && !wifiInfo.isPasspointAp() && !wifiInfo.isOsuAp()) {
            int networkId2 = wifiInfo.getNetworkId();
            Iterator it3 = ((ArrayMap) this.mSuggestedConfigCache).values().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                List list2 = (List) it3.next();
                if (!list2.isEmpty() && ((WifiConfiguration) list2.get(0)).networkId == networkId2) {
                    StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey2 = new StandardWifiEntry.StandardWifiEntryKey((WifiConfiguration) list2.get(0), false);
                    Iterator it4 = this.mSuggestedWifiEntryCache.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            this.mSuggestedWifiEntryCache.add(new StandardWifiEntry(this.mInjector, this.mMainHandler, standardWifiEntryKey2, list2, null, this.mWifiManager));
                            break;
                        } else if (standardWifiEntryKey2.equals(((StandardWifiEntry) it4.next()).getStandardWifiEntryKey())) {
                            break;
                        }
                    }
                }
            }
        }
        if (wifiInfo != null && wifiInfo.isPasspointAp() && (wifiConfiguration = (WifiConfiguration) this.mPasspointWifiConfigCache.get(wifiInfo.getNetworkId())) != null) {
            if (!((ArrayMap) this.mPasspointWifiEntryCache).containsKey(PasspointWifiEntry.uniqueIdToPasspointWifiEntryKey(wifiConfiguration.getKey()))) {
                PasspointConfiguration passpointConfiguration = (PasspointConfiguration) ((ArrayMap) this.mPasspointConfigCache).get(PasspointWifiEntry.uniqueIdToPasspointWifiEntryKey(wifiConfiguration.getKey()));
                PasspointWifiEntry passpointWifiEntry = passpointConfiguration != null ? new PasspointWifiEntry(wifiTrackerInjector, handler, passpointConfiguration, this.mWifiManager) : new PasspointWifiEntry(wifiTrackerInjector, handler, wifiConfiguration, this.mWifiManager);
                ((ArrayMap) this.mPasspointWifiEntryCache).put(passpointWifiEntry.getKey(), passpointWifiEntry);
            }
        }
        ArrayList arrayList = new ArrayList();
        if (wifiInfo != null) {
            int i = 0;
            while (true) {
                if (i >= this.mNetworkRequestConfigCache.size()) {
                    break;
                }
                List list3 = (List) this.mNetworkRequestConfigCache.valueAt(i);
                if (!list3.isEmpty() && ((WifiConfiguration) list3.get(0)).networkId == wifiInfo.getNetworkId()) {
                    arrayList.addAll(list3);
                    break;
                }
                i++;
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey3 = new StandardWifiEntry.StandardWifiEntryKey((WifiConfiguration) arrayList.get(0), false);
        NetworkRequestEntry networkRequestEntry = this.mNetworkRequestEntry;
        if (networkRequestEntry == null || !networkRequestEntry.getStandardWifiEntryKey().equals(standardWifiEntryKey3)) {
            NetworkRequestEntry networkRequestEntry2 = new NetworkRequestEntry(wifiTrackerInjector, handler, standardWifiEntryKey3, this.mWifiManager);
            this.mNetworkRequestEntry = networkRequestEntry2;
            networkRequestEntry2.updateConfig(arrayList);
            updateNetworkRequestEntryScans(this.mScanResultUpdater.getScanResults());
        }
    }

    public final void conditionallyUpdateScanResults(boolean z, boolean z2) {
        ScanResultUpdater scanResultUpdater = this.mScanResultUpdater;
        if (this.mWifiManager.getWifiState() == 1) {
            List list = Collections.EMPTY_LIST;
            updateStandardWifiEntryScans(list);
            updateSuggestedWifiEntryScans(list);
            updatePasspointWifiEntryScans(list);
            updateOsuWifiEntryScans(list);
            BuildCompat buildCompat = BuildCompat.INSTANCE;
            this.mKnownNetworkEntryCache.clear();
            this.mHotspotNetworkEntryCache.clear();
            updateNetworkRequestEntryScans(list);
            return;
        }
        scanResultUpdater.onScanResultsAvailable(z ? this.mWifiManager.getScanResults() : Collections.EMPTY_LIST, z2);
        List<ScanResult> scanResults = scanResultUpdater.getScanResults();
        updateStandardWifiEntryScans(scanResults);
        updateSuggestedWifiEntryScans(scanResults);
        updatePasspointWifiEntryScans(scanResults);
        updateOsuWifiEntryScans(scanResults);
        BuildCompat buildCompat2 = BuildCompat.INSTANCE;
        updateKnownNetworkEntryScans(scanResults);
        updateHotspotNetworkEntries();
        updateNetworkRequestEntryScans(scanResults);
    }

    public List<WifiEntry> getActiveWifiEntries() {
        return new ArrayList(this.mActiveWifiEntries);
    }

    @Override // com.android.wifitrackerlib.BaseWifiTracker
    public List<WifiEntry> getAllWifiEntries() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.mStandardWifiEntryCache);
        arrayList.addAll(this.mSuggestedWifiEntryCache);
        arrayList.addAll(((ArrayMap) this.mPasspointWifiEntryCache).values());
        arrayList.addAll(((ArrayMap) this.mOsuWifiEntryCache).values());
        arrayList.addAll(this.mKnownNetworkEntryCache);
        arrayList.addAll(this.mHotspotNetworkEntryCache);
        NetworkRequestEntry networkRequestEntry = this.mNetworkRequestEntry;
        if (networkRequestEntry != null) {
            arrayList.add(networkRequestEntry);
        }
        if (this.mMergedCarrierEntry != null) {
            arrayList.add(this.mMergedCarrierEntry);
        }
        return arrayList;
    }

    public WifiEntry getConnectedWifiEntry() {
        return this.mConnectedWifiEntry;
    }

    public List<WifiEntry> getContextualWifiEntries() {
        return Collections.EMPTY_LIST;
    }

    public MergedCarrierEntry getMergedCarrierEntry() {
        MergedCarrierEntry mergedCarrierEntry;
        int defaultDataSubscriptionId;
        if (this.mIsInitialized) {
            return this.mMergedCarrierEntry;
        }
        synchronized (this) {
            try {
                if (this.mMergedCarrierEntry == null && (defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId()) != -1) {
                    this.mMergedCarrierEntry = new MergedCarrierEntry(this.mInjector, this.mWorkerHandler, this.mWifiManager, defaultDataSubscriptionId);
                }
                mergedCarrierEntry = this.mMergedCarrierEntry;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mergedCarrierEntry;
    }

    public int getNumSavedNetworks() {
        return this.mNumSavedNetworks;
    }

    public int getNumSavedSubscriptions() {
        return ((ArrayMap) this.mPasspointConfigCache).size();
    }

    public List<WifiEntry> getWifiEntries() {
        return new ArrayList(this.mWifiEntries);
    }

    public final void handleDefaultSubscriptionChanged(int i) {
        synchronized (this) {
            MergedCarrierEntry mergedCarrierEntry = this.mMergedCarrierEntry;
            try {
                if (i == -1) {
                    if (mergedCarrierEntry == null) {
                        return;
                    } else {
                        this.mMergedCarrierEntry = null;
                    }
                } else {
                    if (mergedCarrierEntry != null && i == this.mMergedCarrierEntry.getSubscriptionId()) {
                        return;
                    }
                    this.mMergedCarrierEntry = new MergedCarrierEntry(this.mInjector, this.mWorkerHandler, this.mWifiManager, i);
                    Network currentNetwork = this.mWifiManager.getCurrentNetwork();
                    if (currentNetwork != null) {
                        NetworkCapabilities networkCapabilities = this.mConnectivityManager.getNetworkCapabilities(currentNetwork);
                        if (networkCapabilities != null) {
                            this.mMergedCarrierEntry.onNetworkCapabilitiesChanged(currentNetwork, new NetworkCapabilities.Builder(networkCapabilities).setTransportInfo(this.mWifiManager.getConnectionInfo()).build());
                        }
                        LinkProperties linkProperties = this.mConnectivityManager.getLinkProperties(currentNetwork);
                        if (linkProperties != null) {
                            this.mMergedCarrierEntry.updateLinkProperties(currentNetwork, linkProperties);
                        }
                    }
                }
                notifyOnWifiEntriesChanged(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleHotspotNetworkConnectionStatusChanged(HotspotNetworkConnectionStatus hotspotNetworkConnectionStatus) {
        Stream stream = this.mHotspotNetworkEntryCache.stream();
        WifiPickerTracker$$ExternalSyntheticLambda17 wifiPickerTracker$$ExternalSyntheticLambda17 = new WifiPickerTracker$$ExternalSyntheticLambda17(0);
        wifiPickerTracker$$ExternalSyntheticLambda17.f$0 = hotspotNetworkConnectionStatus;
        VarHandle.storeStoreFence();
        Stream streamFilter = stream.filter(wifiPickerTracker$$ExternalSyntheticLambda17);
        WifiPickerTracker$$ExternalSyntheticLambda16 wifiPickerTracker$$ExternalSyntheticLambda16 = new WifiPickerTracker$$ExternalSyntheticLambda16(1);
        wifiPickerTracker$$ExternalSyntheticLambda16.f$0 = hotspotNetworkConnectionStatus;
        VarHandle.storeStoreFence();
        streamFilter.forEach(wifiPickerTracker$$ExternalSyntheticLambda16);
    }

    public final void handleNetworkCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        if (this.mNetworkRequestConfigCache.size() + this.mPasspointWifiConfigCache.size() + ((ArrayMap) this.mSuggestedConfigCache).size() + ((ArrayMap) this.mStandardWifiConfigCache).size() == 0) {
            updateWifiConfigurationsInternal();
        }
        TransportInfo transportInfo = networkCapabilities.getTransportInfo();
        conditionallyCreateConnectedWifiEntry(transportInfo instanceof WifiInfo ? (WifiInfo) transportInfo : null);
        Iterator<WifiEntry> it = getAllWifiEntries().iterator();
        while (it.hasNext()) {
            it.next().onNetworkCapabilitiesChanged(network, networkCapabilities);
        }
        updateWifiEntries(0);
    }

    public final void handleWifiStateChangedAction() {
        int wifiState = getWifiState();
        if (wifiState != 1) {
            if (wifiState == 3) {
                initializeState();
                return;
            }
            return;
        }
        this.mStandardWifiEntryCache.clear();
        this.mSuggestedWifiEntryCache.clear();
        ((ArrayMap) this.mPasspointWifiEntryCache).clear();
        ((ArrayMap) this.mOsuWifiEntryCache).clear();
        this.mKnownNetworkEntryCache.clear();
        this.mHotspotNetworkEntryCache.clear();
        this.mNetworkRequestEntry = null;
        updateWifiEntries(0);
    }

    public final void initializeState() {
        Handler handler = this.mMainHandler;
        WifiPickerTrackerCallback wifiPickerTrackerCallback = this.mListener;
        updateWifiConfigurationsInternal();
        updatePasspointConfigurations(this.mWifiManager.getPasspointConfigurations());
        Iterator<WifiEntry> it = getAllWifiEntries().iterator();
        while (it.hasNext()) {
            it.next().clearConnectionInfo(false);
        }
        handleDefaultSubscriptionChanged(SubscriptionManager.getDefaultDataSubscriptionId());
        Network currentNetwork = this.mWifiManager.getCurrentNetwork();
        WifiInfo connectionInfo = this.mWifiManager.getConnectionInfo();
        if (currentNetwork != null && connectionInfo.getSupplicantState() == SupplicantState.COMPLETED) {
            NetworkCapabilities networkCapabilities = this.mConnectivityManager.getNetworkCapabilities(currentNetwork);
            if (networkCapabilities != null) {
                handleNetworkCapabilitiesChanged(currentNetwork, new NetworkCapabilities.Builder(networkCapabilities).setTransportInfo(connectionInfo).build());
            }
            LinkProperties linkProperties = this.mConnectivityManager.getLinkProperties(currentNetwork);
            if (linkProperties != null) {
                Iterator<WifiEntry> it2 = getAllWifiEntries().iterator();
                while (it2.hasNext()) {
                    it2.next().updateLinkProperties(currentNetwork, linkProperties);
                }
            }
        }
        conditionallyUpdateScanResults(true, true);
        if (wifiPickerTrackerCallback != null) {
            WifiPickerTracker$$ExternalSyntheticLambda36 wifiPickerTracker$$ExternalSyntheticLambda36 = new WifiPickerTracker$$ExternalSyntheticLambda36();
            wifiPickerTracker$$ExternalSyntheticLambda36.f$0 = wifiPickerTrackerCallback;
            VarHandle.storeStoreFence();
            handler.post(wifiPickerTracker$$ExternalSyntheticLambda36);
        }
        if (wifiPickerTrackerCallback != null) {
            WifiPickerTracker$$ExternalSyntheticLambda36 wifiPickerTracker$$ExternalSyntheticLambda362 = new WifiPickerTracker$$ExternalSyntheticLambda36();
            wifiPickerTracker$$ExternalSyntheticLambda362.f$0 = wifiPickerTrackerCallback;
            VarHandle.storeStoreFence();
            handler.post(wifiPickerTracker$$ExternalSyntheticLambda362);
        }
        updateWifiEntries(0);
    }

    public final void notifyOnWifiEntriesChanged(int i) {
        if (this.mListener != null) {
            Handler handler = this.mMainHandler;
            WifiPickerTracker$$ExternalSyntheticLambda19 wifiPickerTracker$$ExternalSyntheticLambda19 = new WifiPickerTracker$$ExternalSyntheticLambda19();
            wifiPickerTracker$$ExternalSyntheticLambda19.f$0 = this;
            wifiPickerTracker$$ExternalSyntheticLambda19.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(wifiPickerTracker$$ExternalSyntheticLambda19);
        }
    }

    public final void updateHotspotNetworkEntries() {
        NetworkCapabilities networkCapabilities;
        Map map = (Map) this.mHotspotNetworkDataCache.stream().collect(Collectors.toMap(new WifiPickerTracker$$ExternalSyntheticLambda1(4), new WifiPickerTracker$$ExternalSyntheticLambda1(5), new WifiPickerTracker$$ExternalSyntheticLambda4(1)));
        ArraySet arraySet = new ArraySet(map.keySet());
        List list = this.mHotspotNetworkEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda22 wifiPickerTracker$$ExternalSyntheticLambda22 = new WifiPickerTracker$$ExternalSyntheticLambda22(2);
        wifiPickerTracker$$ExternalSyntheticLambda22.f$0 = arraySet;
        VarHandle.storeStoreFence();
        ((ArrayList) list).removeIf(wifiPickerTracker$$ExternalSyntheticLambda22);
        List list2 = this.mHotspotNetworkEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda7 wifiPickerTracker$$ExternalSyntheticLambda7 = new WifiPickerTracker$$ExternalSyntheticLambda7(1);
        wifiPickerTracker$$ExternalSyntheticLambda7.f$0 = arraySet;
        wifiPickerTracker$$ExternalSyntheticLambda7.f$1 = map;
        VarHandle.storeStoreFence();
        ((ArrayList) list2).forEach(wifiPickerTracker$$ExternalSyntheticLambda7);
        Network network = null;
        NetworkCapabilities networkCapabilities2 = null;
        if (arraySet.isEmpty()) {
            networkCapabilities = null;
        } else {
            Network currentNetwork = this.mWifiManager.getCurrentNetwork();
            if (currentNetwork != null && (networkCapabilities2 = this.mConnectivityManager.getNetworkCapabilities(currentNetwork)) != null) {
                networkCapabilities2 = new NetworkCapabilities.Builder(networkCapabilities2).setTransportInfo(this.mWifiManager.getConnectionInfo()).build();
            }
            NetworkCapabilities networkCapabilities3 = networkCapabilities2;
            network = currentNetwork;
            networkCapabilities = networkCapabilities3;
        }
        Iterator it = arraySet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            WifiTrackerInjector wifiTrackerInjector = this.mInjector;
            Context context = this.mContext;
            Handler handler = this.mMainHandler;
            WifiManager wifiManager = this.mWifiManager;
            SharedConnectivityManager sharedConnectivityManager = this.mSharedConnectivityManager;
            HotspotNetwork hotspotNetwork = (HotspotNetwork) map.get(l);
            HotspotNetworkEntry hotspotNetworkEntry = new HotspotNetworkEntry(wifiTrackerInjector, handler, wifiManager);
            hotspotNetworkEntry.mLastStatus = 0;
            hotspotNetworkEntry.mConnectionError = false;
            hotspotNetworkEntry.mContext = context;
            hotspotNetworkEntry.mSharedConnectivityManager = sharedConnectivityManager;
            hotspotNetworkEntry.mHotspotNetworkData = hotspotNetwork;
            hotspotNetworkEntry.mKey = new HotspotNetworkEntry.HotspotNetworkEntryKey(hotspotNetwork);
            VarHandle.storeStoreFence();
            if (network != null && networkCapabilities != null) {
                hotspotNetworkEntry.onNetworkCapabilitiesChanged(network, networkCapabilities);
            }
            this.mHotspotNetworkEntryCache.add(hotspotNetworkEntry);
        }
    }

    public final void updateKnownNetworkEntryScans(List list) {
        NetworkCapabilities networkCapabilities;
        Preconditions.checkNotNull(list, "Scan Result list should not be null!");
        int i = 0;
        Map map = (Map) list.stream().filter(new WifiPickerTracker$$ExternalSyntheticLambda0(i)).collect(Collectors.groupingBy(new WifiPickerTracker$$ExternalSyntheticLambda1(0)));
        Map map2 = (Map) this.mKnownNetworkDataCache.stream().collect(Collectors.toMap(new WifiPickerTracker$$ExternalSyntheticLambda1(3), new WifiPickerTracker$$ExternalSyntheticLambda1(7), new WifiPickerTracker$$ExternalSyntheticLambda4(0)));
        List list2 = this.mKnownNetworkEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda5 wifiPickerTracker$$ExternalSyntheticLambda5 = new WifiPickerTracker$$ExternalSyntheticLambda5(0);
        wifiPickerTracker$$ExternalSyntheticLambda5.f$0 = map2;
        VarHandle.storeStoreFence();
        ((ArrayList) list2).removeIf(wifiPickerTracker$$ExternalSyntheticLambda5);
        Stream stream = map2.keySet().stream();
        Objects.requireNonNull(map);
        WifiPickerTracker$$ExternalSyntheticLambda5 wifiPickerTracker$$ExternalSyntheticLambda52 = new WifiPickerTracker$$ExternalSyntheticLambda5(1);
        wifiPickerTracker$$ExternalSyntheticLambda52.f$0 = map;
        VarHandle.storeStoreFence();
        Set<StandardWifiEntry.ScanResultKey> set = (Set) stream.filter(wifiPickerTracker$$ExternalSyntheticLambda52).collect(Collectors.toSet());
        List list3 = this.mKnownNetworkEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda7 wifiPickerTracker$$ExternalSyntheticLambda7 = new WifiPickerTracker$$ExternalSyntheticLambda7(i);
        wifiPickerTracker$$ExternalSyntheticLambda7.f$0 = set;
        wifiPickerTracker$$ExternalSyntheticLambda7.f$1 = map;
        VarHandle.storeStoreFence();
        ((ArrayList) list3).forEach(wifiPickerTracker$$ExternalSyntheticLambda7);
        Network network = null;
        NetworkCapabilities networkCapabilities2 = null;
        if (set.isEmpty()) {
            networkCapabilities = null;
        } else {
            Network currentNetwork = this.mWifiManager.getCurrentNetwork();
            if (currentNetwork != null && (networkCapabilities2 = this.mConnectivityManager.getNetworkCapabilities(currentNetwork)) != null) {
                networkCapabilities2 = new NetworkCapabilities.Builder(networkCapabilities2).setTransportInfo(this.mWifiManager.getConnectionInfo()).build();
            }
            NetworkCapabilities networkCapabilities3 = networkCapabilities2;
            network = currentNetwork;
            networkCapabilities = networkCapabilities3;
        }
        for (StandardWifiEntry.ScanResultKey scanResultKey : set) {
            StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey = new StandardWifiEntry.StandardWifiEntryKey(scanResultKey, false);
            WifiTrackerInjector wifiTrackerInjector = this.mInjector;
            Handler handler = this.mMainHandler;
            List list4 = (List) map.get(scanResultKey);
            WifiManager wifiManager = this.mWifiManager;
            SharedConnectivityManager sharedConnectivityManager = this.mSharedConnectivityManager;
            KnownNetwork knownNetwork = (KnownNetwork) map2.get(scanResultKey);
            KnownNetworkEntry knownNetworkEntry = new KnownNetworkEntry(wifiTrackerInjector, handler, standardWifiEntryKey, null, list4, wifiManager);
            knownNetworkEntry.mSharedConnectivityManager = sharedConnectivityManager;
            knownNetworkEntry.mKnownNetworkData = knownNetwork;
            VarHandle.storeStoreFence();
            if (network != null && networkCapabilities != null) {
                knownNetworkEntry.onNetworkCapabilitiesChanged(network, networkCapabilities);
            }
            this.mKnownNetworkEntryCache.add(knownNetworkEntry);
        }
        ((ArrayList) this.mKnownNetworkEntryCache).removeIf(new WifiPickerTracker$$ExternalSyntheticLambda0(12));
    }

    public final void updateNetworkRequestEntryScans(List list) {
        Preconditions.checkNotNull(list, "Scan Result list should not be null!");
        NetworkRequestEntry networkRequestEntry = this.mNetworkRequestEntry;
        if (networkRequestEntry == null) {
            return;
        }
        StandardWifiEntry.ScanResultKey scanResultKey = networkRequestEntry.getStandardWifiEntryKey().getScanResultKey();
        Stream stream = list.stream();
        WifiPickerTracker$$ExternalSyntheticLambda15 wifiPickerTracker$$ExternalSyntheticLambda15 = new WifiPickerTracker$$ExternalSyntheticLambda15(1);
        wifiPickerTracker$$ExternalSyntheticLambda15.f$0 = scanResultKey;
        VarHandle.storeStoreFence();
        this.mNetworkRequestEntry.updateScanResultInfo((List) stream.filter(wifiPickerTracker$$ExternalSyntheticLambda15).collect(Collectors.toList()));
    }

    public final void updateOsuWifiEntryScans(List list) {
        Preconditions.checkNotNull(list, "Scan Result list should not be null!");
        Map matchingOsuProviders = this.mWifiManager.getMatchingOsuProviders(list);
        Map matchingPasspointConfigsForOsuProviders = this.mWifiManager.getMatchingPasspointConfigsForOsuProviders(matchingOsuProviders.keySet());
        for (OsuWifiEntry osuWifiEntry : ((ArrayMap) this.mOsuWifiEntryCache).values()) {
            osuWifiEntry.updateScanResultInfo((List) matchingOsuProviders.remove(osuWifiEntry.getOsuProvider()));
        }
        for (OsuProvider osuProvider : matchingOsuProviders.keySet()) {
            WifiTrackerInjector wifiTrackerInjector = this.mInjector;
            OsuWifiEntry osuWifiEntry2 = new OsuWifiEntry(wifiTrackerInjector, this.mMainHandler, this.mWifiManager);
            osuWifiEntry2.mCurrentScanResults = new ArrayList();
            osuWifiEntry2.mIsAlreadyProvisioned = false;
            osuWifiEntry2.mHasAddConfigUserRestriction = false;
            Preconditions.checkNotNull(osuProvider, "Cannot construct with null osuProvider!");
            osuWifiEntry2.mOsuProvider = osuProvider;
            osuWifiEntry2.mKey = OsuWifiEntry.osuProviderToOsuWifiEntryKey(osuProvider);
            UserManager userManager = wifiTrackerInjector.getUserManager();
            BuildCompat buildCompat = BuildCompat.INSTANCE;
            if (userManager != null) {
                osuWifiEntry2.mHasAddConfigUserRestriction = userManager.hasUserRestriction("no_add_wifi_config");
            }
            VarHandle.storeStoreFence();
            osuWifiEntry2.updateScanResultInfo((List) matchingOsuProviders.get(osuProvider));
            ((ArrayMap) this.mOsuWifiEntryCache).put(OsuWifiEntry.osuProviderToOsuWifiEntryKey(osuProvider), osuWifiEntry2);
        }
        Collection collectionValues = ((ArrayMap) this.mOsuWifiEntryCache).values();
        WifiPickerTracker$$ExternalSyntheticLambda7 wifiPickerTracker$$ExternalSyntheticLambda7 = new WifiPickerTracker$$ExternalSyntheticLambda7(2);
        wifiPickerTracker$$ExternalSyntheticLambda7.f$0 = this;
        wifiPickerTracker$$ExternalSyntheticLambda7.f$1 = matchingPasspointConfigsForOsuProviders;
        VarHandle.storeStoreFence();
        collectionValues.forEach(wifiPickerTracker$$ExternalSyntheticLambda7);
        ((ArrayMap) this.mOsuWifiEntryCache).entrySet().removeIf(new WifiPickerTracker$$ExternalSyntheticLambda0(10));
    }

    public final void updatePasspointConfigurations(List list) {
        Preconditions.checkNotNull(list, "Config list should not be null!");
        ((ArrayMap) this.mPasspointConfigCache).clear();
        ((ArrayMap) this.mPasspointConfigCache).putAll((Map) list.stream().collect(Collectors.toMap(new WifiPickerTracker$$ExternalSyntheticLambda1(8), Function.identity())));
        Set setEntrySet = ((ArrayMap) this.mPasspointWifiEntryCache).entrySet();
        WifiPickerTracker$$ExternalSyntheticLambda13 wifiPickerTracker$$ExternalSyntheticLambda13 = new WifiPickerTracker$$ExternalSyntheticLambda13(2);
        wifiPickerTracker$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        setEntrySet.removeIf(wifiPickerTracker$$ExternalSyntheticLambda13);
    }

    public final void updatePasspointWifiEntryScans(List list) {
        Preconditions.checkNotNull(list, "Scan Result list should not be null!");
        TreeSet treeSet = new TreeSet();
        for (Pair pair : this.mWifiManager.getAllMatchingWifiConfigs(list)) {
            WifiConfiguration wifiConfiguration = (WifiConfiguration) pair.first;
            List list2 = (List) ((Map) pair.second).get(0);
            List list3 = (List) ((Map) pair.second).get(1);
            String strUniqueIdToPasspointWifiEntryKey = PasspointWifiEntry.uniqueIdToPasspointWifiEntryKey(wifiConfiguration.getKey());
            treeSet.add(strUniqueIdToPasspointWifiEntryKey);
            if (!((ArrayMap) this.mPasspointWifiEntryCache).containsKey(strUniqueIdToPasspointWifiEntryKey)) {
                if (wifiConfiguration.fromWifiNetworkSuggestion) {
                    ((ArrayMap) this.mPasspointWifiEntryCache).put(strUniqueIdToPasspointWifiEntryKey, new PasspointWifiEntry(this.mInjector, this.mMainHandler, wifiConfiguration, this.mWifiManager));
                } else if (((ArrayMap) this.mPasspointConfigCache).containsKey(strUniqueIdToPasspointWifiEntryKey)) {
                    ((ArrayMap) this.mPasspointWifiEntryCache).put(strUniqueIdToPasspointWifiEntryKey, new PasspointWifiEntry(this.mInjector, this.mMainHandler, (PasspointConfiguration) ((ArrayMap) this.mPasspointConfigCache).get(strUniqueIdToPasspointWifiEntryKey), this.mWifiManager));
                } else {
                    continue;
                }
            }
            PasspointWifiEntry passpointWifiEntry = (PasspointWifiEntry) ((ArrayMap) this.mPasspointWifiEntryCache).get(strUniqueIdToPasspointWifiEntryKey);
            synchronized (passpointWifiEntry) {
                try {
                    passpointWifiEntry.mWifiConfig = wifiConfiguration;
                    passpointWifiEntry.mCurrentHomeScanResults.clear();
                    passpointWifiEntry.mCurrentRoamingScanResults.clear();
                    if (list2 != null) {
                        passpointWifiEntry.mCurrentHomeScanResults.addAll(list2);
                    }
                    if (list3 != null) {
                        passpointWifiEntry.mCurrentRoamingScanResults.addAll(list3);
                    }
                    if (passpointWifiEntry.mWifiConfig != null) {
                        ArrayList arrayList = new ArrayList();
                        if (list2 != null && !list2.isEmpty()) {
                            arrayList.addAll(list2);
                        } else if (list3 != null && !list3.isEmpty()) {
                            arrayList.addAll(list3);
                        }
                        ScanResult bestScanResultByLevel = Utils.getBestScanResultByLevel(arrayList);
                        if (bestScanResultByLevel != null) {
                            passpointWifiEntry.mWifiConfig.SSID = "\"" + bestScanResultByLevel.SSID + "\"";
                        }
                        if (passpointWifiEntry.getConnectedState() == 0) {
                            passpointWifiEntry.mScanResultLevel = bestScanResultByLevel != null ? passpointWifiEntry.mWifiManager.calculateSignalLevel(bestScanResultByLevel.level) : -1;
                        }
                    } else {
                        passpointWifiEntry.mScanResultLevel = -1;
                    }
                    passpointWifiEntry.notifyOnUpdated();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set setEntrySet = ((ArrayMap) this.mPasspointWifiEntryCache).entrySet();
        WifiPickerTracker$$ExternalSyntheticLambda22 wifiPickerTracker$$ExternalSyntheticLambda22 = new WifiPickerTracker$$ExternalSyntheticLambda22(3);
        wifiPickerTracker$$ExternalSyntheticLambda22.f$0 = treeSet;
        VarHandle.storeStoreFence();
        setEntrySet.removeIf(wifiPickerTracker$$ExternalSyntheticLambda22);
    }

    public final void updateStandardWifiEntryScans(List list) {
        Preconditions.checkNotNull(list, "Scan Result list should not be null!");
        Map map = (Map) list.stream().filter(new WifiPickerTracker$$ExternalSyntheticLambda0(11)).collect(Collectors.groupingBy(new WifiPickerTracker$$ExternalSyntheticLambda1(0)));
        ArraySet arraySet = new ArraySet();
        ArraySet arraySet2 = new ArraySet(map.keySet());
        List list2 = this.mStandardWifiEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda47 wifiPickerTracker$$ExternalSyntheticLambda47 = new WifiPickerTracker$$ExternalSyntheticLambda47();
        wifiPickerTracker$$ExternalSyntheticLambda47.f$0 = arraySet;
        wifiPickerTracker$$ExternalSyntheticLambda47.f$1 = map;
        wifiPickerTracker$$ExternalSyntheticLambda47.f$2 = arraySet2;
        VarHandle.storeStoreFence();
        ((ArrayList) list2).removeIf(wifiPickerTracker$$ExternalSyntheticLambda47);
        for (StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey : ((ArrayMap) this.mStandardWifiConfigCache).keySet()) {
            if (!arraySet.contains(standardWifiEntryKey)) {
                StandardWifiEntry.ScanResultKey scanResultKey = standardWifiEntryKey.getScanResultKey();
                if (map.containsKey(scanResultKey)) {
                    StandardWifiEntry standardWifiEntry = new StandardWifiEntry(this.mInjector, this.mMainHandler, standardWifiEntryKey, (List) ((ArrayMap) this.mStandardWifiConfigCache).get(standardWifiEntryKey), (List) map.get(scanResultKey), this.mWifiManager);
                    if (standardWifiEntry.getLevel() != -1) {
                        this.mStandardWifiEntryCache.add(standardWifiEntry);
                        arraySet2.remove(standardWifiEntryKey.getScanResultKey());
                    }
                }
            }
        }
        Iterator it = arraySet2.iterator();
        while (it.hasNext()) {
            StandardWifiEntry.ScanResultKey scanResultKey2 = (StandardWifiEntry.ScanResultKey) it.next();
            this.mStandardWifiEntryCache.add(new StandardWifiEntry(this.mInjector, this.mMainHandler, new StandardWifiEntry.StandardWifiEntryKey(scanResultKey2, true), null, (List) map.get(scanResultKey2), this.mWifiManager));
        }
    }

    public final void updateSuggestedWifiEntryScans(List list) {
        Preconditions.checkNotNull(list, "Scan Result list should not be null!");
        Set set = (Set) this.mWifiManager.getWifiConfigForMatchedNetworkSuggestionsSharedWithUser(list).stream().map(new WifiPickerTracker$$ExternalSyntheticLambda1(6)).collect(Collectors.toSet());
        Map map = (Map) list.stream().filter(new WifiPickerTracker$$ExternalSyntheticLambda0(8)).collect(Collectors.groupingBy(new WifiPickerTracker$$ExternalSyntheticLambda1(0)));
        ArraySet arraySet = new ArraySet();
        List list2 = this.mSuggestedWifiEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda39 wifiPickerTracker$$ExternalSyntheticLambda39 = new WifiPickerTracker$$ExternalSyntheticLambda39();
        wifiPickerTracker$$ExternalSyntheticLambda39.f$0 = arraySet;
        wifiPickerTracker$$ExternalSyntheticLambda39.f$1 = map;
        wifiPickerTracker$$ExternalSyntheticLambda39.f$2 = set;
        VarHandle.storeStoreFence();
        ((ArrayList) list2).forEach(wifiPickerTracker$$ExternalSyntheticLambda39);
        for (StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey : ((ArrayMap) this.mSuggestedConfigCache).keySet()) {
            StandardWifiEntry.ScanResultKey scanResultKey = standardWifiEntryKey.getScanResultKey();
            if (!arraySet.contains(standardWifiEntryKey) && map.containsKey(scanResultKey)) {
                StandardWifiEntry standardWifiEntry = new StandardWifiEntry(this.mInjector, this.mMainHandler, standardWifiEntryKey, (List) ((ArrayMap) this.mSuggestedConfigCache).get(standardWifiEntryKey), (List) map.get(scanResultKey), this.mWifiManager);
                standardWifiEntry.setUserShareable(set.contains(standardWifiEntryKey));
                this.mSuggestedWifiEntryCache.add(standardWifiEntry);
            }
        }
        ((ArrayList) this.mSuggestedWifiEntryCache).removeIf(new WifiPickerTracker$$ExternalSyntheticLambda0(9));
    }

    public final void updateWifiConfigurations(List list) {
        int i;
        Preconditions.checkNotNull(list, "Config list should not be null!");
        ((ArrayMap) this.mStandardWifiConfigCache).clear();
        ((ArrayMap) this.mSuggestedConfigCache).clear();
        this.mNetworkRequestConfigCache.clear();
        Iterator it = list.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            WifiConfiguration wifiConfiguration = (WifiConfiguration) it.next();
            if (!wifiConfiguration.carrierMerged) {
                if (wifiConfiguration.isPasspoint()) {
                    this.mPasspointWifiConfigCache.put(wifiConfiguration.networkId, wifiConfiguration);
                } else if (wifiConfiguration.fromWifiNetworkSuggestion) {
                    StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey = new StandardWifiEntry.StandardWifiEntryKey(wifiConfiguration, false);
                    if (!((ArrayMap) this.mSuggestedConfigCache).containsKey(standardWifiEntryKey)) {
                        ((ArrayMap) this.mSuggestedConfigCache).put(standardWifiEntryKey, new ArrayList());
                    }
                    ((List) ((ArrayMap) this.mSuggestedConfigCache).get(standardWifiEntryKey)).add(wifiConfiguration);
                } else if (wifiConfiguration.fromWifiNetworkSpecifier) {
                    StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey2 = new StandardWifiEntry.StandardWifiEntryKey(wifiConfiguration, false);
                    if (!this.mNetworkRequestConfigCache.containsKey(standardWifiEntryKey2)) {
                        this.mNetworkRequestConfigCache.put(standardWifiEntryKey2, new ArrayList());
                    }
                    ((List) this.mNetworkRequestConfigCache.get(standardWifiEntryKey2)).add(wifiConfiguration);
                } else {
                    StandardWifiEntry.StandardWifiEntryKey standardWifiEntryKey3 = new StandardWifiEntry.StandardWifiEntryKey(wifiConfiguration, UserHandle.getUserHandleForUid(wifiConfiguration.creatorUid).equals(UserHandle.of(ActivityManager.getCurrentUser())));
                    if (!((ArrayMap) this.mStandardWifiConfigCache).containsKey(standardWifiEntryKey3)) {
                        ((ArrayMap) this.mStandardWifiConfigCache).put(standardWifiEntryKey3, new ArrayList());
                    }
                    ((List) ((ArrayMap) this.mStandardWifiConfigCache).get(standardWifiEntryKey3)).add(wifiConfiguration);
                }
            }
        }
        int i2 = 1;
        this.mNumSavedNetworks = (int) ((ArrayMap) this.mStandardWifiConfigCache).values().stream().flatMap(new StandardWifiEntry$$ExternalSyntheticLambda0()).filter(new WifiPickerTracker$$ExternalSyntheticLambda0(i2)).map(new WifiPickerTracker$$ExternalSyntheticLambda1(1)).distinct().count();
        List list2 = this.mStandardWifiEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda13 wifiPickerTracker$$ExternalSyntheticLambda13 = new WifiPickerTracker$$ExternalSyntheticLambda13(i);
        wifiPickerTracker$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        ((ArrayList) list2).removeIf(wifiPickerTracker$$ExternalSyntheticLambda13);
        List list3 = this.mSuggestedWifiEntryCache;
        WifiPickerTracker$$ExternalSyntheticLambda13 wifiPickerTracker$$ExternalSyntheticLambda132 = new WifiPickerTracker$$ExternalSyntheticLambda13(i2);
        wifiPickerTracker$$ExternalSyntheticLambda132.f$0 = this;
        VarHandle.storeStoreFence();
        ((ArrayList) list3).removeIf(wifiPickerTracker$$ExternalSyntheticLambda132);
        NetworkRequestEntry networkRequestEntry = this.mNetworkRequestEntry;
        if (networkRequestEntry != null) {
            networkRequestEntry.updateConfig((List) this.mNetworkRequestConfigCache.get(networkRequestEntry.getStandardWifiEntryKey()));
        }
    }

    public final void updateWifiConfigurationsInternal() {
        int iCheckSelfPermission = this.mContext.checkSelfPermission("android.permission.READ_WIFI_CREDENTIAL");
        WifiManager wifiManager = this.mWifiManager;
        if (iCheckSelfPermission == 0) {
            updateWifiConfigurations(wifiManager.getPrivilegedConfiguredNetworks());
        } else {
            updateWifiConfigurations(wifiManager.getConfiguredNetworks());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x02b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateWifiEntries(int r15) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wifitrackerlib.WifiPickerTracker.updateWifiEntries(int):void");
    }
}
