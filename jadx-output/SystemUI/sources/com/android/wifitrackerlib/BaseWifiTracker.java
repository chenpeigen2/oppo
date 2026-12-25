package com.android.wifitrackerlib;

import android.app.ActivityManager;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityDiagnosticsManager;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.wifi.ScanResult;
import android.net.wifi.SupplicantState;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiScanner;
import android.net.wifi.sharedconnectivity.app.HotspotNetworkConnectionStatus;
import android.net.wifi.sharedconnectivity.app.KnownNetworkConnectionStatus;
import android.net.wifi.sharedconnectivity.app.SharedConnectivityClientCallback;
import android.net.wifi.sharedconnectivity.app.SharedConnectivityManager;
import android.net.wifi.sharedconnectivity.app.SharedConnectivitySettingsState;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.security.advancedprotection.AdvancedProtectionManager;
import android.util.Log;
import androidx.core.os.BuildCompat;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.android.wifitrackerlib.StandardWifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class BaseWifiTracker {
    public AnonymousClass7 mAapmCallback;
    public AdvancedProtectionManager mAapmManager;
    public AnonymousClass1 mBroadcastReceiver;
    public AnonymousClass4 mConnectivityDiagnosticsCallback;
    public ConnectivityDiagnosticsManager mConnectivityDiagnosticsManager;
    public ConnectivityManager mConnectivityManager;
    public Context mContext;
    public AnonymousClass2 mDefaultNetworkCallback;
    public WifiTrackerInjector mInjector;
    public volatile boolean mIsInitialized;
    public volatile boolean mIsScanningDisabled;
    public WeakReference mLifecycle;
    public WifiTrackerLifecycleObserver mLifecycleObserver;
    public WifiPickerTracker.WifiPickerTrackerCallback mListener;
    public Handler mMainHandler;
    public AnonymousClass2 mNetworkCallback;
    public NetworkRequest mNetworkRequest;
    public PowerManager mPowerManager;
    public long mScanIntervalMillis;
    public ScanResultUpdater mScanResultUpdater;
    public Scanner mScanner;
    public AnonymousClass5 mSharedConnectivityCallback;
    public SharedConnectivityManager mSharedConnectivityManager;
    public String mTag;
    public BaseWifiTracker$$ExternalSyntheticLambda0 mVerboseLoggingListener;
    public WifiManager mWifiManager;
    public AnonymousClass6 mWifiStateChangedListener;
    public Handler mWorkerHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wifitrackerlib.BaseWifiTracker$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass5 implements SharedConnectivityClientCallback {
        public /* synthetic */ WifiPickerTracker this$0;

        public final void onHotspotNetworkConnectionStatusChanged(HotspotNetworkConnectionStatus hotspotNetworkConnectionStatus) {
            this.this$0.handleHotspotNetworkConnectionStatusChanged(hotspotNetworkConnectionStatus);
        }

        public final void onHotspotNetworksUpdated(List list) {
            WifiPickerTracker wifiPickerTracker = this.this$0;
            wifiPickerTracker.mHotspotNetworkDataCache.clear();
            wifiPickerTracker.mHotspotNetworkDataCache.addAll(list);
            wifiPickerTracker.updateHotspotNetworkEntries();
            wifiPickerTracker.updateWifiEntries(0);
        }

        public final void onKnownNetworkConnectionStatusChanged(KnownNetworkConnectionStatus knownNetworkConnectionStatus) {
            WifiPickerTracker wifiPickerTracker = this.this$0;
            StandardWifiEntry.ScanResultKey scanResultKey = new StandardWifiEntry.ScanResultKey(knownNetworkConnectionStatus.getKnownNetwork().getSsid(), new ArrayList(knownNetworkConnectionStatus.getKnownNetwork().getSecurityTypes()));
            Stream stream = wifiPickerTracker.mKnownNetworkEntryCache.stream();
            WifiPickerTracker$$ExternalSyntheticLambda15 wifiPickerTracker$$ExternalSyntheticLambda15 = new WifiPickerTracker$$ExternalSyntheticLambda15(0);
            wifiPickerTracker$$ExternalSyntheticLambda15.f$0 = scanResultKey;
            VarHandle.storeStoreFence();
            Stream streamFilter = stream.filter(wifiPickerTracker$$ExternalSyntheticLambda15);
            WifiPickerTracker$$ExternalSyntheticLambda16 wifiPickerTracker$$ExternalSyntheticLambda16 = new WifiPickerTracker$$ExternalSyntheticLambda16(0);
            wifiPickerTracker$$ExternalSyntheticLambda16.f$0 = knownNetworkConnectionStatus;
            VarHandle.storeStoreFence();
            streamFilter.forEach(wifiPickerTracker$$ExternalSyntheticLambda16);
        }

        public final void onKnownNetworksUpdated(List list) {
            WifiPickerTracker wifiPickerTracker = this.this$0;
            wifiPickerTracker.mKnownNetworkDataCache.clear();
            wifiPickerTracker.mKnownNetworkDataCache.addAll(list);
            wifiPickerTracker.updateKnownNetworkEntryScans(wifiPickerTracker.mScanResultUpdater.getScanResults());
            wifiPickerTracker.updateWifiEntries(0);
        }

        public final void onRegisterCallbackFailed(Exception exc) {
        }

        public final void onServiceConnected() {
            HotspotNetworkConnectionStatus hotspotNetworkConnectionStatus;
            List hotspotNetworks;
            List knownNetworks;
            WifiPickerTracker wifiPickerTracker = this.this$0;
            wifiPickerTracker.mKnownNetworkDataCache.clear();
            SharedConnectivityManager sharedConnectivityManager = wifiPickerTracker.mSharedConnectivityManager;
            if (sharedConnectivityManager != null && (knownNetworks = sharedConnectivityManager.getKnownNetworks()) != null) {
                wifiPickerTracker.mKnownNetworkDataCache.addAll(knownNetworks);
            }
            wifiPickerTracker.mHotspotNetworkDataCache.clear();
            SharedConnectivityManager sharedConnectivityManager2 = wifiPickerTracker.mSharedConnectivityManager;
            if (sharedConnectivityManager2 != null && (hotspotNetworks = sharedConnectivityManager2.getHotspotNetworks()) != null) {
                wifiPickerTracker.mHotspotNetworkDataCache.addAll(hotspotNetworks);
            }
            wifiPickerTracker.updateKnownNetworkEntryScans(wifiPickerTracker.mScanResultUpdater.getScanResults());
            wifiPickerTracker.updateHotspotNetworkEntries();
            SharedConnectivityManager sharedConnectivityManager3 = wifiPickerTracker.mSharedConnectivityManager;
            if (sharedConnectivityManager3 != null && (hotspotNetworkConnectionStatus = sharedConnectivityManager3.getHotspotNetworkConnectionStatus()) != null) {
                wifiPickerTracker.handleHotspotNetworkConnectionStatusChanged(hotspotNetworkConnectionStatus);
            }
            wifiPickerTracker.updateWifiEntries(0);
        }

        public final void onServiceDisconnected() {
            WifiPickerTracker wifiPickerTracker = this.this$0;
            wifiPickerTracker.mKnownNetworkDataCache.clear();
            wifiPickerTracker.mHotspotNetworkDataCache.clear();
            wifiPickerTracker.mKnownNetworkEntryCache.clear();
            wifiPickerTracker.mHotspotNetworkEntryCache.clear();
            wifiPickerTracker.updateWifiEntries(0);
        }

        public final void onSharedConnectivitySettingsChanged(SharedConnectivitySettingsState sharedConnectivitySettingsState) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wifitrackerlib.BaseWifiTracker$6, reason: invalid class name */
    public final class AnonymousClass6 implements WifiManager.WifiStateChangedListener {
        public /* synthetic */ WifiPickerTracker this$0;

        public final void onWifiStateChanged() {
            WifiPickerTracker wifiPickerTracker = this.this$0;
            wifiPickerTracker.mInjector.mCachedWifiState = wifiPickerTracker.mWifiManager.getWifiState();
            WifiPickerTracker wifiPickerTracker2 = this.this$0;
            Scanner scanner = wifiPickerTracker2.mScanner;
            int i = 0;
            boolean z = wifiPickerTracker2.mInjector.getCachedWifiState() == 3;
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
            WifiPickerTracker wifiPickerTracker3 = this.this$0;
            WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback = ((BaseWifiTracker) wifiPickerTracker3).mListener;
            if (wifiPickerTrackerCallback != null) {
                Handler handler = wifiPickerTracker3.mMainHandler;
                BaseWifiTracker$$ExternalSyntheticLambda5 baseWifiTracker$$ExternalSyntheticLambda5 = new BaseWifiTracker$$ExternalSyntheticLambda5(i);
                baseWifiTracker$$ExternalSyntheticLambda5.f$0 = wifiPickerTrackerCallback;
                VarHandle.storeStoreFence();
                handler.post(baseWifiTracker$$ExternalSyntheticLambda5);
            }
            this.this$0.handleWifiStateChangedAction();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wifitrackerlib.BaseWifiTracker$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass7 implements AdvancedProtectionManager.Callback {
        public /* synthetic */ WifiPickerTracker this$0;

        public final void onAdvancedProtectionChanged(boolean z) {
            Handler handler = this.this$0.mWorkerHandler;
            BaseWifiTracker$7$$ExternalSyntheticLambda0 baseWifiTracker$7$$ExternalSyntheticLambda0 = new BaseWifiTracker$7$$ExternalSyntheticLambda0();
            baseWifiTracker$7$$ExternalSyntheticLambda0.f$0 = this;
            baseWifiTracker$7$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$7$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wifitrackerlib.BaseWifiTracker$8, reason: invalid class name */
    /* loaded from: classes7.dex */
    public abstract /* synthetic */ class AnonymousClass8 {
        public static final /* synthetic */ int[] $SwitchMap$android$net$wifi$SupplicantState;

        static {
            int[] iArr = new int[SupplicantState.values().length];
            $SwitchMap$android$net$wifi$SupplicantState = iArr;
            try {
                iArr[SupplicantState.AUTHENTICATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$net$wifi$SupplicantState[SupplicantState.ASSOCIATING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$net$wifi$SupplicantState[SupplicantState.ASSOCIATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$net$wifi$SupplicantState[SupplicantState.FOUR_WAY_HANDSHAKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$android$net$wifi$SupplicantState[SupplicantState.GROUP_HANDSHAKE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$android$net$wifi$SupplicantState[SupplicantState.COMPLETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Scanner extends Handler {
        public final AnonymousClass1 mFirstScanListener;
        public volatile boolean mIsStartedState;
        public volatile boolean mIsWifiEnabled;
        public final /* synthetic */ WifiPickerTracker this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.wifitrackerlib.BaseWifiTracker$Scanner$1, reason: invalid class name */
        /* loaded from: classes4.dex */
        public final class AnonymousClass1 implements WifiScanner.ScanListener {
            public /* synthetic */ Scanner this$1;

            public final void onFailure(int i, String str) {
                Handler handler = this.this$1.this$0.mWorkerHandler;
                BaseWifiTracker$Scanner$1$$ExternalSyntheticLambda0 baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0 = new BaseWifiTracker$Scanner$1$$ExternalSyntheticLambda0();
                baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0.f$0 = this;
                baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0.f$1 = i;
                VarHandle.storeStoreFence();
                handler.post(baseWifiTracker$Scanner$1$$ExternalSyntheticLambda0);
            }

            public final void onFullResult(ScanResult scanResult) {
            }

            public final void onPeriodChanged(int i) {
            }

            public final void onResults(WifiScanner.ScanData[] scanDataArr) {
                Handler handler = this.this$1.this$0.mWorkerHandler;
                BaseWifiTracker$$ExternalSyntheticLambda1 baseWifiTracker$$ExternalSyntheticLambda1 = new BaseWifiTracker$$ExternalSyntheticLambda1(2);
                baseWifiTracker$$ExternalSyntheticLambda1.f$0 = this;
                baseWifiTracker$$ExternalSyntheticLambda1.f$1 = scanDataArr;
                VarHandle.storeStoreFence();
                handler.post(baseWifiTracker$$ExternalSyntheticLambda1);
            }

            public final void onSuccess() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Scanner(WifiPickerTracker wifiPickerTracker, Looper looper) {
            super(looper);
            this.this$0 = wifiPickerTracker;
            this.mIsStartedState = false;
            this.mIsWifiEnabled = false;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$1 = this;
            VarHandle.storeStoreFence();
            this.mFirstScanListener = anonymousClass1;
        }

        public final void possiblyStartScanning() {
            WifiPickerTracker wifiPickerTracker = this.this$0;
            String str = wifiPickerTracker.mTag;
            if (shouldScan()) {
                Log.i(str, "Scanning started");
                BuildCompat buildCompat = BuildCompat.INSTANCE;
                WifiScanner.ScanSettings scanSettings = new WifiScanner.ScanSettings();
                scanSettings.band = 3;
                int i = 1;
                scanSettings.setRnrSetting(1);
                scanSettings.reportEvents = 3;
                WifiScanner wifiScanner = (WifiScanner) wifiPickerTracker.mContext.getSystemService(WifiScanner.class);
                if (wifiScanner == null) {
                    Log.e(str, "Failed to retrieve WifiScanner!");
                    scanLoop();
                    return;
                }
                AnonymousClass1 anonymousClass1 = this.mFirstScanListener;
                wifiScanner.stopScan(anonymousClass1);
                wifiPickerTracker.isVerboseLoggingEnabled();
                wifiScanner.startScan(scanSettings, anonymousClass1);
                WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback = ((BaseWifiTracker) wifiPickerTracker).mListener;
                if (wifiPickerTrackerCallback != null) {
                    Handler handler = wifiPickerTracker.mMainHandler;
                    BaseWifiTracker$$ExternalSyntheticLambda5 baseWifiTracker$$ExternalSyntheticLambda5 = new BaseWifiTracker$$ExternalSyntheticLambda5(i);
                    baseWifiTracker$$ExternalSyntheticLambda5.f$0 = wifiPickerTrackerCallback;
                    VarHandle.storeStoreFence();
                    handler.post(baseWifiTracker$$ExternalSyntheticLambda5);
                }
            }
        }

        public final void scanLoop() {
            boolean zShouldScan = shouldScan();
            WifiPickerTracker wifiPickerTracker = this.this$0;
            if (!zShouldScan) {
                Log.e(wifiPickerTracker.mTag, "Scan loop called even though we shouldn't be scanning! mIsWifiEnabled=" + this.mIsWifiEnabled + " mIsStartedState=" + this.mIsStartedState + " PowerManager.isInteractive()=" + this.this$0.mPowerManager.isInteractive());
                return;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            int i = runningAppProcessInfo.importance;
            WifiPickerTracker wifiPickerTracker2 = this.this$0;
            if (i > 200) {
                Log.e(wifiPickerTracker2.mTag, "Scan loop called even though app isn't visible anymore! mIsWifiEnabled=" + this.mIsWifiEnabled + " mIsStartedState=" + this.mIsStartedState + " PowerManager.isInteractive()=" + this.this$0.mPowerManager.isInteractive());
                return;
            }
            wifiPickerTracker2.isVerboseLoggingEnabled();
            removeCallbacksAndMessages(null);
            try {
                this.this$0.mWifiManager.startScan();
            } catch (SecurityException e) {
                Log.e(this.this$0.mTag, "Received SecurityException while trying to start scan", e);
            }
            WifiPickerTracker wifiPickerTracker3 = this.this$0;
            WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback = ((BaseWifiTracker) wifiPickerTracker3).mListener;
            if (wifiPickerTrackerCallback != null) {
                Handler handler = wifiPickerTracker3.mMainHandler;
                BaseWifiTracker$$ExternalSyntheticLambda5 baseWifiTracker$$ExternalSyntheticLambda5 = new BaseWifiTracker$$ExternalSyntheticLambda5(1);
                baseWifiTracker$$ExternalSyntheticLambda5.f$0 = wifiPickerTrackerCallback;
                VarHandle.storeStoreFence();
                handler.post(baseWifiTracker$$ExternalSyntheticLambda5);
            }
            BaseWifiTracker$Scanner$$ExternalSyntheticLambda0 baseWifiTracker$Scanner$$ExternalSyntheticLambda0 = new BaseWifiTracker$Scanner$$ExternalSyntheticLambda0(2);
            baseWifiTracker$Scanner$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            postDelayed(baseWifiTracker$Scanner$$ExternalSyntheticLambda0, this.this$0.mScanIntervalMillis);
        }

        public final boolean shouldScan() {
            return this.mIsWifiEnabled && this.mIsStartedState && !this.this$0.mIsScanningDisabled && this.this$0.mPowerManager.isInteractive();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class WifiTrackerLifecycleObserver implements LifecycleObserver {
        public /* synthetic */ WifiPickerTracker this$0;

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            WifiPickerTracker wifiPickerTracker = this.this$0;
            wifiPickerTracker.isVerboseLoggingEnabled();
            Scanner scanner = wifiPickerTracker.mScanner;
            scanner.mIsStartedState = true;
            Handler handler = scanner.this$0.mWorkerHandler;
            BaseWifiTracker$Scanner$$ExternalSyntheticLambda0 baseWifiTracker$Scanner$$ExternalSyntheticLambda0 = new BaseWifiTracker$Scanner$$ExternalSyntheticLambda0(1);
            baseWifiTracker$Scanner$$ExternalSyntheticLambda0.f$0 = scanner;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$Scanner$$ExternalSyntheticLambda0);
            Handler handler2 = wifiPickerTracker.mWorkerHandler;
            BaseWifiTracker$$ExternalSyntheticLambda5 baseWifiTracker$$ExternalSyntheticLambda5 = new BaseWifiTracker$$ExternalSyntheticLambda5(2);
            baseWifiTracker$$ExternalSyntheticLambda5.f$0 = wifiPickerTracker;
            VarHandle.storeStoreFence();
            handler2.post(baseWifiTracker$$ExternalSyntheticLambda5);
            IntentFilter intentFilter = new IntentFilter();
            if (wifiPickerTracker.mWifiStateChangedListener != null) {
                wifiPickerTracker.mInjector.getClass();
                wifiPickerTracker.mInjector.getClass();
                WifiManager wifiManager = wifiPickerTracker.mWifiManager;
                BaseWifiTracker$$ExternalSyntheticLambda4 baseWifiTracker$$ExternalSyntheticLambda4 = new BaseWifiTracker$$ExternalSyntheticLambda4();
                baseWifiTracker$$ExternalSyntheticLambda4.f$0 = wifiPickerTracker;
                VarHandle.storeStoreFence();
                wifiManager.addWifiStateChangedListener(baseWifiTracker$$ExternalSyntheticLambda4, wifiPickerTracker.mWifiStateChangedListener);
            } else {
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            }
            WifiManager wifiManager2 = wifiPickerTracker.mWifiManager;
            Handler handler3 = wifiPickerTracker.mWorkerHandler;
            Objects.requireNonNull(handler3);
            ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda0 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
            concurrencyHelpers$$ExternalSyntheticLambda0.f$0 = handler3;
            VarHandle.storeStoreFence();
            wifiManager2.addWifiVerboseLoggingStatusChangedListener(concurrencyHelpers$$ExternalSyntheticLambda0, wifiPickerTracker.mVerboseLoggingListener);
            wifiPickerTracker.mInjector.mCachedWifiManagerVerboseLoggingValue = wifiPickerTracker.mWifiManager.isVerboseLoggingEnabled();
            if (!wifiPickerTracker.mIsScanningDisabled) {
                intentFilter.addAction("android.net.wifi.SCAN_RESULTS");
            }
            intentFilter.addAction("android.net.wifi.CONFIGURED_NETWORKS_CHANGE");
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            if (wifiPickerTracker.isVerboseLoggingEnabled()) {
                intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
            }
            intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
            intentFilter.setPriority(1000);
            wifiPickerTracker.mContext.registerReceiver(wifiPickerTracker.mBroadcastReceiver, intentFilter, null, wifiPickerTracker.mWorkerHandler);
            wifiPickerTracker.mConnectivityManager.registerNetworkCallback(wifiPickerTracker.mNetworkRequest, wifiPickerTracker.mNetworkCallback, wifiPickerTracker.mWorkerHandler);
            wifiPickerTracker.mConnectivityManager.registerDefaultNetworkCallback(wifiPickerTracker.mDefaultNetworkCallback, wifiPickerTracker.mWorkerHandler);
            ConnectivityDiagnosticsManager connectivityDiagnosticsManager = wifiPickerTracker.mConnectivityDiagnosticsManager;
            NetworkRequest networkRequest = wifiPickerTracker.mNetworkRequest;
            Handler handler4 = wifiPickerTracker.mWorkerHandler;
            Objects.requireNonNull(handler4);
            ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda02 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
            concurrencyHelpers$$ExternalSyntheticLambda02.f$0 = handler4;
            VarHandle.storeStoreFence();
            connectivityDiagnosticsManager.registerConnectivityDiagnosticsCallback(networkRequest, concurrencyHelpers$$ExternalSyntheticLambda02, wifiPickerTracker.mConnectivityDiagnosticsCallback);
            SharedConnectivityManager sharedConnectivityManager = wifiPickerTracker.mSharedConnectivityManager;
            if (sharedConnectivityManager != null && wifiPickerTracker.mSharedConnectivityCallback != null) {
                BuildCompat buildCompat = BuildCompat.INSTANCE;
                Handler handler5 = wifiPickerTracker.mWorkerHandler;
                Objects.requireNonNull(handler5);
                ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda03 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
                concurrencyHelpers$$ExternalSyntheticLambda03.f$0 = handler5;
                VarHandle.storeStoreFence();
                sharedConnectivityManager.registerCallback(concurrencyHelpers$$ExternalSyntheticLambda03, wifiPickerTracker.mSharedConnectivityCallback);
            }
            AdvancedProtectionManager advancedProtectionManager = wifiPickerTracker.mAapmManager;
            if (advancedProtectionManager == null || wifiPickerTracker.mAapmCallback == null) {
                return;
            }
            Handler handler6 = wifiPickerTracker.mWorkerHandler;
            Objects.requireNonNull(handler6);
            ConcurrencyHelpers$$ExternalSyntheticLambda0 concurrencyHelpers$$ExternalSyntheticLambda04 = new ConcurrencyHelpers$$ExternalSyntheticLambda0();
            concurrencyHelpers$$ExternalSyntheticLambda04.f$0 = handler6;
            VarHandle.storeStoreFence();
            advancedProtectionManager.registerAdvancedProtectionCallback(concurrencyHelpers$$ExternalSyntheticLambda04, wifiPickerTracker.mAapmCallback);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStop() {
            this.this$0.onStop();
        }
    }

    public final void close() {
        onStop();
        Lifecycle lifecycle = (Lifecycle) this.mLifecycle.get();
        if (lifecycle != null) {
            Handler handler = this.mMainHandler;
            BaseWifiTracker$$ExternalSyntheticLambda1 baseWifiTracker$$ExternalSyntheticLambda1 = new BaseWifiTracker$$ExternalSyntheticLambda1(1);
            baseWifiTracker$$ExternalSyntheticLambda1.f$0 = (WifiPickerTracker) this;
            baseWifiTracker$$ExternalSyntheticLambda1.f$1 = lifecycle;
            VarHandle.storeStoreFence();
            handler.post(baseWifiTracker$$ExternalSyntheticLambda1);
        }
    }

    public List<WifiEntry> getAllWifiEntries() {
        return new ArrayList();
    }

    public LifecycleObserver getLifecycleObserver() {
        return this.mLifecycleObserver;
    }

    public int getWifiState() {
        return this.mInjector.getCachedWifiState();
    }

    public final boolean isVerboseLoggingEnabled() {
        WifiTrackerInjector wifiTrackerInjector = this.mInjector;
        if (wifiTrackerInjector.mIsVerboseLoggingDisabledByClient) {
            return false;
        }
        return wifiTrackerInjector.mCachedWifiManagerVerboseLoggingValue || wifiTrackerInjector.mIsVerboseLoggingEnabledForUserdebug;
    }

    public final void onStop() {
        AnonymousClass7 anonymousClass7;
        AnonymousClass5 anonymousClass5;
        isVerboseLoggingEnabled();
        Scanner scanner = this.mScanner;
        scanner.mIsStartedState = false;
        Handler handler = scanner.this$0.mWorkerHandler;
        BaseWifiTracker$Scanner$$ExternalSyntheticLambda0 baseWifiTracker$Scanner$$ExternalSyntheticLambda0 = new BaseWifiTracker$Scanner$$ExternalSyntheticLambda0(0);
        baseWifiTracker$Scanner$$ExternalSyntheticLambda0.f$0 = scanner;
        VarHandle.storeStoreFence();
        handler.post(baseWifiTracker$Scanner$$ExternalSyntheticLambda0);
        try {
            if (this.mWifiStateChangedListener != null) {
                this.mInjector.getClass();
                this.mInjector.getClass();
                this.mWifiManager.removeWifiStateChangedListener(this.mWifiStateChangedListener);
            }
            this.mWifiManager.removeWifiVerboseLoggingStatusChangedListener(this.mVerboseLoggingListener);
            this.mContext.unregisterReceiver(this.mBroadcastReceiver);
            this.mConnectivityManager.unregisterNetworkCallback(this.mNetworkCallback);
            this.mConnectivityManager.unregisterNetworkCallback(this.mDefaultNetworkCallback);
            this.mConnectivityDiagnosticsManager.unregisterConnectivityDiagnosticsCallback(this.mConnectivityDiagnosticsCallback);
            SharedConnectivityManager sharedConnectivityManager = this.mSharedConnectivityManager;
            if (sharedConnectivityManager != null && (anonymousClass5 = this.mSharedConnectivityCallback) != null) {
                BuildCompat buildCompat = BuildCompat.INSTANCE;
                if (!sharedConnectivityManager.unregisterCallback(anonymousClass5)) {
                    Log.e(this.mTag, "onStop: unregisterCallback failed");
                }
            }
            AdvancedProtectionManager advancedProtectionManager = this.mAapmManager;
            if (advancedProtectionManager == null || (anonymousClass7 = this.mAapmCallback) == null) {
                return;
            }
            advancedProtectionManager.unregisterAdvancedProtectionCallback(anonymousClass7);
        } catch (IllegalArgumentException unused) {
        }
    }
}
