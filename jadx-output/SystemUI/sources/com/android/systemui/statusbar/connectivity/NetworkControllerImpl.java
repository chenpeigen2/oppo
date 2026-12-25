package com.android.systemui.statusbar.connectivity;

import android.annotation.Nullable;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.vcn.VcnUtils;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.UserHandle;
import android.provider.Settings;
import android.telephony.CarrierConfigManager;
import android.telephony.CellSignalStrength;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.UiccAccessRule;
import android.text.TextUtils;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.MathUtils;
import android.util.SparseArray;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.window.area.WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0;
import com.android.internal.annotations.GuardedBy;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.AccessibilityContentDescriptions;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.settingslib.Utils;
import com.android.settingslib.media.InfoMediaManager$$ExternalSyntheticLambda4;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.MobileStatusTracker;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.settingslib.net.DataUsageController;
import com.android.settingslib.wifi.WifiStatusTracker;
import com.android.settingslib.wifi.WifiStatusTracker$$ExternalSyntheticLambda0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.qs.tiles.dialog.InternetDialogManager;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractor;
import com.android.systemui.statusbar.connectivity.WifiSignalController;
import com.android.systemui.statusbar.pipeline.StatusBarPipelineFlags;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.policy.DataSaverController;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedController;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.wifitrackerlib.WifiPickerTracker;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NetworkControllerImpl extends BroadcastReceiver implements NetworkController, DemoMode, DataUsageController.NetworkNameProvider, Dumpable {
    public final AccessPointControllerImpl mAccessPoints;
    public int mActiveMobileDataSubscription;
    public boolean mAirplaneMode;
    public final Executor mBgExecutor;
    public final Looper mBgLooper;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final CallbackHandler mCallbackHandler;
    public final NetworkControllerImpl$$ExternalSyntheticLambda2 mClearForceValidated;
    public MobileMappings.Config mConfig;
    public final BitSet mConnectedTransports;
    public final ConnectivityManager mConnectivityManager;
    public final Context mContext;
    public List mCurrentSubscriptions;
    public final DataSaverControllerImpl mDataSaverController;
    public final DataUsageController mDataUsageController;
    public MobileSignalController mDefaultSignalController;
    public boolean mDemoInetCondition;
    public final DemoModeController mDemoModeController;
    public int mEmergencySource;

    @VisibleForTesting
    final EthernetSignalController mEthernetSignalController;
    public boolean mForceCellularValidated;
    public final boolean mHasMobileDataFeature;
    public boolean mHasNoSubs;
    public final String[] mHistory;
    public int mHistoryIndex;
    public boolean mInetCondition;
    public boolean mIsEmergency;
    public NetworkCapabilities mLastDefaultNetworkCapabilities;

    @VisibleForTesting
    ServiceState mLastServiceState;

    @VisibleForTesting
    boolean mListening;
    public Locale mLocale;
    public final Object mLock;
    public final LogBuffer mLogBuffer;
    public final MobileSignalControllerFactory mMobileFactory;

    @VisibleForTesting
    final SparseArray<MobileSignalController> mMobileSignalControllers;
    public boolean mNoDefaultNetwork;
    public boolean mNoNetworksAvailable;
    public final TelephonyManager mPhone;
    public final NetworkControllerImpl$$ExternalSyntheticLambda6 mPhoneStateListener;
    public final Handler mReceiverHandler;
    public final NetworkControllerImpl$$ExternalSyntheticLambda2 mRegisterListeners;
    public boolean mSimDetected;
    public final MobileStatusTracker.SubscriptionDefaults mSubDefaults;
    public SubListener mSubscriptionListener;
    public final SubscriptionManager mSubscriptionManager;
    public final TelephonyListenerManager mTelephonyListenerManager;
    public final UserTracker.Callback mUserChangedCallback;
    public boolean mUserSetup;
    public final BitSet mValidatedTransports;
    public final WifiManager mWifiManager;

    @VisibleForTesting
    final WifiSignalController mWifiSignalController;
    public static final boolean DEBUG = Log.isLoggable("NetworkController", 3);
    public static final boolean CHATTY = Log.isLoggable("NetworkControllerChat", 3);
    public static final SimpleDateFormat SSDF = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.NetworkControllerImpl$3, reason: invalid class name */
    public final class AnonymousClass3 implements DataUsageController.Callback {
        public /* synthetic */ NetworkControllerImpl this$0;

        public final void onMobileDataEnabled(boolean z) {
            NetworkControllerImpl networkControllerImpl = this.this$0;
            networkControllerImpl.mCallbackHandler.setMobileDataEnabled(z);
            for (int i = 0; i < networkControllerImpl.mMobileSignalControllers.size(); i++) {
                MobileSignalController mobileSignalControllerValueAt = networkControllerImpl.mMobileSignalControllers.valueAt(i);
                MobileState mobileState = (MobileState) mobileSignalControllerValueAt.mCurrentState;
                if (mobileState.iconGroup != TelephonyIcons.NOT_DEFAULT_DATA) {
                    mobileState.defaultDataOff = false;
                } else {
                    mobileState.defaultDataOff = mobileSignalControllerValueAt.mNetworkController.isDataControllerDisabled();
                }
                mobileSignalControllerValueAt.notifyListenersIfNecessary();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.NetworkControllerImpl$4, reason: invalid class name */
    public final class AnonymousClass4 implements DeviceProvisionedController.DeviceProvisionedListener {
        public /* synthetic */ NetworkControllerImpl this$0;
        public /* synthetic */ DeviceProvisionedController val$deviceProvisionedController;

        @Override // com.android.systemui.statusbar.policy.DeviceProvisionedController.DeviceProvisionedListener
        public final void onUserSetupChanged() {
            this.this$0.setUserSetupComplete(((DeviceProvisionedControllerImpl) this.val$deviceProvisionedController).isCurrentUserSetup());
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.NetworkControllerImpl$7, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass7 implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int simSlotIndex;
            int simSlotIndex2;
            SubscriptionInfo subscriptionInfo = (SubscriptionInfo) obj;
            SubscriptionInfo subscriptionInfo2 = (SubscriptionInfo) obj2;
            if (subscriptionInfo.getSimSlotIndex() == subscriptionInfo2.getSimSlotIndex()) {
                simSlotIndex = subscriptionInfo.getSubscriptionId();
                simSlotIndex2 = subscriptionInfo2.getSubscriptionId();
            } else {
                simSlotIndex = subscriptionInfo.getSimSlotIndex();
                simSlotIndex2 = subscriptionInfo2.getSimSlotIndex();
            }
            return simSlotIndex - simSlotIndex2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SubListener extends SubscriptionManager.OnSubscriptionsChangedListener {
        public SubListener(Looper looper) {
            super(looper);
        }

        @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
        public final void onSubscriptionsChanged() {
            NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
            boolean z = NetworkControllerImpl.DEBUG;
            networkControllerImpl.updateMobileControllers();
        }
    }

    /* renamed from: -$$Nest$mgetProcessedTransportTypes, reason: not valid java name */
    public static int[] m6738$$Nest$mgetProcessedTransportTypes(NetworkControllerImpl networkControllerImpl, NetworkCapabilities networkCapabilities) {
        int[] transportTypes = networkCapabilities.getTransportTypes();
        for (int i = 0; i < transportTypes.length; i++) {
            if (transportTypes[i] == 0 && VcnUtils.getWifiInfoFromVcnCaps(networkControllerImpl.mConnectivityManager, networkCapabilities) != null) {
                transportTypes[i] = 1;
                return transportTypes;
            }
        }
        return transportTypes;
    }

    @VisibleForTesting
    public NetworkControllerImpl(Context context, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, TelephonyListenerManager telephonyListenerManager, WifiManager wifiManager, SubscriptionManager subscriptionManager, MobileMappings.Config config, Looper looper, Executor executor, CallbackHandler callbackHandler, AccessPointControllerImpl accessPointControllerImpl, StatusBarPipelineFlags statusBarPipelineFlags, DataUsageController dataUsageController, MobileStatusTracker.SubscriptionDefaults subscriptionDefaults, DeviceProvisionedController deviceProvisionedController, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, DemoModeController demoModeController, CarrierConfigTracker carrierConfigTracker, WifiStatusTrackerFactory wifiStatusTrackerFactory, MobileSignalControllerFactory mobileSignalControllerFactory, Handler handler, DumpManager dumpManager, LogBuffer logBuffer, ShadeModeInteractor shadeModeInteractor) {
        this.mLock = new Object();
        this.mActiveMobileDataSubscription = -1;
        this.mMobileSignalControllers = new SparseArray<>();
        this.mConnectedTransports = new BitSet();
        this.mValidatedTransports = new BitSet();
        this.mAirplaneMode = false;
        this.mNoDefaultNetwork = false;
        this.mNoNetworksAvailable = true;
        this.mLocale = null;
        this.mCurrentSubscriptions = new ArrayList();
        this.mHistory = new String[16];
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass2;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda2 = new NetworkControllerImpl$$ExternalSyntheticLambda2(4);
        networkControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mClearForceValidated = networkControllerImpl$$ExternalSyntheticLambda2;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda22 = new NetworkControllerImpl$$ExternalSyntheticLambda2(5);
        networkControllerImpl$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        this.mRegisterListeners = networkControllerImpl$$ExternalSyntheticLambda22;
        this.mContext = context;
        this.mTelephonyListenerManager = telephonyListenerManager;
        this.mConfig = config;
        Handler handler2 = new Handler(looper);
        this.mReceiverHandler = handler2;
        this.mBgLooper = looper;
        this.mBgExecutor = executor;
        this.mCallbackHandler = callbackHandler;
        this.mDataSaverController = new DataSaverControllerImpl(context);
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mMobileFactory = mobileSignalControllerFactory;
        this.mSubscriptionManager = subscriptionManager;
        this.mSubDefaults = subscriptionDefaults;
        this.mConnectivityManager = connectivityManager;
        boolean zIsDataCapable = telephonyManager.isDataCapable();
        this.mHasMobileDataFeature = zIsDataCapable;
        this.mDemoModeController = demoModeController;
        this.mLogBuffer = logBuffer;
        this.mPhone = telephonyManager;
        this.mWifiManager = wifiManager;
        this.mLocale = context.getResources().getConfiguration().locale;
        this.mAccessPoints = accessPointControllerImpl;
        this.mDataUsageController = dataUsageController;
        dataUsageController.setNetworkController(this);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        dataUsageController.setCallback(anonymousClass3);
        WifiSignalController wifiSignalController = new WifiSignalController("WifiSignalController", context, 1, callbackHandler, this);
        WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda0 = new WifiSignalController$$ExternalSyntheticLambda0(0);
        wifiSignalController$$ExternalSyntheticLambda0.f$0 = wifiSignalController;
        VarHandle.storeStoreFence();
        wifiSignalController.mWifiStatusChecker = wifiSignalController$$ExternalSyntheticLambda0;
        SignalIcon$IconGroup signalIcon$IconGroup = WifiIcons.UNMERGED_WIFI;
        wifiSignalController.mUnmergedWifiIconGroup = signalIcon$IconGroup;
        wifiSignalController.mCarrierMergedWifiIconGroup = TelephonyIcons.CARRIER_MERGED_WIFI;
        wifiSignalController.mBgHandler = handler2;
        wifiSignalController.mWifiManager = wifiManager;
        WifiSignalController$$ExternalSyntheticLambda0 wifiSignalController$$ExternalSyntheticLambda02 = new WifiSignalController$$ExternalSyntheticLambda0(1);
        wifiSignalController$$ExternalSyntheticLambda02.f$0 = wifiSignalController;
        VarHandle.storeStoreFence();
        WifiStatusTracker wifiStatusTrackerCreateTracker = wifiStatusTrackerFactory.createTracker(wifiSignalController$$ExternalSyntheticLambda02, handler2);
        wifiSignalController.mWifiTracker = wifiStatusTrackerCreateTracker;
        wifiStatusTrackerCreateTracker.setListening(true);
        wifiSignalController.mHasMobileDataFeature = zIsDataCapable;
        if (wifiManager != null) {
            Executor mainExecutor = context.getMainExecutor();
            WifiSignalController.WifiTrafficStateCallback wifiTrafficStateCallback = new WifiSignalController.WifiTrafficStateCallback();
            wifiTrafficStateCallback.this$0 = wifiSignalController;
            VarHandle.storeStoreFence();
            wifiManager.registerTrafficStateCallback(mainExecutor, wifiTrafficStateCallback);
        }
        WifiState wifiState = (WifiState) wifiSignalController.mCurrentState;
        ((WifiState) wifiSignalController.mLastState).iconGroup = signalIcon$IconGroup;
        wifiState.iconGroup = signalIcon$IconGroup;
        VarHandle.storeStoreFence();
        this.mWifiSignalController = wifiSignalController;
        EthernetSignalController ethernetSignalController = new EthernetSignalController("EthernetSignalController", context, 3, callbackHandler, this);
        int[] iArr = AccessibilityContentDescriptions.ETHERNET_CONNECTION_VALUES;
        SignalIcon$IconGroup signalIcon$IconGroup2 = new SignalIcon$IconGroup("Ethernet Icons", EthernetIcons.ETHERNET_ICONS, null, iArr, 0, 0, 0, 0, iArr[0]);
        ethernetSignalController.mLastState.iconGroup = signalIcon$IconGroup2;
        ethernetSignalController.mCurrentState.iconGroup = signalIcon$IconGroup2;
        this.mEthernetSignalController = ethernetSignalController;
        updateAirplaneMode(true);
        userTracker.addCallback(anonymousClass2, new HandlerExecutor(handler));
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        anonymousClass4.val$deviceProvisionedController = deviceProvisionedController;
        VarHandle.storeStoreFence();
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) deviceProvisionedController;
        deviceProvisionedControllerImpl.getClass();
        deviceProvisionedControllerImpl.addCallback((DeviceProvisionedController.DeviceProvisionedListener) anonymousClass4);
        setUserSetupComplete(((DeviceProvisionedControllerImpl) deviceProvisionedController).isCurrentUserSetup());
        WifiManager.ScanResultsCallback scanResultsCallback = new WifiManager.ScanResultsCallback() { // from class: com.android.systemui.statusbar.connectivity.NetworkControllerImpl.5
            @Override // android.net.wifi.WifiManager.ScanResultsCallback
            public final void onScanResultsAvailable() {
                NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
                networkControllerImpl.mNoNetworksAvailable = true;
                Iterator<ScanResult> it = networkControllerImpl.mWifiManager.getScanResults().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (!it.next().SSID.equals(((WifiState) NetworkControllerImpl.this.mWifiSignalController.getState()).ssid)) {
                        NetworkControllerImpl.this.mNoNetworksAvailable = false;
                        break;
                    }
                }
                NetworkControllerImpl networkControllerImpl2 = NetworkControllerImpl.this;
                boolean z = networkControllerImpl2.mNoDefaultNetwork;
                if (z) {
                    networkControllerImpl2.mCallbackHandler.setConnectivityStatus(z, true ^ networkControllerImpl2.mInetCondition, networkControllerImpl2.mNoNetworksAvailable);
                }
            }
        };
        if (wifiManager != null) {
            InfoMediaManager$$ExternalSyntheticLambda4 infoMediaManager$$ExternalSyntheticLambda4 = new InfoMediaManager$$ExternalSyntheticLambda4();
            infoMediaManager$$ExternalSyntheticLambda4.f$0 = handler2;
            VarHandle.storeStoreFence();
            wifiManager.registerScanResultsCallback(infoMediaManager$$ExternalSyntheticLambda4, scanResultsCallback);
        }
        connectivityManager.registerDefaultNetworkCallback(new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.connectivity.NetworkControllerImpl.6
            public Network mLastNetwork;
            public NetworkCapabilities mLastNetworkCapabilities;

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                NetworkCapabilities networkCapabilities2 = this.mLastNetworkCapabilities;
                boolean z = networkCapabilities2 != null && networkCapabilities2.hasCapability(16);
                boolean zHasCapability = networkCapabilities.hasCapability(16);
                if (network.equals(this.mLastNetwork) && zHasCapability == z) {
                    int[] iArrM6738$$Nest$mgetProcessedTransportTypes = NetworkControllerImpl.m6738$$Nest$mgetProcessedTransportTypes(NetworkControllerImpl.this, networkCapabilities);
                    Arrays.sort(iArrM6738$$Nest$mgetProcessedTransportTypes);
                    NetworkCapabilities networkCapabilities3 = this.mLastNetworkCapabilities;
                    int[] iArrM6738$$Nest$mgetProcessedTransportTypes2 = networkCapabilities3 != null ? NetworkControllerImpl.m6738$$Nest$mgetProcessedTransportTypes(NetworkControllerImpl.this, networkCapabilities3) : null;
                    if (iArrM6738$$Nest$mgetProcessedTransportTypes2 != null) {
                        Arrays.sort(iArrM6738$$Nest$mgetProcessedTransportTypes2);
                    }
                    if (Arrays.equals(iArrM6738$$Nest$mgetProcessedTransportTypes, iArrM6738$$Nest$mgetProcessedTransportTypes2)) {
                        return;
                    }
                }
                this.mLastNetwork = network;
                this.mLastNetworkCapabilities = networkCapabilities;
                NetworkControllerImpl.this.mLastDefaultNetworkCapabilities = networkCapabilities;
                String str = NetworkControllerImpl.SSDF.format(Long.valueOf(System.currentTimeMillis())) + ",onCapabilitiesChanged: network=" + network + ",networkCapabilities=" + networkCapabilities;
                NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
                String[] strArr = networkControllerImpl.mHistory;
                int i = networkControllerImpl.mHistoryIndex;
                strArr[i] = str;
                networkControllerImpl.mHistoryIndex = (i + 1) % 16;
                networkControllerImpl.updateConnectivity();
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                this.mLastNetwork = null;
                this.mLastNetworkCapabilities = null;
                NetworkControllerImpl.this.mLastDefaultNetworkCapabilities = null;
                String str = NetworkControllerImpl.SSDF.format(Long.valueOf(System.currentTimeMillis())) + ",onLost: network=" + network;
                NetworkControllerImpl networkControllerImpl = NetworkControllerImpl.this;
                String[] strArr = networkControllerImpl.mHistory;
                int i = networkControllerImpl.mHistoryIndex;
                strArr[i] = str;
                networkControllerImpl.mHistoryIndex = (i + 1) % 16;
                networkControllerImpl.updateConnectivity();
            }
        }, handler2);
        NetworkControllerImpl$$ExternalSyntheticLambda6 networkControllerImpl$$ExternalSyntheticLambda6 = new NetworkControllerImpl$$ExternalSyntheticLambda6();
        networkControllerImpl$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPhoneStateListener = networkControllerImpl$$ExternalSyntheticLambda6;
        dumpManager.registerNormalDumpable("NetworkController", this);
    }

    private MobileSignalController getDataController() {
        return getControllerWithSubId(this.mSubDefaults.getActiveDataSubId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserSetupComplete(boolean z) {
        Handler handler = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda7 networkControllerImpl$$ExternalSyntheticLambda7 = new NetworkControllerImpl$$ExternalSyntheticLambda7(0);
        networkControllerImpl$$ExternalSyntheticLambda7.f$0 = this;
        networkControllerImpl$$ExternalSyntheticLambda7.f$1 = z;
        VarHandle.storeStoreFence();
        handler.post(networkControllerImpl$$ExternalSyntheticLambda7);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        SignalCallback signalCallback = (SignalCallback) obj;
        signalCallback.setSubs(this.mCurrentSubscriptions);
        signalCallback.setIsAirplaneMode(new IconState(this.mAirplaneMode, R.drawable.stat_sys_airplane_mode, this.mContext.getString(R.string.accessibility_airplane_mode)));
        signalCallback.setNoSims(this.mHasNoSubs, this.mSimDetected);
        signalCallback.setConnectivityStatus(this.mNoDefaultNetwork, !this.mInetCondition, this.mNoNetworksAvailable);
        this.mWifiSignalController.notifyListeners(signalCallback);
        this.mEthernetSignalController.notifyListeners(signalCallback);
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            this.mMobileSignalControllers.valueAt(i).notifyListeners(signalCallback);
        }
        this.mCallbackHandler.obtainMessage(7, 1, 0, signalCallback).sendToTarget();
    }

    public final SubscriptionInfo addDemoModeSignalController(int i, int i2) {
        SubscriptionInfo subscriptionInfoBuild = new SubscriptionInfo.Builder().setId(i).setIccId("").setSimSlotIndex(i2).setDisplayName("").setCarrierName("").setDisplayNameSource(0).setIconTint(0).setNumber("").setDataRoaming(0).setIcon((Bitmap) null).setMcc("").setMnc("").setCountryIso("").setEmbedded(false).setNativeAccessRules((UiccAccessRule[]) null).setCardString("").setCardId(-1).setPortIndex(0).setUsageSetting(0).build();
        MobileSignalController mobileSignalControllerCreateMobileSignalController = this.mMobileFactory.createMobileSignalController(this.mConfig, this.mHasMobileDataFeature, this.mPhone.createForSubscriptionId(subscriptionInfoBuild.getSubscriptionId()), this, subscriptionInfoBuild, this.mSubDefaults, this.mReceiverHandler.getLooper());
        this.mMobileSignalControllers.put(i, mobileSignalControllerCreateMobileSignalController);
        ((MobileState) mobileSignalControllerCreateMobileSignalController.getState()).userSetup = true;
        return subscriptionInfoBuild;
    }

    @Override // com.android.systemui.demomode.DemoMode
    public final List demoCommands() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("network");
        return arrayList;
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) {
        if (this.mDemoModeController.isInDemoMode) {
            String string = bundle.getString("airplane");
            if (string != null) {
                this.mCallbackHandler.setIsAirplaneMode(new IconState(string.equals("show"), R.drawable.stat_sys_airplane_mode, this.mContext.getString(R.string.accessibility_airplane_mode)));
            }
            String string2 = bundle.getString("fully");
            if (string2 != null) {
                this.mDemoInetCondition = Boolean.parseBoolean(string2);
                BitSet bitSet = new BitSet();
                if (this.mDemoInetCondition) {
                    bitSet.set(this.mWifiSignalController.mTransportType);
                }
                this.mWifiSignalController.updateConnectivity(bitSet, bitSet);
                for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
                    MobileSignalController mobileSignalControllerValueAt = this.mMobileSignalControllers.valueAt(i);
                    if (this.mDemoInetCondition) {
                        bitSet.set(mobileSignalControllerValueAt.mTransportType);
                    }
                    mobileSignalControllerValueAt.updateConnectivity(bitSet, bitSet);
                }
            }
            String string3 = bundle.getString("sims");
            if (string3 != null) {
                int iConstrain = MathUtils.constrain(Integer.parseInt(string3), 1, 8);
                ArrayList arrayList = new ArrayList();
                if (iConstrain != this.mMobileSignalControllers.size()) {
                    this.mMobileSignalControllers.clear();
                    int activeSubscriptionInfoCountMax = this.mSubscriptionManager.getActiveSubscriptionInfoCountMax();
                    for (int i2 = activeSubscriptionInfoCountMax; i2 < activeSubscriptionInfoCountMax + iConstrain; i2++) {
                        arrayList.add(addDemoModeSignalController(i2, i2));
                    }
                    this.mCallbackHandler.setSubs(arrayList);
                    for (int i3 = 0; i3 < this.mMobileSignalControllers.size(); i3++) {
                        this.mMobileSignalControllers.get(this.mMobileSignalControllers.keyAt(i3)).notifyListeners();
                    }
                }
            }
            String string4 = bundle.getString("nosim");
            if (string4 != null) {
                boolean zEquals = string4.equals("show");
                this.mHasNoSubs = zEquals;
                this.mCallbackHandler.setNoSims(zEquals, this.mSimDetected);
            }
            String string5 = bundle.getString("mobile");
            if (string5 != null) {
                boolean zEquals2 = string5.equals("show");
                String string6 = bundle.getString("datatype");
                String string7 = bundle.getString("slot");
                int iConstrain2 = MathUtils.constrain(TextUtils.isEmpty(string7) ? 0 : Integer.parseInt(string7), 0, 8);
                String string8 = bundle.getString("carrierid");
                int i4 = TextUtils.isEmpty(string8) ? 0 : Integer.parseInt(string8);
                ArrayList arrayList2 = new ArrayList();
                while (this.mMobileSignalControllers.size() <= iConstrain2) {
                    int size = this.mMobileSignalControllers.size();
                    arrayList2.add(addDemoModeSignalController(size, size));
                }
                if (!arrayList2.isEmpty()) {
                    this.mCallbackHandler.setSubs(arrayList2);
                }
                MobileSignalController mobileSignalControllerValueAt2 = this.mMobileSignalControllers.valueAt(iConstrain2);
                if (i4 != 0) {
                    ((MobileState) mobileSignalControllerValueAt2.getState()).setCarrierId(i4);
                }
                ((MobileState) mobileSignalControllerValueAt2.getState()).dataSim = string6 != null;
                ((MobileState) mobileSignalControllerValueAt2.getState()).isDefault = string6 != null;
                ((MobileState) mobileSignalControllerValueAt2.getState()).dataConnected = string6 != null;
                if (string6 != null) {
                    ((MobileState) mobileSignalControllerValueAt2.getState()).iconGroup = string6.equals("1x") ? TelephonyIcons.ONE_X : string6.equals("3g") ? TelephonyIcons.THREE_G : string6.equals("4g") ? TelephonyIcons.FOUR_G : string6.equals("4g+") ? TelephonyIcons.FOUR_G_PLUS : string6.equals("5g") ? TelephonyIcons.NR_5G : string6.equals("5ge") ? TelephonyIcons.LTE_CA_5G_E : string6.equals("5g+") ? TelephonyIcons.NR_5G_PLUS : string6.equals("e") ? TelephonyIcons.E : string6.equals("g") ? TelephonyIcons.G : string6.equals("h") ? TelephonyIcons.H : string6.equals("h+") ? TelephonyIcons.H_PLUS : string6.equals("lte") ? TelephonyIcons.LTE : string6.equals("lte+") ? TelephonyIcons.LTE_PLUS : string6.equals("dis") ? TelephonyIcons.DATA_DISABLED : string6.equals("not") ? TelephonyIcons.NOT_DEFAULT_DATA : TelephonyIcons.UNKNOWN;
                }
                if (bundle.containsKey(StackedMobileIconViewModelImpl.COL_ROAMING)) {
                    ((MobileState) mobileSignalControllerValueAt2.getState()).roaming = "show".equals(bundle.getString(StackedMobileIconViewModelImpl.COL_ROAMING));
                }
                String string9 = bundle.getString("level");
                if (string9 != null) {
                    ((MobileState) mobileSignalControllerValueAt2.getState()).level = string9.equals("null") ? -1 : Math.min(Integer.parseInt(string9), CellSignalStrength.getNumSignalStrengthLevels());
                    ((MobileState) mobileSignalControllerValueAt2.getState()).connected = ((MobileState) mobileSignalControllerValueAt2.getState()).level >= 0;
                }
                if (bundle.containsKey("inflate")) {
                    for (int i5 = 0; i5 < this.mMobileSignalControllers.size(); i5++) {
                        this.mMobileSignalControllers.valueAt(i5).mInflateSignalStrengths = "true".equals(bundle.getString("inflate"));
                    }
                }
                String string10 = bundle.getString("activity");
                if (string10 != null) {
                    ((MobileState) mobileSignalControllerValueAt2.getState()).dataConnected = true;
                    string10.hashCode();
                    switch (string10) {
                        case "in":
                            mobileSignalControllerValueAt2.setActivity(1);
                            break;
                        case "out":
                            mobileSignalControllerValueAt2.setActivity(2);
                            break;
                        case "inout":
                            mobileSignalControllerValueAt2.setActivity(3);
                            break;
                        default:
                            mobileSignalControllerValueAt2.setActivity(0);
                            break;
                    }
                } else {
                    mobileSignalControllerValueAt2.setActivity(0);
                }
                ((MobileState) mobileSignalControllerValueAt2.getState()).enabled = zEquals2;
                mobileSignalControllerValueAt2.notifyListeners();
            }
            String string11 = bundle.getString("carriernetworkchange");
            if (string11 != null) {
                boolean zEquals3 = string11.equals("show");
                for (int i6 = 0; i6 < this.mMobileSignalControllers.size(); i6++) {
                    this.mMobileSignalControllers.valueAt(i6).setCarrierNetworkChangeMode(zEquals3);
                }
            }
        }
    }

    @VisibleForTesting
    public void doUpdateMobileControllers() {
        List<SubscriptionInfo> completeActiveSubscriptionInfoList = this.mSubscriptionManager.getCompleteActiveSubscriptionInfoList();
        if (completeActiveSubscriptionInfoList == null) {
            completeActiveSubscriptionInfoList = Collections.EMPTY_LIST;
        }
        if (completeActiveSubscriptionInfoList.size() == 2) {
            SubscriptionInfo subscriptionInfo = completeActiveSubscriptionInfoList.get(0);
            SubscriptionInfo subscriptionInfo2 = completeActiveSubscriptionInfoList.get(1);
            if (subscriptionInfo.getGroupUuid() != null && subscriptionInfo.getGroupUuid().equals(subscriptionInfo2.getGroupUuid()) && (subscriptionInfo.isOpportunistic() || subscriptionInfo2.isOpportunistic())) {
                if (CarrierConfigManager.getDefaultConfig().getBoolean("always_show_primary_signal_bar_in_opportunistic_network_boolean")) {
                    if (!subscriptionInfo.isOpportunistic()) {
                        subscriptionInfo = subscriptionInfo2;
                    }
                    completeActiveSubscriptionInfoList.remove(subscriptionInfo);
                } else {
                    if (subscriptionInfo.getSubscriptionId() == this.mActiveMobileDataSubscription) {
                        subscriptionInfo = subscriptionInfo2;
                    }
                    completeActiveSubscriptionInfoList.remove(subscriptionInfo);
                }
            }
        }
        if (hasCorrectMobileControllers(completeActiveSubscriptionInfoList)) {
            updateNoSims();
            return;
        }
        synchronized (this.mLock) {
            setCurrentSubscriptionsLocked(completeActiveSubscriptionInfoList);
        }
        updateNoSims();
        recalculateEmergency();
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        String strM;
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("NetworkController state:", "  mUserSetup=", printWriter);
        sbM.append(this.mUserSetup);
        printWriter.println(sbM.toString());
        printWriter.println("  - telephony ------");
        printWriter.print("  hasVoiceCallingFeature()=");
        printWriter.println(this.mPhone.getPhoneType() != 0);
        StringBuilder sbM2 = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mListening="), this.mListening, printWriter, "  mActiveMobileDataSubscription=");
        sbM2.append(this.mActiveMobileDataSubscription);
        printWriter.println(sbM2.toString());
        printWriter.println("  - connectivity ------");
        printWriter.print("  mConnectedTransports=");
        printWriter.println(this.mConnectedTransports);
        printWriter.print("  mValidatedTransports=");
        printWriter.println(this.mValidatedTransports);
        printWriter.print("  mInetCondition=");
        printWriter.println(this.mInetCondition);
        printWriter.print("  mAirplaneMode=");
        printWriter.println(this.mAirplaneMode);
        printWriter.print("  mHasNoSubs=");
        printWriter.println(this.mHasNoSubs);
        printWriter.print("  mSimDetected=");
        printWriter.println(this.mSimDetected);
        printWriter.print("  mLocale=");
        printWriter.println(this.mLocale);
        printWriter.print("  mIsEmergency=");
        printWriter.println(this.mIsEmergency);
        printWriter.print("  mEmergencySource=");
        int i = this.mEmergencySource;
        if (i > 300) {
            StringBuilder sb = new StringBuilder("ASSUMED_VOICE_CONTROLLER(");
            sb.append(i - 200);
            sb.append(") NO_SUB(");
            strM = SurfaceContainer$$ExternalSyntheticOutline0.m(i - 300, ")", sb);
        } else if (i > 200) {
            strM = "VOICE_CONTROLLER(" + (i - 200) + ")";
        } else if (i > 100) {
            strM = "FIRST_CONTROLLER(" + (i - 100) + ")";
        } else {
            strM = i == 0 ? "NO_CONTROLLERS" : "UNKNOWN_SOURCE";
        }
        printWriter.println(strM);
        printWriter.println("  - config ------");
        for (int i2 = 0; i2 < this.mMobileSignalControllers.size(); i2++) {
            this.mMobileSignalControllers.valueAt(i2).dump(printWriter);
        }
        this.mEthernetSignalController.dump(printWriter);
        AccessPointControllerImpl accessPointControllerImpl = this.mAccessPoints;
        accessPointControllerImpl.getClass();
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter);
        indentingPrintWriter.println("AccessPointControllerImpl:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("Callbacks: " + Arrays.toString(accessPointControllerImpl.mCallbacks.toArray()));
        indentingPrintWriter.println("WifiPickerTracker: " + accessPointControllerImpl.mWifiPickerTracker);
        if (accessPointControllerImpl.mWifiPickerTracker != null && !accessPointControllerImpl.mCallbacks.isEmpty()) {
            indentingPrintWriter.println("Connected: " + accessPointControllerImpl.mWifiPickerTracker.getConnectedWifiEntry());
            indentingPrintWriter.println("Other wifi entries: " + Arrays.toString(accessPointControllerImpl.mWifiPickerTracker.getWifiEntries().toArray()));
        } else if (accessPointControllerImpl.mWifiPickerTracker != null) {
            indentingPrintWriter.println("WifiPickerTracker not started, cannot get reliable entries");
        }
        indentingPrintWriter.decreaseIndent();
        CallbackHandler callbackHandler = this.mCallbackHandler;
        String[] strArr2 = callbackHandler.mHistory;
        printWriter.println("  - CallbackHandler -----");
        int i3 = 0;
        for (int i4 = 0; i4 < 64; i4++) {
            if (strArr2[i4] != null) {
                i3++;
            }
        }
        for (int i5 = callbackHandler.mHistoryIndex + 63; i5 >= (callbackHandler.mHistoryIndex + 64) - i3; i5 += -1) {
            printWriter.println("  Previous Callback(" + ((callbackHandler.mHistoryIndex + 64) - i5) + "): " + strArr2[i5 & 63]);
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.NetworkController
    public AccessPointController getAccessPointController() {
        return this.mAccessPoints;
    }

    public final MobileSignalController getControllerWithSubId(int i) {
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            if (DEBUG) {
                Log.e("NetworkController", "No data sim selected");
            }
            return this.mDefaultSignalController;
        }
        if (this.mMobileSignalControllers.indexOfKey(i) >= 0) {
            return this.mMobileSignalControllers.get(i);
        }
        if (DEBUG) {
            WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(i, "Cannot find controller for data sub: ", "NetworkController");
        }
        return this.mDefaultSignalController;
    }

    @Override // com.android.systemui.statusbar.connectivity.NetworkController
    public DataSaverController getDataSaverController() {
        return this.mDataSaverController;
    }

    public NetworkCapabilities getDefaultNetworkCapabilities() {
        return this.mLastDefaultNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.connectivity.NetworkController
    public DataUsageController getMobileDataController() {
        return this.mDataUsageController;
    }

    @Override // com.android.systemui.statusbar.connectivity.NetworkController, com.android.settingslib.net.DataUsageController.NetworkNameProvider
    public String getMobileDataNetworkName() {
        MobileSignalController dataController = getDataController();
        return dataController != null ? ((MobileState) dataController.getState()).networkNameData : "";
    }

    @Override // com.android.systemui.statusbar.connectivity.NetworkController
    public int getNumberSubscriptions() {
        return this.mMobileSignalControllers.size();
    }

    @VisibleForTesting
    public void handleConfigurationChanged() {
        updateMobileControllers();
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            this.mMobileSignalControllers.valueAt(i).setConfiguration(this.mConfig);
        }
        refreshLocale();
    }

    @VisibleForTesting
    public boolean hasCorrectMobileControllers(List<SubscriptionInfo> list) {
        if (list.size() != this.mMobileSignalControllers.size()) {
            return false;
        }
        Iterator<SubscriptionInfo> it = list.iterator();
        while (it.hasNext()) {
            if (this.mMobileSignalControllers.indexOfKey(it.next().getSubscriptionId()) < 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean hasWifiInternet() {
        WifiState wifiState = (WifiState) this.mWifiSignalController.mCurrentState;
        return wifiState.connected && wifiState.inetCondition == 1;
    }

    public final boolean isDataControllerDisabled() {
        MobileSignalController dataController = getDataController();
        if (dataController == null) {
            return false;
        }
        return dataController.isDataDisabled();
    }

    public final boolean isEmergencyOnly() {
        if (this.mMobileSignalControllers.size() == 0) {
            this.mEmergencySource = 0;
            ServiceState serviceState = this.mLastServiceState;
            return serviceState != null && serviceState.isEmergencyOnly();
        }
        int defaultVoiceSubId = this.mSubDefaults.getDefaultVoiceSubId();
        if (!SubscriptionManager.isValidSubscriptionId(defaultVoiceSubId)) {
            for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
                MobileSignalController mobileSignalControllerValueAt = this.mMobileSignalControllers.valueAt(i);
                if (!((MobileState) mobileSignalControllerValueAt.getState()).isEmergency) {
                    this.mEmergencySource = mobileSignalControllerValueAt.mSubscriptionInfo.getSubscriptionId() + 100;
                    if (DEBUG) {
                        ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("Found emergency "), mobileSignalControllerValueAt.mTag, "NetworkController");
                    }
                    return false;
                }
            }
        }
        if (this.mMobileSignalControllers.indexOfKey(defaultVoiceSubId) >= 0) {
            this.mEmergencySource = defaultVoiceSubId + 200;
            if (DEBUG) {
                ExifInterface$$ExternalSyntheticOutline1.m(defaultVoiceSubId, "Getting emergency from ", "NetworkController");
            }
            return ((MobileState) this.mMobileSignalControllers.get(defaultVoiceSubId).getState()).isEmergency;
        }
        if (this.mMobileSignalControllers.size() != 1) {
            if (DEBUG) {
                WindowAreaControllerImpl$RearDisplayPresentationSessionConsumer$$ExternalSyntheticOutline0.m(defaultVoiceSubId, "Cannot find controller for voice sub: ", "NetworkController");
            }
            this.mEmergencySource = defaultVoiceSubId + 300;
            return true;
        }
        this.mEmergencySource = this.mMobileSignalControllers.keyAt(0) + 400;
        if (DEBUG) {
            Log.d("NetworkController", "Getting assumed emergency from " + this.mMobileSignalControllers.keyAt(0));
        }
        return ((MobileState) this.mMobileSignalControllers.valueAt(0).getState()).isEmergency;
    }

    public final boolean isMobileDataNetworkInService() {
        MobileSignalController dataController = getDataController();
        return dataController != null && Utils.isInService(((MobileState) dataController.mCurrentState).serviceState);
    }

    @VisibleForTesting
    public boolean isUserSetup() {
        return this.mUserSetup;
    }

    public final void notifyAllListeners() {
        notifyListeners$1();
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            this.mMobileSignalControllers.valueAt(i).notifyListeners();
        }
        this.mWifiSignalController.notifyListeners();
        this.mEthernetSignalController.notifyListeners();
    }

    public final void notifyListeners$1() {
        this.mCallbackHandler.setIsAirplaneMode(new IconState(this.mAirplaneMode, R.drawable.stat_sys_airplane_mode, this.mContext.getString(R.string.accessibility_airplane_mode)));
        this.mCallbackHandler.setNoSims(this.mHasNoSubs, this.mSimDetected);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        if (DEBUG) {
            Log.d("NetworkController", "Exiting demo mode");
        }
        updateMobileControllers();
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            MobileSignalController mobileSignalControllerValueAt = this.mMobileSignalControllers.valueAt(i);
            mobileSignalControllerValueAt.mCurrentState.copyFrom(mobileSignalControllerValueAt.mLastState);
        }
        WifiSignalController wifiSignalController = this.mWifiSignalController;
        wifiSignalController.mCurrentState.copyFrom(wifiSignalController.mLastState);
        this.mReceiverHandler.post(this.mRegisterListeners);
        notifyAllListeners();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        if (DEBUG) {
            Log.d("NetworkController", "Entering demo mode");
        }
        this.mListening = false;
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            this.mMobileSignalControllers.valueAt(i).unregisterListener();
        }
        this.mSubscriptionManager.removeOnSubscriptionsChangedListener(this.mSubscriptionListener);
        this.mBroadcastDispatcher.unregisterReceiver(this);
        this.mDemoInetCondition = this.mInetCondition;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003e  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceive(android.content.Context r6, android.content.Intent r7) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.connectivity.NetworkControllerImpl.onReceive(android.content.Context, android.content.Intent):void");
    }

    public final void pushConnectivityToSignals() {
        for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
            this.mMobileSignalControllers.valueAt(i).updateConnectivity(this.mConnectedTransports, this.mValidatedTransports);
        }
        this.mWifiSignalController.updateConnectivity(this.mConnectedTransports, this.mValidatedTransports);
        EthernetSignalController ethernetSignalController = this.mEthernetSignalController;
        BitSet bitSet = this.mConnectedTransports;
        BitSet bitSet2 = this.mValidatedTransports;
        ConnectivityState connectivityState = ethernetSignalController.mCurrentState;
        int i2 = ethernetSignalController.mTransportType;
        connectivityState.connected = bitSet.get(i2);
        connectivityState.inetCondition = bitSet2.get(i2) ? 1 : 0;
        ethernetSignalController.notifyListenersIfNecessary();
    }

    public final void recalculateEmergency() {
        boolean zIsEmergencyOnly = isEmergencyOnly();
        this.mIsEmergency = zIsEmergencyOnly;
        this.mCallbackHandler.setEmergencyCallsOnly(zIsEmergencyOnly);
    }

    public final void refreshLocale() {
        Locale locale = this.mContext.getResources().getConfiguration().locale;
        if (locale.equals(this.mLocale)) {
            return;
        }
        this.mLocale = locale;
        WifiStatusTracker wifiStatusTracker = this.mWifiSignalController.mWifiTracker;
        wifiStatusTracker.updateStatusLabel();
        Handler handler = wifiStatusTracker.mMainThreadHandler;
        WifiStatusTracker$$ExternalSyntheticLambda0 wifiStatusTracker$$ExternalSyntheticLambda0 = new WifiStatusTracker$$ExternalSyntheticLambda0(0);
        wifiStatusTracker$$ExternalSyntheticLambda0.f$0 = wifiStatusTracker;
        VarHandle.storeStoreFence();
        handler.post(wifiStatusTracker$$ExternalSyntheticLambda0);
        notifyAllListeners();
    }

    @VisibleForTesting
    public void registerListeners() {
        int i = 0;
        for (int i2 = 0; i2 < this.mMobileSignalControllers.size(); i2++) {
            this.mMobileSignalControllers.valueAt(i2).registerListener();
        }
        if (this.mSubscriptionListener == null) {
            this.mSubscriptionListener = new SubListener(this.mBgLooper);
        }
        this.mSubscriptionManager.addOnSubscriptionsChangedListener(this.mSubscriptionListener);
        TelephonyListenerManager telephonyListenerManager = this.mTelephonyListenerManager;
        telephonyListenerManager.mTelephonyCallback.mActiveDataSubscriptionIdListeners.add(this.mPhoneStateListener);
        telephonyListenerManager.updateListening();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.telephony.action.CARRIER_CONFIG_CHANGED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.intent.action.AIRPLANE_MODE");
        intentFilter.addAction("android.intent.action.SERVICE_STATE");
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.intent.action.ACTION_DEFAULT_VOICE_SUBSCRIPTION_CHANGED");
        intentFilter.addAction("android.telephony.action.SERVICE_PROVIDERS_UPDATED");
        intentFilter.addAction("android.telephony.action.SUBSCRIPTION_CARRIER_IDENTITY_CHANGED");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.setPriority(1000);
        this.mBroadcastDispatcher.registerReceiverWithHandler(this, intentFilter, this.mReceiverHandler);
        this.mListening = true;
        Handler handler = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda2 = new NetworkControllerImpl$$ExternalSyntheticLambda2(1);
        networkControllerImpl$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        handler.post(networkControllerImpl$$ExternalSyntheticLambda2);
        Handler handler2 = this.mReceiverHandler;
        WifiSignalController wifiSignalController = this.mWifiSignalController;
        Objects.requireNonNull(wifiSignalController);
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda22 = new NetworkControllerImpl$$ExternalSyntheticLambda2(6);
        networkControllerImpl$$ExternalSyntheticLambda22.f$0 = wifiSignalController;
        VarHandle.storeStoreFence();
        handler2.post(networkControllerImpl$$ExternalSyntheticLambda22);
        Handler handler3 = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda23 = new NetworkControllerImpl$$ExternalSyntheticLambda2(i);
        networkControllerImpl$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        handler3.post(networkControllerImpl$$ExternalSyntheticLambda23);
        updateMobileControllers();
        Handler handler4 = this.mReceiverHandler;
        NetworkControllerImpl$$ExternalSyntheticLambda2 networkControllerImpl$$ExternalSyntheticLambda24 = new NetworkControllerImpl$$ExternalSyntheticLambda2(3);
        networkControllerImpl$$ExternalSyntheticLambda24.f$0 = this;
        VarHandle.storeStoreFence();
        handler4.post(networkControllerImpl$$ExternalSyntheticLambda24);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbackHandler.obtainMessage(7, 0, 0, (SignalCallback) obj).sendToTarget();
    }

    @GuardedBy({"mLock"})
    @VisibleForTesting
    public void setCurrentSubscriptionsLocked(List<SubscriptionInfo> list) {
        SparseArray<MobileSignalController> sparseArray;
        Collections.sort(list, new AnonymousClass7());
        Locale locale = Locale.US;
        List list2 = this.mCurrentSubscriptions;
        Log.i("NetworkController", "Subscriptions changed: ".concat(String.format(locale, "old=%s, new=%s", list2 != null ? (List) list2.stream().map(new NetworkControllerImpl$$ExternalSyntheticLambda8()).collect(Collectors.toList()) : null, list != null ? (List) list.stream().map(new NetworkControllerImpl$$ExternalSyntheticLambda8()).collect(Collectors.toList()) : null)));
        this.mCurrentSubscriptions = list;
        SparseArray sparseArray2 = new SparseArray();
        int i = 0;
        while (true) {
            int size = this.mMobileSignalControllers.size();
            sparseArray = this.mMobileSignalControllers;
            if (i >= size) {
                break;
            }
            sparseArray2.put(sparseArray.keyAt(i), this.mMobileSignalControllers.valueAt(i));
            i++;
        }
        sparseArray.clear();
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            int subscriptionId = list.get(i2).getSubscriptionId();
            if (sparseArray2.indexOfKey(subscriptionId) < 0 || ((MobileSignalController) sparseArray2.get(subscriptionId)).mSubscriptionInfo.getSimSlotIndex() != list.get(i2).getSimSlotIndex()) {
                MobileSignalController mobileSignalControllerCreateMobileSignalController = this.mMobileFactory.createMobileSignalController(this.mConfig, this.mHasMobileDataFeature, this.mPhone.createForSubscriptionId(subscriptionId), this, list.get(i2), this.mSubDefaults, this.mReceiverHandler.getLooper());
                if (LogUtil.getNormalDebug()) {
                    MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(subscriptionId, "create mobile signal controller subId = ", LogUtil.TAG_STATUSBAR, "NetworkController");
                }
                mobileSignalControllerCreateMobileSignalController.setUserSetupComplete(this.mUserSetup);
                this.mMobileSignalControllers.put(subscriptionId, mobileSignalControllerCreateMobileSignalController);
                if (list.get(i2).getSimSlotIndex() == 0) {
                    this.mDefaultSignalController = mobileSignalControllerCreateMobileSignalController;
                }
                if (this.mListening) {
                    mobileSignalControllerCreateMobileSignalController.registerListener();
                }
            } else {
                if (LogUtil.getNormalDebug()) {
                    MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(subscriptionId, "update mobile signal controller subId = ", LogUtil.TAG_STATUSBAR, "NetworkController");
                }
                ((MobileSignalController) sparseArray2.get(subscriptionId)).mSubscriptionInfo = list.get(i2);
                this.mMobileSignalControllers.put(subscriptionId, (MobileSignalController) sparseArray2.get(subscriptionId));
                sparseArray2.remove(subscriptionId);
            }
        }
        if (this.mListening) {
            for (int i3 = 0; i3 < sparseArray2.size(); i3++) {
                int iKeyAt = sparseArray2.keyAt(i3);
                if (sparseArray2.get(iKeyAt) == this.mDefaultSignalController) {
                    this.mDefaultSignalController = null;
                }
                ((MobileSignalController) sparseArray2.get(iKeyAt)).unregisterListener();
            }
        }
        this.mCallbackHandler.setSubs(list);
        notifyAllListeners();
        pushConnectivityToSignals();
        updateAirplaneMode(true);
    }

    @VisibleForTesting
    public void setNoNetworksAvailable(boolean z) {
        this.mNoNetworksAvailable = z;
    }

    @Override // com.android.systemui.statusbar.connectivity.NetworkController
    public void setWifiEnabled(boolean z) {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_STATUSBAR, "NetworkController", "setWifiEnabled :" + z + ", start");
        }
        NetworkControllerImpl$$ExternalSyntheticLambda7 networkControllerImpl$$ExternalSyntheticLambda7 = new NetworkControllerImpl$$ExternalSyntheticLambda7(1);
        networkControllerImpl$$ExternalSyntheticLambda7.f$0 = this;
        networkControllerImpl$$ExternalSyntheticLambda7.f$1 = z;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(networkControllerImpl$$ExternalSyntheticLambda7);
    }

    public final void updateAirplaneMode(boolean z) {
        boolean z2 = Settings.Global.getInt(this.mContext.getContentResolver(), QsSettingsValueProxy.AIRPLANE_MODE_ON, 0) == 1;
        if (z2 != this.mAirplaneMode || z) {
            this.mAirplaneMode = z2;
            for (int i = 0; i < this.mMobileSignalControllers.size(); i++) {
                this.mMobileSignalControllers.valueAt(i).setAirplaneMode(this.mAirplaneMode);
            }
            notifyListeners$1();
        }
    }

    public final void updateConnectivity() {
        this.mConnectedTransports.clear();
        this.mValidatedTransports.clear();
        NetworkCapabilities networkCapabilities = this.mLastDefaultNetworkCapabilities;
        boolean z = false;
        if (networkCapabilities != null) {
            for (int i : networkCapabilities.getTransportTypes()) {
                if (i == 0 || i == 1 || i == 3) {
                    if (i != 0 || VcnUtils.getWifiInfoFromVcnCaps(this.mConnectivityManager, this.mLastDefaultNetworkCapabilities) == null) {
                        this.mConnectedTransports.set(i);
                        if (this.mLastDefaultNetworkCapabilities.hasCapability(16)) {
                            this.mValidatedTransports.set(i);
                        }
                    } else {
                        this.mConnectedTransports.set(1);
                        if (this.mLastDefaultNetworkCapabilities.hasCapability(16)) {
                            this.mValidatedTransports.set(1);
                        }
                    }
                }
            }
        }
        if (this.mForceCellularValidated) {
            this.mValidatedTransports.set(0);
        }
        if (CHATTY) {
            Log.d("NetworkController", "updateConnectivity: mConnectedTransports=" + this.mConnectedTransports);
            Log.d("NetworkController", "updateConnectivity: mValidatedTransports=" + this.mValidatedTransports);
        }
        this.mInetCondition = this.mValidatedTransports.get(0) || this.mValidatedTransports.get(1) || this.mValidatedTransports.get(3);
        pushConnectivityToSignals();
        if (!this.mConnectedTransports.get(0) && !this.mConnectedTransports.get(1) && !this.mConnectedTransports.get(3)) {
            z = true;
        }
        this.mNoDefaultNetwork = z;
        this.mCallbackHandler.setConnectivityStatus(z, !this.mInetCondition, this.mNoNetworksAvailable);
    }

    public final void updateMobileControllers() {
        if (this.mListening) {
            doUpdateMobileControllers();
        }
    }

    @VisibleForTesting
    public void updateNoSims() {
        boolean z = false;
        boolean z2 = this.mHasMobileDataFeature && this.mMobileSignalControllers.size() == 0;
        int activeModemCount = this.mPhone.getActiveModemCount();
        int i = 0;
        while (true) {
            if (i < activeModemCount) {
                int simState = this.mPhone.getSimState(i);
                if (simState != 1 && simState != 0) {
                    z = true;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        if (z2 == this.mHasNoSubs && z == this.mSimDetected) {
            return;
        }
        this.mHasNoSubs = z2;
        this.mSimDetected = z;
        this.mCallbackHandler.setNoSims(z2, z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.NetworkControllerImpl$2, reason: invalid class name */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ NetworkControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            NetworkControllerImpl networkControllerImpl = this.this$0;
            AccessPointControllerImpl accessPointControllerImpl = networkControllerImpl.mAccessPoints;
            accessPointControllerImpl.mCurrentUser = i;
            WifiPickerTracker wifiPickerTracker = accessPointControllerImpl.mWifiPickerTracker;
            if (wifiPickerTracker != null) {
                wifiPickerTracker.close();
            }
            accessPointControllerImpl.mWifiPickerTracker = accessPointControllerImpl.mWifiPickerTrackerFactory.create(accessPointControllerImpl.mContext.createContextAsUser(UserHandle.of(i), 0), accessPointControllerImpl.mLifecycle, accessPointControllerImpl, "AccessPointController");
            networkControllerImpl.updateConnectivity();
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    public NetworkControllerImpl(Context context, Looper looper, Executor executor, SubscriptionManager subscriptionManager, CallbackHandler callbackHandler, DeviceProvisionedController deviceProvisionedController, BroadcastDispatcher broadcastDispatcher, UserTracker userTracker, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, TelephonyListenerManager telephonyListenerManager, @Nullable WifiManager wifiManager, AccessPointControllerImpl accessPointControllerImpl, StatusBarPipelineFlags statusBarPipelineFlags, DemoModeController demoModeController, CarrierConfigTracker carrierConfigTracker, WifiStatusTrackerFactory wifiStatusTrackerFactory, MobileSignalControllerFactory mobileSignalControllerFactory, Handler handler, DumpManager dumpManager, InternetDialogManager internetDialogManager, LogBuffer logBuffer, ShadeModeInteractor shadeModeInteractor) {
        this(context, connectivityManager, telephonyManager, telephonyListenerManager, wifiManager, subscriptionManager, MobileMappings.Config.readConfig(context), looper, executor, callbackHandler, accessPointControllerImpl, statusBarPipelineFlags, new DataUsageController(context), new MobileStatusTracker.SubscriptionDefaults(), deviceProvisionedController, broadcastDispatcher, userTracker, demoModeController, carrierConfigTracker, wifiStatusTrackerFactory, mobileSignalControllerFactory, handler, dumpManager, logBuffer, shadeModeInteractor);
        this.mReceiverHandler.post(this.mRegisterListeners);
    }
}
