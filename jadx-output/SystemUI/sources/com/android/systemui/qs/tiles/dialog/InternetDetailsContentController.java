package com.android.systemui.qs.tiles.dialog;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.UserHandle;
import android.os.UserManager;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyCallback;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.telephony.satellite.SatelliteManager;
import android.telephony.satellite.SatelliteModemStateCallback;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.Utils;
import com.android.settingslib.graph.SignalDrawable;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.settingslib.wifi.WifiUtils;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.Flags;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.connectivity.AccessPointController;
import com.android.systemui.statusbar.connectivity.AccessPointControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.toast.SystemUIToast;
import com.android.systemui.toast.ToastFactory;
import com.android.systemui.user.data.repository.UserRepository;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import com.heytap.accessory.constant.AFConstants;
import com.oplus.flexibletask.utils.FlexibleUtils;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class InternetDetailsContentController implements AccessPointController.AccessPointCallback {
    static final long SHORT_DURATION_TIMEOUT = 4000;
    static final float TOAST_PARAMS_HORIZONTAL_WEIGHT = 1.0f;
    static final float TOAST_PARAMS_VERTICAL_WEIGHT = 1.0f;
    public final AccessPointController mAccessPointController;
    protected ActivityStarter mActivityStarter;
    public final BroadcastDispatcher mBroadcastDispatcher;
    InternetDialogCallback mCallback;
    protected boolean mCanConfigWifi;
    public final CarrierConfigTracker mCarrierConfigTracker;
    protected boolean mCarrierNetworkChangeMode;
    protected ConnectedWifiInternetMonitor mConnectedWifiInternetMonitor;
    public final IntentFilter mConnectionStateFilter;
    public final AnonymousClass3 mConnectionStateReceiver;
    public final ConnectivityManager mConnectivityManager;
    public final DataConnectivityListener mConnectivityManagerNetworkCallback;
    public final Context mContext;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final Executor mExecutor;
    public final FeatureFlags mFeatureFlags;
    public final GlobalSettings mGlobalSettings;
    public final Handler mHandler;
    public boolean mHasActiveSubIdOnDds;
    public boolean mHasWifiEntries;
    protected KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateCallback;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final LocationController mLocationController;
    protected SubscriptionManager.OnSubscriptionsChangedListener mOnSubscriptionsChangedListener;
    public final SatelliteManager mSatelliteManager;
    public final AnonymousClass1 mSatelliteModemStateCallback;
    public final SignalDrawable mSecondarySignalDrawable;
    public final ShadeDialogContextInteractor mShadeDialogContextInteractor;
    public final SignalDrawable mSignalDrawable;
    public final SubscriptionManager mSubscriptionManager;
    public TelephonyManager mTelephonyManager;
    public final ToastFactory mToastFactory;
    public final UserRepository mUserRepository;
    protected WifiUtils.InternetIconInjector mWifiIconInjector;
    public final WifiManager mWifiManager;
    public final WifiStateWorker mWifiStateWorker;
    public final WindowManager mWindowManager;
    public final Handler mWorkerHandler;
    public static final Drawable EMPTY_DRAWABLE = new ColorDrawable(0);
    public static final int SUBTITLE_TEXT_WIFI_IS_OFF = R.string.wifi_is_off;
    public static final int SUBTITLE_TEXT_TAP_A_NETWORK_TO_CONNECT = R.string.tap_a_network_to_connect;
    public static final int SUBTITLE_TEXT_UNLOCK_TO_VIEW_NETWORKS = R.string.unlock_to_view_networks;
    public static final int SUBTITLE_TEXT_SEARCHING_FOR_NETWORKS = R.string.wifi_empty_list_wifi_on;
    public static final int SUBTITLE_TEXT_NON_CARRIER_NETWORK_UNAVAILABLE = R.string.non_carrier_network_unavailable;
    public static final int SUBTITLE_TEXT_ALL_CARRIER_NETWORK_UNAVAILABLE = R.string.all_network_unavailable;
    public static final boolean DEBUG = Log.isLoggable("InternetDetailsContentController", 3);
    public static final TelephonyDisplayInfo DEFAULT_TELEPHONY_DISPLAY_INFO = new TelephonyDisplayInfo(0, 0, false, false, false);
    final Map<Integer, TelephonyDisplayInfo> mSubIdTelephonyDisplayInfoMap = new HashMap();
    final Map<Integer, TelephonyManager> mSubIdTelephonyManagerMap = new HashMap();
    final Map<Integer, TelephonyCallback> mSubIdTelephonyCallbackMap = new HashMap();
    public MobileMappings.Config mConfig = null;
    public int mDefaultDataSubId = -1;
    public boolean mIsMobileDataEnabled = false;
    public boolean mHasMultipleFullUsers = false;
    Map<Integer, ServiceState> mSubIdServiceState = new HashMap();
    protected boolean mHasEthernet = false;
    public int mCurrentSatelliteState = 0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$1, reason: invalid class name */
    public final class AnonymousClass1 implements SatelliteModemStateCallback {
        public /* synthetic */ InternetDetailsContentController this$0;

        /* JADX WARN: Removed duplicated region for block: B:12:0x0012  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onSatelliteModemStateChanged(int r2) {
            /*
                r1 = this;
                com.android.systemui.qs.tiles.dialog.InternetDetailsContentController r1 = r1.this$0
                r0 = -1
                if (r2 == r0) goto L12
                r0 = 7
                if (r2 == r0) goto L10
                r0 = 4
                if (r2 == r0) goto L12
                r0 = 5
                if (r2 == r0) goto L12
                r2 = 1
                goto L13
            L10:
                r2 = 2
                goto L13
            L12:
                r2 = 0
            L13:
                r1.mCurrentSatelliteState = r2
                com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$InternetDialogCallback r1 = r1.mCallback
                if (r1 == 0) goto L1c
                r1.onSatelliteModemStateChanged()
            L1c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.AnonymousClass1.onSatelliteModemStateChanged(int):void");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$1DisplayInfo, reason: invalid class name */
    public final class C1DisplayInfo {
        public CharSequence originalName;
        public SubscriptionInfo subscriptionInfo;
        public CharSequence uniqueName;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$2, reason: invalid class name */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ InternetDetailsContentController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshCarrierInfo() {
            InternetDialogCallback internetDialogCallback = this.this$0.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onRefreshCarrierInfo();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            InternetDialogCallback internetDialogCallback = this.this$0.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onSimStateChanged();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$4, reason: invalid class name */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ InternetDetailsContentController this$0;
        public /* synthetic */ SystemUIToast val$systemUIToast;
        public /* synthetic */ View val$toastView;

        @Override // java.lang.Runnable
        public final void run() {
            Animator outAnimation = this.val$systemUIToast.getOutAnimation();
            if (outAnimation != null) {
                outAnimation.start();
                outAnimation.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.4.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                        anonymousClass4.this$0.mWindowManager.removeViewImmediate(anonymousClass4.val$toastView);
                    }
                });
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class ConnectedWifiInternetMonitor implements WifiEntry.WifiEntryCallback {
        public WifiEntry mWifiEntry;
        public /* synthetic */ InternetDetailsContentController this$0;

        @Override // com.android.wifitrackerlib.WifiEntry.WifiEntryCallback
        public final void onUpdated() {
            WifiEntry wifiEntry = this.mWifiEntry;
            if (wifiEntry == null) {
                return;
            }
            if (wifiEntry.getConnectedState() != 2) {
                WifiEntry wifiEntry2 = this.mWifiEntry;
                if (wifiEntry2 == null) {
                    return;
                }
                wifiEntry2.setListener(null);
                this.mWifiEntry = null;
                return;
            }
            if (wifiEntry.isDefaultNetwork() && wifiEntry.hasInternetAccess()) {
                WifiEntry wifiEntry3 = this.mWifiEntry;
                if (wifiEntry3 != null) {
                    wifiEntry3.setListener(null);
                    this.mWifiEntry = null;
                }
                InternetDetailsContentController internetDetailsContentController = this.this$0;
                Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                internetDetailsContentController.scanWifiAccessPoints();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DataConnectivityListener extends ConnectivityManager.NetworkCallback {
        public DataConnectivityListener() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
            InternetDetailsContentController.this.mHasEthernet = networkCapabilities.hasTransport(3);
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            if (internetDetailsContentController.mCanConfigWifi && (internetDetailsContentController.mHasEthernet || networkCapabilities.hasTransport(1))) {
                InternetDetailsContentController.this.scanWifiAccessPoints();
            }
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onCapabilitiesChanged();
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(Network network) {
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            internetDetailsContentController.mHasEthernet = false;
            InternetDialogCallback internetDialogCallback = internetDetailsContentController.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onLost();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface InternetDialogCallback {
        void dismissDialog();

        void onAccessPointsChanged(List list, WifiEntry wifiEntry, boolean z);

        void onCapabilitiesChanged();

        void onCarrierNetworkChange();

        void onDataConnectionStateChanged();

        void onDisplayInfoChanged$1();

        void onLost();

        void onRefreshCarrierInfo();

        void onSatelliteModemStateChanged();

        void onServiceStateChanged();

        void onSignalStrengthsChanged();

        void onSimStateChanged();

        void onSubscriptionsChanged(int i);

        void onUserMobileDataStateChanged();

        void onWifiScan(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternetOnSubscriptionChangedListener extends SubscriptionManager.OnSubscriptionsChangedListener {
        public InternetOnSubscriptionChangedListener() {
        }

        @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
        public final void onSubscriptionsChanged() {
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
            internetDetailsContentController.refreshHasActiveSubIdOnDds();
            InternetDetailsContentController.m6528$$Nest$mupdateListener(InternetDetailsContentController.this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class InternetTelephonyCallback extends TelephonyCallback implements TelephonyCallback.DataEnabledListener, TelephonyCallback.DataConnectionStateListener, TelephonyCallback.DisplayInfoListener, TelephonyCallback.ServiceStateListener, TelephonyCallback.SignalStrengthsListener, TelephonyCallback.UserMobileDataStateListener, TelephonyCallback.CarrierNetworkListener {
        public final int mSubId;

        public InternetTelephonyCallback(int i) {
            this.mSubId = i;
        }

        @Override // android.telephony.TelephonyCallback.CarrierNetworkListener
        public final void onCarrierNetworkChange(boolean z) {
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            internetDetailsContentController.mCarrierNetworkChangeMode = z;
            InternetDialogCallback internetDialogCallback = internetDetailsContentController.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onCarrierNetworkChange();
            }
        }

        @Override // android.telephony.TelephonyCallback.DataConnectionStateListener
        public final void onDataConnectionStateChanged(int i, int i2) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onDataConnectionStateChanged();
            }
        }

        public final void onDataEnabledChanged(boolean z, int i) {
            int i2 = this.mSubId;
            InternetDetailsContentController internetDetailsContentController = InternetDetailsContentController.this;
            if (i2 == internetDetailsContentController.mDefaultDataSubId) {
                internetDetailsContentController.mIsMobileDataEnabled = z;
            }
        }

        @Override // android.telephony.TelephonyCallback.DisplayInfoListener
        public final void onDisplayInfoChanged(TelephonyDisplayInfo telephonyDisplayInfo) {
            InternetDetailsContentController.this.mSubIdTelephonyDisplayInfoMap.put(Integer.valueOf(this.mSubId), telephonyDisplayInfo);
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onDisplayInfoChanged$1();
            }
        }

        @Override // android.telephony.TelephonyCallback.ServiceStateListener
        public final void onServiceStateChanged(ServiceState serviceState) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onServiceStateChanged();
            }
            InternetDetailsContentController.this.mSubIdServiceState.put(Integer.valueOf(this.mSubId), serviceState);
        }

        @Override // android.telephony.TelephonyCallback.SignalStrengthsListener
        public final void onSignalStrengthsChanged(SignalStrength signalStrength) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onSignalStrengthsChanged();
            }
        }

        @Override // android.telephony.TelephonyCallback.UserMobileDataStateListener
        public final void onUserMobileDataStateChanged(boolean z) {
            InternetDialogCallback internetDialogCallback = InternetDetailsContentController.this.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onUserMobileDataStateChanged();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WifiEntryConnectCallback implements WifiEntry.ConnectCallback {
        public ActivityStarter mActivityStarter;
        public InternetDetailsContentController mInternetDetailsContentController;
        public WifiEntry mWifiEntry;

        @Override // com.android.wifitrackerlib.WifiEntry.ConnectCallback
        public final void onConnectResult(int i) throws Resources.NotFoundException {
            boolean z = InternetDetailsContentController.DEBUG;
            if (z) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "onConnectResult ", "InternetDetailsContentController");
            }
            if (i == 1) {
                Intent wifiDialogIntent = WifiUtils.getWifiDialogIntent(this.mWifiEntry.getKey(), true);
                wifiDialogIntent.addFlags(268435456);
                this.mActivityStarter.startActivity(wifiDialogIntent, false);
            } else if (i == 2) {
                this.mInternetDetailsContentController.makeOverlayToast(R.string.wifi_failed_connect_message);
            } else if (z) {
                ExifInterface$$ExternalSyntheticOutline1.m(i, "connect failure reason=", "InternetDetailsContentController");
            }
        }
    }

    /* renamed from: -$$Nest$mupdateListener, reason: not valid java name */
    public static void m6528$$Nest$mupdateListener(InternetDetailsContentController internetDetailsContentController) {
        int defaultDataSubscriptionId = internetDetailsContentController.getDefaultDataSubscriptionId();
        int i = internetDetailsContentController.mDefaultDataSubId;
        int defaultDataSubscriptionId2 = internetDetailsContentController.getDefaultDataSubscriptionId();
        boolean z = DEBUG;
        if (i == defaultDataSubscriptionId2) {
            if (z) {
                Log.d("InternetDetailsContentController", "DDS: no change");
                return;
            }
            return;
        }
        if (z) {
            ExifInterface$$ExternalSyntheticOutline1.m(defaultDataSubscriptionId, "DDS: defaultDataSubId:", "InternetDetailsContentController");
        }
        if (SubscriptionManager.isUsableSubscriptionId(defaultDataSubscriptionId)) {
            TelephonyCallback telephonyCallback = internetDetailsContentController.mSubIdTelephonyCallbackMap.get(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            if (telephonyCallback != null) {
                internetDetailsContentController.mTelephonyManager.unregisterTelephonyCallback(telephonyCallback);
            } else if (z) {
                ListPopupWindow$$ExternalSyntheticOutline0.m(internetDetailsContentController.mDefaultDataSubId, "InternetDetailsContentController", new StringBuilder("Unexpected null telephony call back for Sub "));
            }
            internetDetailsContentController.mSubIdTelephonyCallbackMap.remove(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            internetDetailsContentController.mSubIdTelephonyDisplayInfoMap.remove(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            internetDetailsContentController.mSubIdTelephonyManagerMap.remove(Integer.valueOf(internetDetailsContentController.mDefaultDataSubId));
            internetDetailsContentController.mTelephonyManager = internetDetailsContentController.mTelephonyManager.createForSubscriptionId(defaultDataSubscriptionId);
            internetDetailsContentController.mSubIdTelephonyManagerMap.put(Integer.valueOf(defaultDataSubscriptionId), internetDetailsContentController.mTelephonyManager);
            internetDetailsContentController.registerInternetTelephonyCallback(internetDetailsContentController.mTelephonyManager, defaultDataSubscriptionId);
            InternetDialogCallback internetDialogCallback = internetDetailsContentController.mCallback;
            if (internetDialogCallback != null) {
                internetDialogCallback.onSubscriptionsChanged(defaultDataSubscriptionId);
            }
        }
        internetDetailsContentController.mDefaultDataSubId = defaultDataSubscriptionId;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$3] */
    public InternetDetailsContentController(Context context, UiEventLogger uiEventLogger, ActivityStarter activityStarter, AccessPointController accessPointController, SubscriptionManager subscriptionManager, TelephonyManager telephonyManager, WifiManager wifiManager, ConnectivityManager connectivityManager, Optional<SatelliteManager> optional, Handler handler, Executor executor, BroadcastDispatcher broadcastDispatcher, KeyguardUpdateMonitor keyguardUpdateMonitor, GlobalSettings globalSettings, KeyguardStateController keyguardStateController, WindowManager windowManager, ToastFactory toastFactory, Handler handler2, CarrierConfigTracker carrierConfigTracker, LocationController locationController, DialogTransitionAnimator dialogTransitionAnimator, WifiStateWorker wifiStateWorker, FeatureFlags featureFlags, ShadeDialogContextInteractor shadeDialogContextInteractor, UserRepository userRepository) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSatelliteModemStateCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateCallback = anonymousClass2;
        this.mConnectionStateReceiver = new BroadcastReceiver() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if (!"android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED".equals(action)) {
                    if ("android.net.wifi.supplicant.CONNECTION_CHANGE".equals(action)) {
                        InternetDetailsContentController.m6528$$Nest$mupdateListener(InternetDetailsContentController.this);
                    }
                } else {
                    if (InternetDetailsContentController.DEBUG) {
                        Log.d("InternetDetailsContentController", "ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
                    }
                    InternetDetailsContentController.this.mConfig = MobileMappings.Config.readConfig(context2);
                    InternetDetailsContentController.this.refreshHasActiveSubIdOnDds();
                    InternetDetailsContentController.m6528$$Nest$mupdateListener(InternetDetailsContentController.this);
                }
            }
        };
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "Init InternetDetailsContentController");
        }
        this.mHandler = handler;
        this.mWorkerHandler = handler2;
        this.mExecutor = executor;
        this.mContext = context;
        this.mGlobalSettings = globalSettings;
        this.mWifiManager = wifiManager;
        this.mTelephonyManager = telephonyManager;
        this.mSatelliteManager = optional.orElse(null);
        this.mConnectivityManager = connectivityManager;
        this.mSubscriptionManager = subscriptionManager;
        this.mCarrierConfigTracker = carrierConfigTracker;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mKeyguardStateController = keyguardStateController;
        IntentFilter intentFilter = new IntentFilter();
        this.mConnectionStateFilter = intentFilter;
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.net.wifi.supplicant.CONNECTION_CHANGE");
        this.mActivityStarter = activityStarter;
        this.mAccessPointController = accessPointController;
        this.mWifiIconInjector = new WifiUtils.InternetIconInjector(context);
        this.mConnectivityManagerNetworkCallback = new DataConnectivityListener();
        this.mWindowManager = windowManager;
        this.mToastFactory = toastFactory;
        this.mSignalDrawable = new SignalDrawable(context);
        this.mSecondarySignalDrawable = new SignalDrawable(context);
        this.mLocationController = locationController;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        ConnectedWifiInternetMonitor connectedWifiInternetMonitor = new ConnectedWifiInternetMonitor();
        connectedWifiInternetMonitor.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConnectedWifiInternetMonitor = connectedWifiInternetMonitor;
        this.mWifiStateWorker = wifiStateWorker;
        this.mFeatureFlags = featureFlags;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractor;
        this.mUserRepository = userRepository;
    }

    public final boolean activeNetworkIsCellular() {
        ConnectivityManager connectivityManager = this.mConnectivityManager;
        if (connectivityManager == null) {
            if (DEBUG) {
                Log.d("InternetDetailsContentController", "ConnectivityManager is null, can not check active network.");
            }
            return false;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            Log.d("InternetDetailsContentController", "getActiveNetwork is null.");
            return false;
        }
        NetworkCapabilities networkCapabilities = this.mConnectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return false;
        }
        return networkCapabilities.hasTransport(0);
    }

    public final void connectCarrierNetwork() throws Resources.NotFoundException {
        boolean z = this.mIsMobileDataEnabled;
        boolean z2 = DEBUG;
        if (!z) {
            if (z2) {
                Log.d("InternetDetailsContentController", "Fail to connect carrier network : settings OFF");
                return;
            }
            return;
        }
        if (isDeviceLocked()) {
            if (z2) {
                Log.d("InternetDetailsContentController", "Fail to connect carrier network : device locked");
            }
        } else {
            if (activeNetworkIsCellular()) {
                Log.d("InternetDetailsContentController", "Fail to connect carrier network : already active");
                return;
            }
            MergedCarrierEntry mergedCarrierEntry = ((AccessPointControllerImpl) this.mAccessPointController).getMergedCarrierEntry();
            if (mergedCarrierEntry == null) {
                Log.e("InternetDetailsContentController", "Fail to connect carrier network : no merged entry");
                return;
            }
            if (mergedCarrierEntry.canConnect()) {
                mergedCarrierEntry.connect(null, false);
                makeOverlayToast(R.string.wifi_wont_autoconnect_for_now);
            } else {
                Log.w("InternetDetailsContentController", "Fail to connect carrier network : merged entry connect state " + mergedCarrierEntry.getConnectedState());
            }
        }
    }

    public int getActiveAutoSwitchNonDdsSubId() {
        int activeDataSubscriptionId;
        SubscriptionInfo activeSubscriptionInfo;
        if (!this.mFeatureFlags.isEnabled(Flags.QS_SECONDARY_DATA_SUB_INFO) || (activeDataSubscriptionId = SubscriptionManager.getActiveDataSubscriptionId()) == -1 || this.mDefaultDataSubId == activeDataSubscriptionId || (activeSubscriptionInfo = this.mSubscriptionManager.getActiveSubscriptionInfo(activeDataSubscriptionId)) == null || activeSubscriptionInfo.getSubscriptionId() == this.mDefaultDataSubId || activeSubscriptionInfo.isOpportunistic()) {
            return -1;
        }
        int subscriptionId = activeSubscriptionInfo.getSubscriptionId();
        if (this.mSubIdTelephonyManagerMap.get(Integer.valueOf(subscriptionId)) == null) {
            TelephonyManager telephonyManagerCreateForSubscriptionId = this.mTelephonyManager.createForSubscriptionId(subscriptionId);
            registerInternetTelephonyCallback(telephonyManagerCreateForSubscriptionId, subscriptionId);
            this.mSubIdTelephonyManagerMap.put(Integer.valueOf(subscriptionId), telephonyManagerCreateForSubscriptionId);
        }
        return subscriptionId;
    }

    public int getActiveDataSubId() {
        int activeDataSubscriptionId = SubscriptionManager.getActiveDataSubscriptionId();
        if (activeDataSubscriptionId == -1) {
            return -1;
        }
        SubscriptionInfo activeSubscriptionInfo = this.mSubscriptionManager.getActiveSubscriptionInfo(this.mDefaultDataSubId);
        Stream<SubscriptionInfo> stream = getFilteredSubscriptionInfo().stream();
        InternetDetailsContentController$$ExternalSyntheticLambda10 internetDetailsContentController$$ExternalSyntheticLambda10 = new InternetDetailsContentController$$ExternalSyntheticLambda10();
        internetDetailsContentController$$ExternalSyntheticLambda10.f$0 = activeDataSubscriptionId;
        VarHandle.storeStoreFence();
        SubscriptionInfo subscriptionInfoOrElse = stream.filter(internetDetailsContentController$$ExternalSyntheticLambda10).findFirst().orElse(activeSubscriptionInfo);
        if (subscriptionInfoOrElse == null) {
            return -1;
        }
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "getActiveDataSubId(), subInfo:" + subscriptionInfoOrElse);
        }
        int subscriptionId = subscriptionInfoOrElse.getSubscriptionId();
        if (this.mSubIdTelephonyManagerMap.get(Integer.valueOf(subscriptionId)) == null) {
            TelephonyManager telephonyManagerCreateForSubscriptionId = this.mTelephonyManager.createForSubscriptionId(subscriptionId);
            registerInternetTelephonyCallback(telephonyManagerCreateForSubscriptionId, subscriptionId);
            this.mSubIdTelephonyManagerMap.put(Integer.valueOf(subscriptionId), telephonyManagerCreateForSubscriptionId);
        }
        return subscriptionId;
    }

    public List<SubscriptionInfo> getActiveSubscriptionInfoList() {
        return this.mSubscriptionManager.getActiveSubscriptionInfoList();
    }

    public int getCarrierNetworkLevel() {
        int level;
        MergedCarrierEntry mergedCarrierEntry = ((AccessPointControllerImpl) this.mAccessPointController).getMergedCarrierEntry();
        if (mergedCarrierEntry != null && (level = mergedCarrierEntry.getLevel()) >= 0) {
            return level;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Intent getConfiguratorQrCodeGeneratorIntentOrNull(com.android.wifitrackerlib.WifiEntry r9) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.getConfiguratorQrCodeGeneratorIntentOrNull(com.android.wifitrackerlib.WifiEntry):android.content.Intent");
    }

    public int getCurrentSatelliteState() {
        return this.mCurrentSatelliteState;
    }

    public int getDefaultDataSubscriptionId() {
        return SubscriptionManager.getDefaultDataSubscriptionId();
    }

    public CharSequence getDialogTitleText() {
        boolean zIsAirplaneModeEnabled = isAirplaneModeEnabled();
        Context context = this.mContext;
        return zIsAirplaneModeEnabled ? context.getText(R.string.airplane_mode) : context.getText(R.string.quick_settings_internet_label);
    }

    public List<SubscriptionInfo> getFilteredSubscriptionInfo() {
        return this.mKeyguardUpdateMonitor.getFilteredSubscriptionInfo();
    }

    public final String getMobileNetworkSummary(int i) {
        Context context = this.mContext;
        MobileMappings.Config config = this.mConfig;
        TelephonyDisplayInfo orDefault = this.mSubIdTelephonyDisplayInfoMap.getOrDefault(Integer.valueOf(i), DEFAULT_TELEPHONY_DISPLAY_INFO);
        boolean z = DEBUG;
        if (z) {
            Log.d("InternetDetailsContentController", "getNetworkTypeDescription(), subId:" + i + ",telephonyDisplayInfo:" + orDefault);
        }
        String iconKey = MobileMappings.getIconKey(orDefault);
        MobileMappings.mapIconSets(config);
        String string = "";
        if (MobileMappings.mapIconSets(config).get(iconKey) != null) {
            SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) MobileMappings.mapIconSets(config).get(iconKey);
            Objects.requireNonNull(signalIcon$MobileIconGroup);
            int i2 = signalIcon$MobileIconGroup.dataContentDescription;
            if (isCarrierNetworkActive()) {
                i2 = TelephonyIcons.CARRIER_MERGED_WIFI.dataContentDescription;
            } else if (this.mCarrierNetworkChangeMode) {
                i2 = TelephonyIcons.CARRIER_NETWORK_CHANGE.dataContentDescription;
            }
            if (i2 != 0) {
                string = SubscriptionManager.getResourcesForSubId(context, i).getString(i2);
            }
        } else if (z) {
            Log.d("InternetDetailsContentController", "The description of network type is empty.");
        }
        if (z) {
            Fragment$5$$ExternalSyntheticOutline0.m("getMobileNetworkSummary(), NetworkTypeDescription:", string, "InternetDetailsContentController");
        }
        Context context2 = this.mContext;
        if (!this.mIsMobileDataEnabled) {
            return context2.getString(R.string.mobile_data_off_summary);
        }
        int activeDataSubId = getActiveDataSubId();
        int activeAutoSwitchNonDdsSubId = getActiveAutoSwitchNonDdsSubId();
        boolean z2 = false;
        boolean z3 = i == this.mDefaultDataSubId;
        boolean z4 = i == activeDataSubId;
        boolean z5 = activeAutoSwitchNonDdsSubId != -1;
        if (z3 || (z4 && !z5)) {
            z2 = true;
        }
        if (z) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("getMobileSummary: [", i, "], isDds:", ", isActiveData:", z3);
            sbM.append(z4);
            sbM.append(", isOnNonDds:");
            sbM.append(z5);
            Log.d("InternetDetailsContentController", sbM.toString());
        }
        if (activeNetworkIsCellular() || isCarrierNetworkActive()) {
            return context2.getString(R.string.preference_summary_default_combination, context2.getString(z2 ? z5 ? R.string.mobile_data_poor_connection : R.string.mobile_data_connection_active : R.string.mobile_data_temp_connection_active), string);
        }
        return !isDataStateInService(i) ? context2.getString(R.string.mobile_data_no_connection) : string;
    }

    public final CharSequence getMobileNetworkTitle(int i) {
        Context context = this.mContext;
        InternetDetailsContentController$$ExternalSyntheticLambda0 internetDetailsContentController$$ExternalSyntheticLambda0 = new InternetDetailsContentController$$ExternalSyntheticLambda0();
        internetDetailsContentController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        HashSet hashSet = new HashSet();
        Stream stream = (Stream) internetDetailsContentController$$ExternalSyntheticLambda0.get();
        final int i2 = 0;
        InternetDetailsContentController$$ExternalSyntheticLambda1 internetDetailsContentController$$ExternalSyntheticLambda1 = new InternetDetailsContentController$$ExternalSyntheticLambda1(0);
        internetDetailsContentController$$ExternalSyntheticLambda1.f$0 = hashSet;
        VarHandle.storeStoreFence();
        Set set = (Set) stream.filter(internetDetailsContentController$$ExternalSyntheticLambda1).map(new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i2) {
                    case 0:
                        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.originalName;
                    case 1:
                        Drawable drawable2 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        Drawable drawable3 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        Drawable drawable4 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                }
            }
        }).collect(Collectors.toSet());
        hashSet.clear();
        Stream stream2 = (Stream) internetDetailsContentController$$ExternalSyntheticLambda0.get();
        InternetDetailsContentController$$ExternalSyntheticLambda11 internetDetailsContentController$$ExternalSyntheticLambda11 = new InternetDetailsContentController$$ExternalSyntheticLambda11();
        internetDetailsContentController$$ExternalSyntheticLambda11.f$0 = set;
        internetDetailsContentController$$ExternalSyntheticLambda11.f$1 = context;
        VarHandle.storeStoreFence();
        Stream map = stream2.map(internetDetailsContentController$$ExternalSyntheticLambda11);
        final int i3 = 1;
        InternetDetailsContentController$$ExternalSyntheticLambda1 internetDetailsContentController$$ExternalSyntheticLambda12 = new InternetDetailsContentController$$ExternalSyntheticLambda1(1);
        internetDetailsContentController$$ExternalSyntheticLambda12.f$0 = hashSet;
        VarHandle.storeStoreFence();
        Set set2 = (Set) map.filter(internetDetailsContentController$$ExternalSyntheticLambda12).map(new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i3) {
                    case 0:
                        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.originalName;
                    case 1:
                        Drawable drawable2 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        Drawable drawable3 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        Drawable drawable4 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                }
            }
        }).collect(Collectors.toSet());
        Stream stream3 = (Stream) internetDetailsContentController$$ExternalSyntheticLambda0.get();
        InternetDetailsContentController$$ExternalSyntheticLambda11 internetDetailsContentController$$ExternalSyntheticLambda112 = new InternetDetailsContentController$$ExternalSyntheticLambda11();
        internetDetailsContentController$$ExternalSyntheticLambda112.f$0 = set;
        internetDetailsContentController$$ExternalSyntheticLambda112.f$1 = context;
        VarHandle.storeStoreFence();
        Stream map2 = stream3.map(internetDetailsContentController$$ExternalSyntheticLambda112);
        InternetDetailsContentController$$ExternalSyntheticLambda5 internetDetailsContentController$$ExternalSyntheticLambda5 = new InternetDetailsContentController$$ExternalSyntheticLambda5(0);
        internetDetailsContentController$$ExternalSyntheticLambda5.f$0 = set2;
        VarHandle.storeStoreFence();
        Stream map3 = map2.map(internetDetailsContentController$$ExternalSyntheticLambda5);
        final int i4 = 2;
        final int i5 = 3;
        CharSequence charSequence = (CharSequence) ((Map) map3.collect(Collectors.toMap(new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i4) {
                    case 0:
                        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.originalName;
                    case 1:
                        Drawable drawable2 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        Drawable drawable3 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        Drawable drawable4 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                }
            }
        }, new Function() { // from class: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
                switch (i5) {
                    case 0:
                        Drawable drawable = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.originalName;
                    case 1:
                        Drawable drawable2 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                    case 2:
                        Drawable drawable3 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return Integer.valueOf(c1DisplayInfo.subscriptionInfo.getSubscriptionId());
                    default:
                        Drawable drawable4 = InternetDetailsContentController.EMPTY_DRAWABLE;
                        return c1DisplayInfo.uniqueName;
                }
            }
        }))).getOrDefault(Integer.valueOf(i), "");
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "getUniqueSubscriptionDisplayName(), subscriptionId: " + i + ", displayName:" + ((Object) charSequence));
        }
        return charSequence;
    }

    public Intent getSettingsIntent() {
        return new Intent("android.settings.NETWORK_PROVIDER_SETTINGS").addFlags(268435456);
    }

    public final Drawable getSignalStrengthDrawable$1(int i) {
        Drawable drawable = this.mContext.getDrawable(R.drawable.ic_signal_strength_zero_bar_no_internet);
        try {
            if (this.mTelephonyManager == null) {
                if (!DEBUG) {
                    return drawable;
                }
                Log.d("InternetDetailsContentController", "TelephonyManager is null");
                return drawable;
            }
            boolean zIsCarrierNetworkActive = isCarrierNetworkActive();
            if (isDataStateInService(i) || isVoiceStateInService(i) || zIsCarrierNetworkActive) {
                AtomicReference atomicReference = new AtomicReference();
                atomicReference.set(getSignalStrengthDrawableWithLevel(i, zIsCarrierNetworkActive));
                drawable = (Drawable) atomicReference.get();
            }
            int colorAttrDefaultColor = Utils.getColorAttrDefaultColor(android.R.attr.textColorTertiary, 0, this.mContext);
            if (activeNetworkIsCellular() || zIsCarrierNetworkActive) {
                colorAttrDefaultColor = this.mContext.getColor(R.color.connected_network_primary_color);
            }
            drawable.setTint(colorAttrDefaultColor);
            return drawable;
        } catch (Throwable th) {
            th.printStackTrace();
            return drawable;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[PHI: r0
  0x0052: PHI (r0v11 int) = (r0v5 int), (r0v13 int) binds: [B:35:0x0077, B:22:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable getSignalStrengthDrawableWithLevel(int r9, boolean r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.getSignalStrengthDrawableWithLevel(int, boolean):android.graphics.drawable.Drawable");
    }

    public SubscriptionManager getSubscriptionManager() {
        return this.mSubscriptionManager;
    }

    public final CharSequence getSubtitleText(boolean z) {
        boolean z2 = this.mCanConfigWifi;
        boolean z3 = DEBUG;
        if (z2 && !isWifiEnabled()) {
            if (z3) {
                Log.d("InternetDetailsContentController", "Wi-Fi off.");
            }
            return this.mContext.getText(SUBTITLE_TEXT_WIFI_IS_OFF);
        }
        boolean zIsDeviceLocked = isDeviceLocked();
        boolean zIsHeadlessSystemUser = isHeadlessSystemUser();
        if (zIsDeviceLocked || zIsHeadlessSystemUser) {
            if (z3) {
                if (zIsDeviceLocked) {
                    Log.d("InternetDetailsContentController", "The device is locked.");
                } else {
                    Log.d("InternetDetailsContentController", "The device is on HSU.");
                }
            }
            return this.mContext.getText(SUBTITLE_TEXT_UNLOCK_TO_VIEW_NETWORKS);
        }
        boolean z4 = this.mHasWifiEntries;
        boolean z5 = this.mCanConfigWifi;
        if (z4) {
            if (z5) {
                return this.mContext.getText(SUBTITLE_TEXT_TAP_A_NETWORK_TO_CONNECT);
            }
            return null;
        }
        if (z5 && z) {
            return this.mContext.getText(SUBTITLE_TEXT_SEARCHING_FOR_NETWORKS);
        }
        boolean zIsCarrierNetworkActive = isCarrierNetworkActive();
        int i = SUBTITLE_TEXT_NON_CARRIER_NETWORK_UNAVAILABLE;
        if (zIsCarrierNetworkActive) {
            return this.mContext.getText(i);
        }
        if (z3) {
            Log.d("InternetDetailsContentController", "No Wi-Fi item.");
        }
        boolean z6 = false;
        boolean z7 = getActiveAutoSwitchNonDdsSubId() != -1;
        if (!isAirplaneModeEnabled() && this.mTelephonyManager != null) {
            z6 = this.mHasActiveSubIdOnDds;
        }
        int i2 = SUBTITLE_TEXT_ALL_CARRIER_NETWORK_UNAVAILABLE;
        if (!z6 || (!isVoiceStateInService(this.mDefaultDataSubId) && !isDataStateInService(this.mDefaultDataSubId) && !z7)) {
            if (z3) {
                Log.d("InternetDetailsContentController", "No carrier or service is out of service.");
            }
            return this.mContext.getText(i2);
        }
        if (this.mCanConfigWifi && !this.mIsMobileDataEnabled) {
            if (z3) {
                Log.d("InternetDetailsContentController", "Mobile data off");
            }
            return this.mContext.getText(i);
        }
        if (activeNetworkIsCellular()) {
            if (this.mCanConfigWifi) {
                return this.mContext.getText(i);
            }
            return null;
        }
        if (z3) {
            Log.d("InternetDetailsContentController", "No carrier data.");
        }
        return this.mContext.getText(i2);
    }

    public TelephonyManager getTelephonyManager() {
        return this.mTelephonyManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable getWifiDrawable(com.android.wifitrackerlib.WifiEntry r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.android.wifitrackerlib.HotspotNetworkEntry
            if (r0 == 0) goto L39
            com.android.wifitrackerlib.HotspotNetworkEntry r3 = (com.android.wifitrackerlib.HotspotNetworkEntry) r3
            int r3 = r3.getDeviceType()
            android.content.Context r2 = r2.mContext
            com.android.settingslib.wifi.WifiUtils$Companion r0 = com.android.settingslib.wifi.WifiUtils.Companion
            r0.getClass()
            r0 = 1
            if (r3 == r0) goto L31
            r0 = 2
            if (r3 == r0) goto L2d
            r0 = 3
            if (r3 == r0) goto L29
            r0 = 4
            if (r3 == r0) goto L25
            r0 = 5
            if (r3 == r0) goto L21
            goto L31
        L21:
            r3 = 2131234075(0x7f080d1b, float:1.8084305E38)
            goto L34
        L25:
            r3 = 2131234079(0x7f080d1f, float:1.8084314E38)
            goto L34
        L29:
            r3 = 2131234076(0x7f080d1c, float:1.8084308E38)
            goto L34
        L2d:
            r3 = 2131234078(0x7f080d1e, float:1.8084312E38)
            goto L34
        L31:
            r3 = 2131234077(0x7f080d1d, float:1.808431E38)
        L34:
            android.graphics.drawable.Drawable r2 = r2.getDrawable(r3)
            return r2
        L39:
            int r0 = r3.getLevel()
            r1 = -1
            if (r0 != r1) goto L42
            r2 = 0
            return r2
        L42:
            com.android.settingslib.wifi.WifiUtils$InternetIconInjector r2 = r2.mWifiIconInjector
            boolean r0 = r3.shouldShowXLevelIcon()
            int r3 = r3.getLevel()
            android.graphics.drawable.Drawable r2 = r2.getIcon(r0, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.dialog.InternetDetailsContentController.getWifiDrawable(com.android.wifitrackerlib.WifiEntry):android.graphics.drawable.Drawable");
    }

    public WifiManager getWifiManager() {
        return this.mWifiManager;
    }

    public final boolean isAirplaneModeEnabled() {
        return this.mGlobalSettings.getInt(QsSettingsValueProxy.AIRPLANE_MODE_ON, 0) != 0;
    }

    public final boolean isCarrierNetworkActive() {
        MergedCarrierEntry mergedCarrierEntry = ((AccessPointControllerImpl) this.mAccessPointController).getMergedCarrierEntry();
        return mergedCarrierEntry != null && mergedCarrierEntry.isDefaultNetwork();
    }

    public final boolean isDataStateInService(int i) {
        ServiceState orDefault = this.mSubIdServiceState.getOrDefault(Integer.valueOf(i), new ServiceState());
        NetworkRegistrationInfo networkRegistrationInfo = orDefault == null ? null : orDefault.getNetworkRegistrationInfo(2, 1);
        if (networkRegistrationInfo == null) {
            return false;
        }
        return networkRegistrationInfo.isRegistered();
    }

    public final boolean isDeviceLocked() {
        return !this.mKeyguardStateController.isUnlocked();
    }

    public boolean isGuestUser() {
        UserInfo selectedUserInfo = this.mUserRepository.getSelectedUserInfo();
        return selectedUserInfo != null && selectedUserInfo.isGuest();
    }

    public boolean isHeadlessSystemUser() {
        return UserManager.isHeadlessSystemUserMode() && this.mUserRepository.getSelectedUserInfo().id == 0;
    }

    public final boolean isVoiceStateInService(int i) {
        if (this.mTelephonyManager != null) {
            ServiceState orDefault = this.mSubIdServiceState.getOrDefault(Integer.valueOf(i), new ServiceState());
            return orDefault != null && orDefault.getState() == 0;
        }
        if (DEBUG) {
            Log.d("InternetDetailsContentController", "TelephonyManager is null, can not detect voice state.");
        }
        return false;
    }

    public final boolean isWifiEnabled() {
        int i = this.mWifiStateWorker.mWifiState;
        return i == 3 || i == 2;
    }

    public final void launchMobileNetworkSettings(View view) {
        int activeAutoSwitchNonDdsSubId = getActiveAutoSwitchNonDdsSubId();
        if (activeAutoSwitchNonDdsSubId == -1) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(activeAutoSwitchNonDdsSubId, "launchMobileNetworkSettings fail, invalid subId:", "InternetDetailsContentController");
            return;
        }
        Intent intent = new Intent("android.settings.NETWORK_OPERATOR_SETTINGS");
        Bundle bundle = new Bundle();
        bundle.putString(":settings:fragment_args_key", "auto_data_switch");
        intent.putExtra("android.provider.extra.SUB_ID", activeAutoSwitchNonDdsSubId);
        intent.putExtra(":settings:show_fragment_args", bundle);
        startActivity(intent, view);
    }

    public final void launchWifiDetailsSetting(View view, String str) {
        Intent wifiDetailsSettingsIntent;
        if (TextUtils.isEmpty(str)) {
            if (DEBUG) {
                Log.d("InternetDetailsContentController", "connected entry's key is empty");
            }
            wifiDetailsSettingsIntent = null;
        } else {
            wifiDetailsSettingsIntent = WifiUtils.getWifiDetailsSettingsIntent(str);
        }
        if (wifiDetailsSettingsIntent != null) {
            startActivity(wifiDetailsSettingsIntent, view);
        }
    }

    public final void makeOverlayToast(int i) throws Resources.NotFoundException {
        Context context = this.mShadeDialogContextInteractor.getContext();
        Resources resources = context.getResources();
        SystemUIToast systemUIToastCreateToast = this.mToastFactory.createToast(this.mContext, context, resources.getString(i), this.mContext.getPackageName(), UserHandle.myUserId(), resources.getConfiguration().orientation);
        View view = systemUIToastCreateToast.getView();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.type = FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT;
        layoutParams.flags = 152;
        layoutParams.y = systemUIToastCreateToast.getYOffset().intValue();
        int absoluteGravity = Gravity.getAbsoluteGravity(systemUIToastCreateToast.getGravity().intValue(), resources.getConfiguration().getLayoutDirection());
        layoutParams.gravity = absoluteGravity;
        if ((absoluteGravity & 7) == 7) {
            layoutParams.horizontalWeight = 1.0f;
        }
        if ((absoluteGravity & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) == 112) {
            layoutParams.verticalWeight = 1.0f;
        }
        ((WindowManager) context.getSystemService(WindowManager.class)).addView(view, layoutParams);
        Animator inAnimation = systemUIToastCreateToast.getInAnimation();
        if (inAnimation != null) {
            inAnimation.start();
        }
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$systemUIToast = systemUIToastCreateToast;
        anonymousClass4.val$toastView = view;
        VarHandle.storeStoreFence();
        this.mHandler.postDelayed(anonymousClass4, SHORT_DURATION_TIMEOUT);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.android.systemui.qs.tiles.dialog.InternetDetailsContentController$InternetDialogCallback] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [com.android.wifitrackerlib.WifiEntry] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.android.wifitrackerlib.WifiEntry, java.lang.Object] */
    @Override // com.android.systemui.statusbar.connectivity.AccessPointController.AccessPointCallback
    public final void onAccessPointsChanged(List list) {
        ?? r11;
        if (this.mCanConfigWifi) {
            int size = list == null ? 0 : list.size();
            boolean z = size > 3;
            ArrayList arrayList = null;
            if (size > 0) {
                ArrayList arrayList2 = new ArrayList();
                if (z) {
                    size = 3;
                }
                ConnectedWifiInternetMonitor connectedWifiInternetMonitor = this.mConnectedWifiInternetMonitor;
                WifiEntry wifiEntry = connectedWifiInternetMonitor.mWifiEntry;
                if (wifiEntry != null) {
                    wifiEntry.setListener(null);
                    connectedWifiInternetMonitor.mWifiEntry = null;
                }
                for (int i = 0; i < size; i++) {
                    ?? r2 = (WifiEntry) list.get(i);
                    ConnectedWifiInternetMonitor connectedWifiInternetMonitor2 = this.mConnectedWifiInternetMonitor;
                    if (r2 == 0) {
                        connectedWifiInternetMonitor2.getClass();
                    } else if (connectedWifiInternetMonitor2.mWifiEntry == null && r2.getConnectedState() == 2 && (!r2.isDefaultNetwork() || !r2.hasInternetAccess())) {
                        connectedWifiInternetMonitor2.mWifiEntry = r2;
                        r2.setListener(connectedWifiInternetMonitor2);
                    }
                    if (arrayList == null && r2.isDefaultNetwork() && r2.hasInternetAccess()) {
                        arrayList = r2;
                    } else {
                        arrayList2.add(r2);
                    }
                }
                this.mHasWifiEntries = true;
                r11 = arrayList;
                arrayList = arrayList2;
            } else {
                this.mHasWifiEntries = false;
                r11 = 0;
            }
            ?? r10 = this.mCallback;
            if (r10 != 0) {
                r10.onAccessPointsChanged(arrayList, r11, z);
            }
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.AccessPointController.AccessPointCallback
    public final void onSettingsActivityTriggered(Intent intent) {
    }

    public final void onStart(InternetDialogCallback internetDialogCallback, boolean z, CoroutineScope coroutineScope) {
        boolean z2 = DEBUG;
        if (z2) {
            Log.d("InternetDetailsContentController", "onStart");
        }
        this.mCallback = internetDialogCallback;
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateCallback);
        ((AccessPointControllerImpl) this.mAccessPointController).addAccessPointCallback(this);
        this.mBroadcastDispatcher.registerReceiver(this.mConnectionStateReceiver, this.mConnectionStateFilter, this.mExecutor);
        this.mOnSubscriptionsChangedListener = new InternetOnSubscriptionChangedListener();
        refreshHasActiveSubIdOnDds();
        this.mSubscriptionManager.addOnSubscriptionsChangedListener(this.mExecutor, this.mOnSubscriptionsChangedListener);
        this.mDefaultDataSubId = getDefaultDataSubscriptionId();
        if (z2) {
            Fragment$5$$ExternalSyntheticOutline0.m(this.mDefaultDataSubId, "InternetDetailsContentController", new StringBuilder("Init, SubId: "));
        }
        this.mConfig = MobileMappings.Config.readConfig(this.mContext);
        this.mTelephonyManager = this.mTelephonyManager.createForSubscriptionId(this.mDefaultDataSubId);
        this.mSubIdTelephonyManagerMap.put(Integer.valueOf(this.mDefaultDataSubId), this.mTelephonyManager);
        registerInternetTelephonyCallback(this.mTelephonyManager, this.mDefaultDataSubId);
        this.mConnectivityManager.registerDefaultNetworkCallback(this.mConnectivityManagerNetworkCallback);
        this.mCanConfigWifi = z;
        scanWifiAccessPoints();
        SatelliteManager satelliteManager = this.mSatelliteManager;
        if (satelliteManager != null) {
            try {
                satelliteManager.registerForModemStateChanged(this.mExecutor, this.mSatelliteModemStateCallback);
            } catch (IllegalStateException e) {
                Log.w("InternetDetailsContentController", "Unable to register callback for modem state changes : " + e);
            }
        }
        Flow hasMultipleFullUsers = this.mUserRepository.getHasMultipleFullUsers();
        InternetDetailsContentController$$ExternalSyntheticLambda9 internetDetailsContentController$$ExternalSyntheticLambda9 = new InternetDetailsContentController$$ExternalSyntheticLambda9();
        internetDetailsContentController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, hasMultipleFullUsers, internetDetailsContentController$$ExternalSyntheticLambda9);
    }

    @Override // com.android.systemui.statusbar.connectivity.AccessPointController.AccessPointCallback
    public final void onWifiScan(boolean z) {
        if (this.mCallback != null) {
            if (!isWifiEnabled() || isDeviceLocked()) {
                this.mCallback.onWifiScan(false);
            } else {
                this.mCallback.onWifiScan(z);
            }
        }
    }

    public final void refreshHasActiveSubIdOnDds() {
        if (this.mSubscriptionManager == null) {
            this.mHasActiveSubIdOnDds = false;
            Log.e("InternetDetailsContentController", "SubscriptionManager is null, set mHasActiveSubId = false");
            return;
        }
        int defaultDataSubscriptionId = getDefaultDataSubscriptionId();
        if (defaultDataSubscriptionId == -1) {
            this.mHasActiveSubIdOnDds = false;
            Log.d("InternetDetailsContentController", "DDS is INVALID_SUBSCRIPTION_ID");
            return;
        }
        SubscriptionInfo activeSubscriptionInfo = this.mSubscriptionManager.getActiveSubscriptionInfo(defaultDataSubscriptionId);
        if (activeSubscriptionInfo == null) {
            this.mHasActiveSubIdOnDds = false;
            Log.e("InternetDetailsContentController", "Can't get DDS subscriptionInfo");
        } else if (activeSubscriptionInfo.isOnlyNonTerrestrialNetwork()) {
            this.mHasActiveSubIdOnDds = false;
            Log.d("InternetDetailsContentController", "This is NTN, so do not show mobile data");
        } else {
            this.mHasActiveSubIdOnDds = (activeSubscriptionInfo.isEmbedded() && activeSubscriptionInfo.getProfileClass() == 1) ? false : true;
            Log.i("InternetDetailsContentController", "mHasActiveSubId:" + this.mHasActiveSubIdOnDds);
        }
    }

    public final void registerInternetTelephonyCallback(TelephonyManager telephonyManager, int i) {
        if (this.mSubIdTelephonyCallbackMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        InternetTelephonyCallback internetTelephonyCallback = new InternetTelephonyCallback(i);
        this.mSubIdTelephonyCallbackMap.put(Integer.valueOf(i), internetTelephonyCallback);
        telephonyManager.registerTelephonyCallback(this.mExecutor, internetTelephonyCallback);
    }

    public final void scanWifiAccessPoints() {
        if (this.mCanConfigWifi) {
            ((AccessPointControllerImpl) this.mAccessPointController).scanForAccessPoints();
        }
    }

    public final void setAutoDataSwitchMobileDataPolicy(int i) {
        TelephonyManager orDefault = this.mSubIdTelephonyManagerMap.getOrDefault(Integer.valueOf(i), this.mTelephonyManager);
        if (orDefault != null) {
            orDefault.setMobileDataPolicyEnabled(3, false);
        } else if (DEBUG) {
            Log.d("InternetDetailsContentController", "TelephonyManager is null, can not set mobile data.");
        }
    }

    public final void setMobileDataEnabled(Context context, int i, boolean z) {
        TelephonyManager telephonyManager = this.mTelephonyManager;
        boolean z2 = DEBUG;
        if (telephonyManager == null) {
            if (z2) {
                Log.d("InternetDetailsContentController", "TelephonyManager is null, can not set mobile data.");
            }
        } else {
            if (this.mSubscriptionManager == null) {
                if (z2) {
                    Log.d("InternetDetailsContentController", "SubscriptionManager is null, can not set mobile data.");
                    return;
                }
                return;
            }
            telephonyManager.setDataEnabledForReason(0, z);
            InternetDetailsContentController$$ExternalSyntheticLambda8 internetDetailsContentController$$ExternalSyntheticLambda8 = new InternetDetailsContentController$$ExternalSyntheticLambda8();
            internetDetailsContentController$$ExternalSyntheticLambda8.f$0 = this;
            internetDetailsContentController$$ExternalSyntheticLambda8.f$1 = i;
            internetDetailsContentController$$ExternalSyntheticLambda8.f$2 = z;
            VarHandle.storeStoreFence();
            this.mWorkerHandler.post(internetDetailsContentController$$ExternalSyntheticLambda8);
        }
    }

    public void setWifiEnabled(boolean z) {
        this.mWifiStateWorker.setWifiEnabled(z);
    }

    public final void startActivity(Intent intent, View view) {
        InternetDialogCallback internetDialogCallback;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = this.mDialogTransitionAnimator.createActivityTransitionController(view);
        if (controllerCreateActivityTransitionController == null && (internetDialogCallback = this.mCallback) != null) {
            internetDialogCallback.dismissDialog();
        }
        this.mActivityStarter.postStartActivityDismissingKeyguard(intent, 0, controllerCreateActivityTransitionController);
    }
}
