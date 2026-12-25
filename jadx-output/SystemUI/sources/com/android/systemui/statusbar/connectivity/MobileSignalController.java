package com.android.systemui.statusbar.connectivity;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.PersistableBundle;
import android.provider.Settings;
import android.telephony.CarrierConfigManager;
import android.telephony.CellSignalStrength;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.Html;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.slice.widget.RowView$$ExternalSyntheticOutline0;
import com.android.internal.annotations.VisibleForTesting;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.settingslib.SignalIcon$IconGroup;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.settingslib.graph.SignalDrawable;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.MobileStatusTracker;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.R;
import com.android.systemui.authentication.shared.model.AuthenticationResultModel$$ExternalSyntheticOutline0;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpsysTableLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.shared.bubbles.logging.BubbleEventHistoryLogger;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MobileSignalController extends SignalController {
    public static final SimpleDateFormat SSDF = new SimpleDateFormat(BubbleEventHistoryLogger.DATE_FORMAT);
    public MobileMappings.Config mConfig;
    public SignalIcon$MobileIconGroup mDefaultIcons;
    public final MobileStatusTracker.SubscriptionDefaults mDefaults;

    @VisibleForTesting
    boolean mInflateSignalStrengths;
    public final JavaAdapter mJavaAdapter;
    public boolean mLastLoggedActivityIn;
    public boolean mLastLoggedActivityOut;
    public boolean mLastLoggedDataDisabled;
    public boolean mLastLoggedDataSim;
    public int mLastLoggedDataState;
    public String mLastLoggedIconKey;
    public boolean mLastLoggedInService;
    public int mLastLoggedLevel;
    public boolean mLastLoggedRoaming;
    public Job mListenForCarrierId;
    public Job mListenForDataEnable;
    public final AnonymousClass1 mMobileCallback;
    public final MobileConnectionRepository mMobileConnectionRepository;
    public final MobileMappingsProxy mMobileMappingsProxy;
    public final String[] mMobileStatusHistory;
    public int mMobileStatusHistoryIndex;

    @VisibleForTesting
    final MobileStatusTracker mMobileStatusTracker;
    public final String mNetworkNameDefault;
    public final String mNetworkNameSeparator;
    public Map mNetworkToIconLookup;
    public final AnonymousClass2 mObserver;
    public final TelephonyManager mPhone;
    public SubscriptionInfo mSubscriptionInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.connectivity.MobileSignalController$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements MobileStatusTracker.Callback {
        public String mLastStatus;
        public /* synthetic */ MobileSignalController this$0;

        public final void onMobileStatusChanged(boolean z, MobileStatusTracker.MobileStatus mobileStatus) {
            MobileSignalController mobileSignalController = this.this$0;
            String string = mobileStatus.toString();
            if (!string.equals(this.mLastStatus)) {
                this.mLastStatus = string;
                String str = MobileSignalController.SSDF.format(Long.valueOf(System.currentTimeMillis())) + "," + string;
                String[] strArr = mobileSignalController.mMobileStatusHistory;
                int i = mobileSignalController.mMobileStatusHistoryIndex;
                strArr[i] = str;
                mobileSignalController.mMobileStatusHistoryIndex = (i + 1) % 64;
            }
            boolean z2 = mobileSignalController.mLastLoggedActivityIn;
            boolean z3 = mobileStatus.activityIn;
            if (z2 != z3 || mobileSignalController.mLastLoggedActivityOut != mobileStatus.activityOut || mobileSignalController.mLastLoggedDataSim != mobileStatus.dataSim || mobileSignalController.mLastLoggedDataState != mobileStatus.dataState) {
                mobileSignalController.mLastLoggedActivityIn = z3;
                mobileSignalController.mLastLoggedActivityOut = mobileStatus.activityOut;
                mobileSignalController.mLastLoggedDataSim = mobileStatus.dataSim;
                mobileSignalController.mLastLoggedDataState = mobileStatus.dataState;
                if (LogUtil.getNormalDebug()) {
                    String str2 = mobileSignalController.mTag;
                    StringBuilder sbM = RowView$$ExternalSyntheticOutline0.m("onMobileStatusChanged= updateTelephony=", " activityIn=", z);
                    sbM.append(mobileStatus.activityIn);
                    sbM.append(" activityOut=");
                    sbM.append(mobileStatus.activityOut);
                    sbM.append(" dataSim=");
                    sbM.append(mobileStatus.dataSim);
                    sbM.append(" dataState=");
                    ClipboardOverlayView$$ExternalSyntheticOutline0.m(mobileStatus.dataState, LogUtil.TAG_STATUSBAR, str2, sbM);
                }
            }
            ((MobileState) mobileSignalController.mCurrentState).setFromMobileStatus(mobileStatus);
            if (z) {
                mobileSignalController.updateTelephony();
            } else {
                mobileSignalController.notifyListenersIfNecessary();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [com.android.systemui.statusbar.connectivity.MobileSignalController$2] */
    public MobileSignalController(Context context, MobileMappings.Config config, boolean z, TelephonyManager telephonyManager, CallbackHandler callbackHandler, NetworkControllerImpl networkControllerImpl, MobileMappingsProxy mobileMappingsProxy, SubscriptionInfo subscriptionInfo, MobileStatusTracker.SubscriptionDefaults subscriptionDefaults, Looper looper, MobileConnectionsRepository mobileConnectionsRepository, JavaAdapter javaAdapter, MobileStatusTrackerFactory mobileStatusTrackerFactory) {
        super("MobileSignalController(" + subscriptionInfo.getSubscriptionId() + ")", context, 0, callbackHandler, networkControllerImpl);
        this.mInflateSignalStrengths = false;
        this.mListenForDataEnable = null;
        this.mListenForCarrierId = null;
        this.mLastLoggedLevel = Integer.MIN_VALUE;
        this.mLastLoggedDataState = Integer.MIN_VALUE;
        this.mMobileStatusHistory = new String[64];
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfig = config;
        this.mPhone = telephonyManager;
        this.mDefaults = subscriptionDefaults;
        this.mSubscriptionInfo = subscriptionInfo;
        this.mMobileMappingsProxy = mobileMappingsProxy;
        this.mNetworkNameSeparator = getTextIfExists(R.string.status_bar_network_name_separator).toString();
        String string = getTextIfExists(android.R.string.mobile_provisioning_apn).toString();
        this.mNetworkNameDefault = string;
        this.mNetworkToIconLookup = mobileMappingsProxy.mapIconSets(this.mConfig);
        this.mDefaultIcons = mobileMappingsProxy.getDefaultIcons(this.mConfig);
        string = subscriptionInfo.getCarrierName() != null ? subscriptionInfo.getCarrierName().toString() : string;
        MobileState mobileState = (MobileState) this.mLastState;
        MobileState mobileState2 = (MobileState) this.mCurrentState;
        mobileState2.networkName = string;
        mobileState.networkName = string;
        mobileState2.networkNameData = string;
        mobileState.networkNameData = string;
        mobileState2.enabled = z;
        mobileState.enabled = z;
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = this.mDefaultIcons;
        mobileState2.iconGroup = signalIcon$MobileIconGroup;
        mobileState.iconGroup = signalIcon$MobileIconGroup;
        this.mObserver = new ContentObserver(new Handler(looper)) { // from class: com.android.systemui.statusbar.connectivity.MobileSignalController.2
            @Override // android.database.ContentObserver
            public final void onChange(boolean z2) {
                MobileSignalController.this.updateTelephony();
            }
        };
        this.mMobileStatusTracker = mobileStatusTrackerFactory.createTracker(anonymousClass1);
        this.mMobileConnectionRepository = mobileConnectionsRepository.getRepoForSubId(this.mSubscriptionInfo.getSubscriptionId());
        this.mJavaAdapter = javaAdapter;
    }

    private int getNumLevels() {
        return this.mInflateSignalStrengths ? CellSignalStrength.getNumSignalStrengthLevels() + 1 : CellSignalStrength.getNumSignalStrengthLevels();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public final ConnectivityState cleanState() {
        return new MobileState(null, null, false, false, false, false, false, false, false, false, 0, false);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public final void dump(PrintWriter printWriter) {
        String[] strArr;
        super.dump(printWriter);
        printWriter.println("  mSubscription=" + this.mSubscriptionInfo + ",");
        printWriter.println("  mInflateSignalStrengths=" + this.mInflateSignalStrengths + ",");
        printWriter.println("  isDataDisabled=" + isDataDisabled() + ",");
        printWriter.println("  mNetworkToIconLookup=" + this.mNetworkToIconLookup + ",");
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m(new StringBuilder("  mMobileStatusTracker.isListening="), this.mMobileStatusTracker.mListening, printWriter, "  mCurrentState=");
        ConnectivityState connectivityState = this.mCurrentState;
        sbM.append(connectivityState);
        sbM.append(",");
        printWriter.println(sbM.toString());
        printWriter.println("  MobileStatusHistory");
        int i = 0;
        int i2 = 0;
        while (true) {
            strArr = this.mMobileStatusHistory;
            if (i >= 64) {
                break;
            }
            if (strArr[i] != null) {
                i2++;
            }
            i++;
        }
        for (int i3 = this.mMobileStatusHistoryIndex + 63; i3 >= (this.mMobileStatusHistoryIndex + 64) - i2; i3 += -1) {
            printWriter.println("  Previous MobileStatus(" + ((this.mMobileStatusHistoryIndex + 64) - i3) + "): " + strArr[i3 & 63]);
        }
        ArrayList arrayList = new ArrayList();
        List<ConnectivityState> orderedHistory = getOrderedHistory();
        for (int i4 = 0; i4 < orderedHistory.size(); i4++) {
            arrayList.add(orderedHistory.get(i4).tableData());
        }
        new DumpsysTableLogger(this.mTag, connectivityState.tableColumns(), arrayList).printTableData(printWriter);
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public int getCurrentIconId() {
        MobileState mobileState = (MobileState) this.mCurrentState;
        SignalIcon$IconGroup signalIcon$IconGroup = mobileState.iconGroup;
        if (signalIcon$IconGroup == TelephonyIcons.CARRIER_NETWORK_CHANGE) {
            int numLevels = getNumLevels();
            int i = SignalDrawable.$r8$clinit;
            return (numLevels << 8) | 196608;
        }
        if (!mobileState.connected) {
            if (mobileState.enabled) {
                return SignalDrawable.getState(0, getNumLevels(), true);
            }
            return 0;
        }
        int i2 = mobileState.level;
        if (this.mInflateSignalStrengths) {
            i2++;
        }
        return SignalDrawable.getState(i2, getNumLevels(), (mobileState.userSetup && (signalIcon$IconGroup == TelephonyIcons.DATA_DISABLED || (signalIcon$IconGroup == TelephonyIcons.NOT_DEFAULT_DATA && mobileState.defaultDataOff))) || (mobileState.inetCondition == 0));
    }

    public String getNetworkNameForCarrierWiFi() {
        return this.mPhone.getSimOperatorName();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public int getQsCurrentIconId() {
        return getCurrentIconId();
    }

    public final void handleBroadcast(Intent intent) {
        String action = intent.getAction();
        boolean zEquals = action.equals("android.telephony.action.SERVICE_PROVIDERS_UPDATED");
        ConnectivityState connectivityState = this.mCurrentState;
        if (!zEquals) {
            if (!action.equals("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED")) {
                if (action.equals("android.telephony.action.SUBSCRIPTION_CARRIER_IDENTITY_CHANGED")) {
                    ((MobileState) connectivityState).setCarrierId(intent.getIntExtra("android.telephony.extra.CARRIER_ID", -1));
                    return;
                }
                return;
            } else {
                int activeDataSubId = this.mDefaults.getActiveDataSubId();
                if (SubscriptionManager.isValidSubscriptionId(activeDataSubId)) {
                    ((MobileState) connectivityState).dataSim = activeDataSubId == this.mSubscriptionInfo.getSubscriptionId();
                } else {
                    ((MobileState) connectivityState).dataSim = true;
                }
                notifyListenersIfNecessary();
                return;
            }
        }
        boolean booleanExtra = intent.getBooleanExtra("android.telephony.extra.SHOW_SPN", false);
        String stringExtra = intent.getStringExtra("android.telephony.extra.SPN");
        String stringExtra2 = intent.getStringExtra("android.telephony.extra.DATA_SPN");
        boolean booleanExtra2 = intent.getBooleanExtra("android.telephony.extra.SHOW_PLMN", false);
        String stringExtra3 = intent.getStringExtra("android.telephony.extra.PLMN");
        if (SignalController.CHATTY) {
            StringBuilder sbM = AuthenticationResultModel$$ExternalSyntheticOutline0.m("updateNetworkName showSpn=", " spn=", stringExtra, booleanExtra, " dataSpn=");
            DeviceSettingItem$$ExternalSyntheticOutline0.m(stringExtra2, " showPlmn=", " plmn=", sbM, booleanExtra2);
            ExifInterface$$ExternalSyntheticOutline1.m(sbM, stringExtra3, "CarrierLabel");
        }
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        if (booleanExtra2 && stringExtra3 != null) {
            sb.append(stringExtra3);
            sb2.append(stringExtra3);
        }
        String str = this.mNetworkNameSeparator;
        if (booleanExtra && stringExtra != null) {
            if (sb.length() != 0) {
                sb.append(str);
            }
            sb.append(stringExtra);
        }
        int length = sb.length();
        String str2 = this.mNetworkNameDefault;
        if (length != 0) {
            ((MobileState) connectivityState).networkName = sb.toString();
        } else {
            ((MobileState) connectivityState).networkName = str2;
        }
        if (booleanExtra && stringExtra2 != null) {
            if (sb2.length() != 0) {
                sb2.append(str);
            }
            sb2.append(stringExtra2);
        }
        if (sb2.length() != 0) {
            ((MobileState) connectivityState).networkNameData = sb2.toString();
        } else {
            ((MobileState) connectivityState).networkNameData = str2;
        }
        notifyListenersIfNecessary();
    }

    public final boolean isDataDisabled() {
        return !((Boolean) this.mMobileConnectionRepository.getDataEnabled().getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.connectivity.SignalController
    public final void notifyListeners(SignalCallback signalCallback) {
        IconState iconState;
        String str;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        SignalIcon$IconGroup signalIcon$IconGroup;
        int subscriptionId = this.mSubscriptionInfo.getSubscriptionId();
        WifiState wifiState = (WifiState) this.mNetworkController.mWifiSignalController.mCurrentState;
        if (wifiState.isDefault && wifiState.isCarrierMerged && wifiState.subId == subscriptionId) {
            return;
        }
        SignalIcon$MobileIconGroup signalIcon$MobileIconGroup = (SignalIcon$MobileIconGroup) getIcons();
        if (signalIcon$MobileIconGroup == null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, this.mTag, "notifyListeners: getIcons failed ");
                return;
            }
            return;
        }
        String string = getTextIfExists(getContentDescription()).toString();
        CharSequence textIfExists = getTextIfExists(signalIcon$MobileIconGroup.dataContentDescription);
        String string2 = Html.fromHtml(textIfExists.toString(), 0).toString();
        MobileState mobileState = (MobileState) this.mCurrentState;
        if (mobileState.inetCondition == 0) {
            string2 = this.mContext.getString(R.string.data_connection_no_internet);
        }
        String str2 = string2;
        int networkTypeIcon = mobileState.getNetworkTypeIcon(this.mContext);
        if (mobileState.dataSim) {
            int i2 = (mobileState.dataConnected || (((signalIcon$IconGroup = mobileState.iconGroup) == TelephonyIcons.DATA_DISABLED || signalIcon$IconGroup == TelephonyIcons.NOT_DEFAULT_DATA) && mobileState.userSetup) || this.mConfig.alwaysShowDataRatIcon) ? networkTypeIcon : 0;
            IconState iconState2 = new IconState(mobileState.enabled && !mobileState.isEmergency, getQsCurrentIconId(), string);
            str = mobileState.isEmergency ? null : mobileState.networkName;
            i = i2;
            iconState = iconState2;
        } else {
            iconState = null;
            str = null;
            i = 0;
        }
        SignalIcon$IconGroup signalIcon$IconGroup2 = mobileState.iconGroup;
        boolean z4 = (signalIcon$IconGroup2 == TelephonyIcons.DATA_DISABLED || signalIcon$IconGroup2 == TelephonyIcons.NOT_DEFAULT_DATA) && mobileState.userSetup;
        IconState iconState3 = new IconState(mobileState.enabled && !mobileState.airplaneMode, getCurrentIconId(), string);
        boolean z5 = mobileState.dataConnected;
        if ((!z5 || !mobileState.isDefault) && !z4 && !this.mConfig.alwaysShowDataRatIcon) {
            networkTypeIcon = 0;
        }
        if (!mobileState.enabled || mobileState.airplaneMode) {
            z = false;
            z2 = false;
        } else {
            z = false;
            z2 = true;
        }
        if (z5 && !mobileState.carrierNetworkChangeMode && mobileState.activityIn) {
            z3 = z;
            z = true;
        } else {
            z3 = z;
        }
        signalCallback.setMobileDataIndicators(new MobileDataIndicators(iconState3, iconState, networkTypeIcon, i, z, (z5 && !mobileState.carrierNetworkChangeMode && mobileState.activityOut) ? true : z3, str2, textIfExists, str, this.mSubscriptionInfo.getSubscriptionId(), mobileState.roaming, z2));
    }

    public final void registerListener() {
        int i = 1;
        this.mMobileStatusTracker.setListening(true);
        ContentResolver contentResolver = this.mContext.getContentResolver();
        Uri uriFor = Settings.Global.getUriFor("mobile_data");
        AnonymousClass2 anonymousClass2 = this.mObserver;
        contentResolver.registerContentObserver(uriFor, true, anonymousClass2);
        this.mContext.getContentResolver().registerContentObserver(Settings.Global.getUriFor("mobile_data" + this.mSubscriptionInfo.getSubscriptionId()), true, anonymousClass2);
        Job job = this.mListenForDataEnable;
        if (job != null) {
            job.cancel(null);
        }
        Job job2 = this.mListenForCarrierId;
        if (job2 != null) {
            job2.cancel(null);
        }
        MobileConnectionRepository mobileConnectionRepository = this.mMobileConnectionRepository;
        StateFlow dataEnabled = mobileConnectionRepository.getDataEnabled();
        MobileSignalController$$ExternalSyntheticLambda0 mobileSignalController$$ExternalSyntheticLambda0 = new MobileSignalController$$ExternalSyntheticLambda0(0);
        mobileSignalController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        this.mListenForDataEnable = javaAdapter.alwaysCollectFlow(dataEnabled, mobileSignalController$$ExternalSyntheticLambda0);
        StateFlow carrierId = mobileConnectionRepository.getCarrierId();
        MobileSignalController$$ExternalSyntheticLambda0 mobileSignalController$$ExternalSyntheticLambda02 = new MobileSignalController$$ExternalSyntheticLambda0(i);
        mobileSignalController$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mListenForCarrierId = javaAdapter.alwaysCollectFlow(carrierId, mobileSignalController$$ExternalSyntheticLambda02);
    }

    @VisibleForTesting
    public void setActivity(int i) {
        ConnectivityState connectivityState = this.mCurrentState;
        ((MobileState) connectivityState).activityIn = i == 3 || i == 1;
        ((MobileState) connectivityState).activityOut = i == 3 || i == 2;
        notifyListenersIfNecessary();
    }

    public void setAirplaneMode(boolean z) {
        ((MobileState) this.mCurrentState).airplaneMode = z;
        notifyListenersIfNecessary();
    }

    public void setCarrierNetworkChangeMode(boolean z) {
        ((MobileState) this.mCurrentState).carrierNetworkChangeMode = z;
        updateTelephony();
    }

    public void setConfiguration(MobileMappings.Config config) {
        this.mConfig = config;
        Context context = this.mContext;
        int subscriptionId = this.mSubscriptionInfo.getSubscriptionId();
        CarrierConfigManager carrierConfigManager = (CarrierConfigManager) context.getSystemService(CarrierConfigManager.class);
        PersistableBundle configForSubId = carrierConfigManager != null ? carrierConfigManager.getConfigForSubId(subscriptionId) : null;
        boolean z = false;
        if (configForSubId != null && configForSubId.getBoolean("inflate_signal_strength_bool", false)) {
            z = true;
        }
        this.mInflateSignalStrengths = z;
        MobileMappings.Config config2 = this.mConfig;
        MobileMappingsProxy mobileMappingsProxy = this.mMobileMappingsProxy;
        this.mNetworkToIconLookup = mobileMappingsProxy.mapIconSets(config2);
        this.mDefaultIcons = mobileMappingsProxy.getDefaultIcons(this.mConfig);
        updateTelephony();
    }

    public void setUserSetupComplete(boolean z) {
        ((MobileState) this.mCurrentState).userSetup = z;
        notifyListenersIfNecessary();
    }

    public final void unregisterListener() {
        this.mMobileStatusTracker.setListening(false);
        this.mContext.getContentResolver().unregisterContentObserver(this.mObserver);
        Job job = this.mListenForDataEnable;
        if (job != null) {
            job.cancel(null);
        }
        Job job2 = this.mListenForCarrierId;
        if (job2 != null) {
            job2.cancel(null);
        }
        this.mListenForDataEnable = null;
        this.mListenForCarrierId = null;
    }

    public final void updateConnectivity(BitSet bitSet, BitSet bitSet2) {
        int i = this.mTransportType;
        boolean z = bitSet2.get(i);
        MobileState mobileState = (MobileState) this.mCurrentState;
        boolean z2 = bitSet.get(i);
        mobileState.isDefault = z2;
        mobileState.inetCondition = (z || !z2) ? 1 : 0;
        notifyListenersIfNecessary();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateTelephony() {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.connectivity.MobileSignalController.updateTelephony():void");
    }
}
