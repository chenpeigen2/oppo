package com.oplus.systemui.qs;

import android.annotation.Nullable;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.PersistableBundle;
import android.telephony.PhoneStateListener;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.UiccCardInfo;
import android.telephony.UiccPortInfo;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DejankUtils;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.Dumpable;
import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.android.systemui.qs.connectivity.OplusQSNetworkControllerEx;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.NetworkController;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.WifiIndicators;
import com.android.systemui.statusbar.policy.FlashlightControllerImpl$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.qs.OplusQSCarrierTextControllerEx;
import com.oplus.systemui.statusbar.phone.policy.SatellitePolicy;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class OplusQSCarrierTextController implements NetworkController.EmergencyListener, Dumpable {
    public final Executor mBgExecutor;
    public final KeyguardUpdateMonitorCallback mCallback;
    public final SparseArray mCarrierNamesBySlot;
    public final CopyOnWriteArrayList mCarrierTextCallbacks = new CopyOnWriteArrayList();
    public final Context mContext;
    public boolean mEmergencyShouldUpdate;
    public final boolean mIsEmergencyCallCapable;
    public boolean mIsRegister;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public boolean mLastAirplaneMode;
    public boolean mLastEmergencyShouldUpdate;
    public boolean mLastForceReloadSub;
    public int mLastNumSubs;
    public final Handler mMainHandler;
    public final NetworkController mNetworkController;
    public final CharSequence mNoSimSeparator;
    public final OplusDataUsageController mOplusDataUsageController;
    public final AnonymousClass4 mPhoneStateListener;
    public final AnonymousClass5 mReceiver;
    public String mSatelliteCarrierText;
    public boolean mSatelliteConnected;
    public final CharSequence mSeparator;
    public boolean mShowDataUsage;
    public final AnonymousClass1 mSignalCallback;
    public final boolean[] mSimErrorState;
    public final int mSimSlotsNumber;
    public CopyOnWriteArrayList mSubscriptionInfo;
    public boolean mTelephonyCapable;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final AnonymousClass2 mWakefulnessObserver;
    public final WifiManager mWifiManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSCarrierTextController$1, reason: invalid class name */
    public final class AnonymousClass1 implements SignalCallback {
        public /* synthetic */ OplusQSCarrierTextController this$0;

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setCallIndicator(IconState iconState, int i) {
            super.setCallIndicator(iconState, i);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setEthernetIndicators(IconState iconState) {
            super.setEthernetIndicators(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setHasAnySimReady(boolean z) {
            super.setHasAnySimReady(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setIsAirplaneMode(IconState iconState) {
            super.setIsAirplaneMode(iconState);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataEnabled(boolean z) {
            super.setMobileDataEnabled(z);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
            super.setMobileDataIndicators(mobileDataIndicators);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public void setSubs(List<SubscriptionInfo> list) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCarrierTextController", "setSubs force reload subInfo");
            }
            this.this$0.updateCarrierTextInBgThread(true);
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public /* bridge */ /* synthetic */ void setWifiIndicators(WifiIndicators wifiIndicators) {
            super.setWifiIndicators(wifiIndicators);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSCarrierTextController$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ OplusQSCarrierTextController this$0;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            Iterator it = this.this$0.mCarrierTextCallbacks.iterator();
            while (it.hasNext()) {
            }
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            Iterator it = this.this$0.mCarrierTextCallbacks.iterator();
            while (it.hasNext()) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSCarrierTextController$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ OplusQSCarrierTextController this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshCarrierInfo() {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCarrierTextController", "onRefreshCarrierInfo");
            }
            this.this$0.updateCarrierTextInBgThread(true);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            OplusQSCarrierTextController oplusQSCarrierTextController = this.this$0;
            if (i2 < 0 || i2 >= oplusQSCarrierTextController.mSimSlotsNumber) {
                if (LogUtil.getNormalDebug()) {
                    ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "OplusQSCarrierTextController", ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "onSimStateChanged() - slotId invalid: ", " mTelephonyCapable: "), oplusQSCarrierTextController.mTelephonyCapable);
                    return;
                }
                return;
            }
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCarrierTextController", "onSimStateChanged: " + OplusQSCarrierTextController.getStatusForIccState(i3));
            }
            StatusMode statusForIccState = OplusQSCarrierTextController.getStatusForIccState(i3);
            boolean[] zArr = oplusQSCarrierTextController.mSimErrorState;
            if (statusForIccState == StatusMode.SimIoError) {
                zArr[i2] = true;
                oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
            } else if (zArr[i2]) {
                zArr[i2] = false;
                oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTelephonyCapable(boolean z) {
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("onTelephonyCapable() mTelephonyCapable: ", LogUtil.TAG_QS, "OplusQSCarrierTextController", z);
            }
            OplusQSCarrierTextController oplusQSCarrierTextController = this.this$0;
            oplusQSCarrierTextController.mTelephonyCapable = z;
            oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.OplusQSCarrierTextController$6, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass6 implements SatellitePolicy.IConnectionCallback {
        public /* synthetic */ OplusQSCarrierTextController this$0;

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onCarrierNameChanged(String str) {
            OplusQSCarrierTextController oplusQSCarrierTextController = this.this$0;
            oplusQSCarrierTextController.mSatelliteCarrierText = str;
            if (LogUtil.getNormalDebug()) {
                FlashlightControllerImpl$2$$ExternalSyntheticOutline0.m("onCarrierNameChanged:", str, LogUtil.TAG_STATUSBAR, "OplusQSCarrierTextController");
            }
            oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        }

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onSatelliteConnected() {
            OplusQSCarrierTextController oplusQSCarrierTextController = this.this$0;
            oplusQSCarrierTextController.mSatelliteConnected = true;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusQSCarrierTextController", "onSatelliteConnected");
            }
            oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        }

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onSatelliteDisConnected() {
            OplusQSCarrierTextController oplusQSCarrierTextController = this.this$0;
            oplusQSCarrierTextController.mSatelliteConnected = false;
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, "OplusQSCarrierTextController", "onSatelliteDisConnected");
            }
            oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
        }

        @Override // com.oplus.systemui.statusbar.phone.policy.SatellitePolicy.IConnectionCallback
        public final void onServiceStateChanged(boolean z) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface CarrierTextCallback {
        default void setVisible(boolean z) {
        }

        void updateCarrierInfo(OplusCarrierTextCallbackInfo oplusCarrierTextCallbackInfo);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class OplusCarrierTextCallbackInfo {
        public final boolean airplaneMode;
        public final boolean anySimReady;
        public final CharSequence carrierText;
        public final String dataUsage;

        public OplusCarrierTextCallbackInfo(String str, CharSequence charSequence, boolean z, boolean z2) {
            this.dataUsage = str;
            this.carrierText = charSequence;
            this.anySimReady = z;
            this.airplaneMode = z2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    final class StatusMode {
        public static final /* synthetic */ StatusMode[] $VALUES;
        public static final StatusMode Normal;
        public static final StatusMode SimIoError;
        public static final StatusMode SimLocked;
        public static final StatusMode SimMissing;
        public static final StatusMode SimMissingLocked;
        public static final StatusMode SimNotReady;
        public static final StatusMode SimPermDisabled;
        public static final StatusMode SimPukLocked;
        public static final StatusMode SimUnknown;

        static {
            StatusMode statusMode = new StatusMode("Normal", 0);
            Normal = statusMode;
            StatusMode statusMode2 = new StatusMode("NetworkLocked", 1);
            StatusMode statusMode3 = new StatusMode("SimMissing", 2);
            SimMissing = statusMode3;
            StatusMode statusMode4 = new StatusMode("SimMissingLocked", 3);
            SimMissingLocked = statusMode4;
            StatusMode statusMode5 = new StatusMode("SimPukLocked", 4);
            SimPukLocked = statusMode5;
            StatusMode statusMode6 = new StatusMode("SimLocked", 5);
            SimLocked = statusMode6;
            StatusMode statusMode7 = new StatusMode("SimPermDisabled", 6);
            SimPermDisabled = statusMode7;
            StatusMode statusMode8 = new StatusMode("SimNotReady", 7);
            SimNotReady = statusMode8;
            StatusMode statusMode9 = new StatusMode("SimIoError", 8);
            SimIoError = statusMode9;
            StatusMode statusMode10 = new StatusMode("SimUnknown", 9);
            SimUnknown = statusMode10;
            $VALUES = new StatusMode[]{statusMode, statusMode2, statusMode3, statusMode4, statusMode5, statusMode6, statusMode7, statusMode8, statusMode9, statusMode10};
        }

        public static StatusMode valueOf(String str) {
            return (StatusMode) Enum.valueOf(StatusMode.class, str);
        }

        public static StatusMode[] values() {
            return (StatusMode[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void $r8$lambda$TsvvTFF76CaCVfAEBQ3hplPVLK8(com.oplus.systemui.qs.OplusQSCarrierTextController r28, boolean r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1449
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.qs.OplusQSCarrierTextController.$r8$lambda$TsvvTFF76CaCVfAEBQ3hplPVLK8(com.oplus.systemui.qs.OplusQSCarrierTextController, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.oplus.systemui.qs.OplusQSCarrierTextController$4] */
    public OplusQSCarrierTextController(Context context, @Nullable WifiManager wifiManager, NetworkController networkController, WakefulnessLifecycle wakefulnessLifecycle, Handler handler, Executor executor, SatellitePolicy satellitePolicy, DumpManager dumpManager) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSignalCallback = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass3;
        this.mPhoneStateListener = new PhoneStateListener() { // from class: com.oplus.systemui.qs.OplusQSCarrierTextController.4
            @Override // android.telephony.PhoneStateListener
            public final void onActiveDataSubscriptionIdChanged(int i) {
                OplusQSCarrierTextController oplusQSCarrierTextController = OplusQSCarrierTextController.this;
                if (oplusQSCarrierTextController.mKeyguardUpdateMonitor != null) {
                    oplusQSCarrierTextController.updateCarrierTextInBgThread(false);
                }
            }
        };
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.qs.OplusQSCarrierTextController.5
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean z;
                String action = intent.getAction();
                OplusQSCarrierTextController.this.setActiveSubscriptionInfoList();
                if (action.equals("android.telephony.action.CARRIER_CONFIG_CHANGED")) {
                    OplusQSCarrierTextControllerEx oplusQSCarrierTextControllerEx = OplusQSCarrierTextControllerEx.getInstance(context2);
                    List subscriptionInfo = OplusQSCarrierTextController.this.getSubscriptionInfo(false);
                    oplusQSCarrierTextControllerEx.getClass();
                    if (subscriptionInfo != null) {
                        int i = 0;
                        z = false;
                        while (true) {
                            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) subscriptionInfo;
                            if (i >= copyOnWriteArrayList.size()) {
                                break;
                            }
                            int subscriptionId = ((SubscriptionInfo) copyOnWriteArrayList.get(i)).getSubscriptionId();
                            OplusQSCarrierTextControllerEx.Config config = new OplusQSCarrierTextControllerEx.Config();
                            PersistableBundle configForSubId = oplusQSCarrierTextControllerEx.mConfigMgr.getConfigForSubId(subscriptionId);
                            if (configForSubId != null) {
                                config.mWfcSpnCustomize = configForSubId.getString("wfc_spn_customize", "");
                            }
                            oplusQSCarrierTextControllerEx.mConfigMap.put(subscriptionId, config);
                            if (!OplusQSCarrierTextControllerEx.getConfig(oplusQSCarrierTextControllerEx.mLastConfigMap, subscriptionId).equals(OplusQSCarrierTextControllerEx.getConfig(oplusQSCarrierTextControllerEx.mConfigMap, subscriptionId))) {
                                OplusQSCarrierTextControllerEx.Config config2 = OplusQSCarrierTextControllerEx.getConfig(oplusQSCarrierTextControllerEx.mConfigMap, subscriptionId);
                                OplusQSCarrierTextControllerEx.Config config3 = OplusQSCarrierTextControllerEx.getConfig(oplusQSCarrierTextControllerEx.mLastConfigMap, subscriptionId);
                                config3.getClass();
                                config3.mWfcSpnCustomize = config2.mWfcSpnCustomize;
                                oplusQSCarrierTextControllerEx.mLastConfigMap.put(subscriptionId, config3);
                                z = true;
                            }
                            i++;
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        OplusQSCarrierTextController.this.updateCarrierTextInBgThread(false);
                    }
                }
            }
        };
        this.mCarrierNamesBySlot = new SparseArray();
        this.mSatelliteConnected = false;
        this.mSatelliteCarrierText = "";
        this.mLastNumSubs = -1;
        this.mContext = context;
        this.mIsEmergencyCallCapable = getTelephonyManager().isVoiceCapable();
        this.mWifiManager = wifiManager;
        this.mSeparator = context.getResources().getString(R.string.qs_carrier_separator);
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        int supportedModemCount = getTelephonyManager().getSupportedModemCount();
        this.mSimSlotsNumber = supportedModemCount;
        this.mSimErrorState = new boolean[supportedModemCount];
        this.mMainHandler = handler;
        this.mBgExecutor = executor;
        this.mNoSimSeparator = context.getResources().getString(R.string.qs_carrier_no_sim_separator);
        this.mOplusDataUsageController = new OplusDataUsageController(context, networkController);
        this.mNetworkController = networkController;
        this.mEmergencyShouldUpdate = false;
        this.mLastEmergencyShouldUpdate = false;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.telephony.action.CARRIER_CONFIG_CHANGED");
        ((BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class)).registerReceiver(broadcastReceiver, intentFilter, executor);
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        satellitePolicy.addCallback((SatellitePolicy.IConnectionCallback) anonymousClass6);
        dumpManager.registerNormalDumpable("OplusQSCarrierTextController", this);
    }

    public static CharSequence concatenate(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        if (zIsEmpty || zIsEmpty2) {
            return !zIsEmpty ? charSequence : !zIsEmpty2 ? charSequence2 : "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence);
        sb.append(charSequence3);
        sb.append(charSequence2);
        return sb.toString();
    }

    private Context getContext() {
        return this.mContext;
    }

    private String getMissingSimMessage() {
        return this.mTelephonyCapable ? getContext().getString(R.string.oplus_keyguard_carrier_no_sim) : "";
    }

    private static OplusQSNetworkControllerEx getOplusNetworkControllerEx() {
        return ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getQsNetworkControllerEx();
    }

    public static boolean[] getSimInsertedStatus() {
        boolean[] simInsertedStatus = getOplusNetworkControllerEx().getSimInsertedStatus();
        return simInsertedStatus.length > 1 ? simInsertedStatus : simInsertedStatus.length == 0 ? new boolean[]{false, false} : new boolean[]{simInsertedStatus[0], false};
    }

    public static StatusMode getStatusForIccState(int i) {
        if (!((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).mDeviceProvisioned && (i == 1 || i == 7)) {
            i = 4;
        }
        switch (i) {
            case 1:
                return StatusMode.SimMissing;
            case 2:
                return StatusMode.SimLocked;
            case 3:
                return StatusMode.SimPukLocked;
            case 4:
                return StatusMode.SimMissingLocked;
            case 5:
                return StatusMode.Normal;
            case 6:
                return StatusMode.SimNotReady;
            case 7:
                return StatusMode.SimPermDisabled;
            case 8:
                return StatusMode.SimIoError;
            default:
                return StatusMode.SimUnknown;
        }
    }

    private TelephonyManager getTelephonyManager() {
        return (TelephonyManager) this.mContext.getSystemService("phone");
    }

    private List<UiccCardInfo> getUiccCardsInfo() {
        return getTelephonyManager().getUiccCardsInfo();
    }

    public static boolean isAnySimEnabled() {
        boolean z;
        boolean z2;
        OplusQSNetworkControllerEx oplusNetworkControllerEx = getOplusNetworkControllerEx();
        boolean[] simForbiddenStatus = oplusNetworkControllerEx.getSimForbiddenStatus();
        boolean[] simInsertedStatus = oplusNetworkControllerEx.getSimInsertedStatus();
        if (simInsertedStatus.length <= 0 || simForbiddenStatus.length <= 0 || !simInsertedStatus[0]) {
            z = false;
        } else {
            z = !simForbiddenStatus[0];
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("isAnySimEnabled enabledSim1 = ", LogUtil.TAG_QS, "OplusQSCarrierTextController", z);
            }
        }
        if (simInsertedStatus.length <= 1 || simForbiddenStatus.length <= 1 || !simInsertedStatus[1]) {
            z2 = false;
        } else {
            z2 = !simForbiddenStatus[1];
            if (LogUtil.getNormalDebug()) {
                MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m("isAnySimEnabled enabledSim2 = ", LogUtil.TAG_QS, "OplusQSCarrierTextController", z2);
            }
        }
        return z || z2;
    }

    public final boolean checkSimValid(boolean[] zArr, int i, int i2) {
        if (i2 >= this.mSimSlotsNumber) {
            SimStateHelper simStateHelper = SimStateHelper.getInstance(this.mContext);
            boolean z = this.mEmergencyShouldUpdate;
            if (!(i != 0 ? i != 1 ? false : simStateHelper.mHasServiceSim2 : simStateHelper.mHasServiceSim1)) {
                simStateHelper.getClass();
            } else if (simStateHelper.isEmergencyOnlyBySlot(i2, i, z)) {
            }
            if (i >= zArr.length || zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        if (printWriter == null) {
            return;
        }
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("OplusQSCarrierTextController", "updateCarrierText numSubs: ", printWriter);
        sbM.append(this.mLastNumSubs);
        sbM.append(" airplaneMode:");
        sbM.append(this.mLastAirplaneMode);
        sbM.append(" forceReloadSub:");
        OplusLockIconView$$ExternalSyntheticOutline0.m(sbM, this.mLastForceReloadSub, printWriter);
        for (int i = 0; i < this.mCarrierNamesBySlot.size(); i++) {
            StringBuilder sbM2 = ListPopupWindow$$ExternalSyntheticOutline0.m(this.mCarrierNamesBySlot.keyAt(i), "slot:", " carrier name:");
            sbM2.append(this.mCarrierNamesBySlot.valueAt(i));
            printWriter.print(sbM2.toString());
        }
    }

    public final CharSequence getCarrierTextForSimState(int i, CharSequence charSequence) {
        int iOrdinal = getStatusForIccState(i).ordinal();
        if (iOrdinal == 0) {
            return charSequence;
        }
        boolean z = this.mIsEmergencyCallCapable;
        if (iOrdinal == 1) {
            CharSequence text = this.mContext.getText(R.string.keyguard_network_locked_message);
            return z ? concatenate(text, charSequence, this.mNoSimSeparator) : text;
        }
        switch (iOrdinal) {
            case 4:
                return makeCarrierStringOnLocked(getContext().getText(R.string.keyguard_sim_puk_locked_message), charSequence);
            case 5:
                return makeCarrierStringOnLocked(getContext().getText(R.string.keyguard_sim_locked_message), charSequence);
            case 6:
                CharSequence text2 = getContext().getText(R.string.keyguard_permanent_disabled_sim_message_short);
                return z ? concatenate(text2, charSequence, this.mNoSimSeparator) : text2;
            case 7:
                return getContext().getString(R.string.emergency_calls_only);
            case 8:
                CharSequence text3 = getContext().getText(R.string.keyguard_sim_error_message_short);
                return z ? concatenate(text3, charSequence, this.mNoSimSeparator) : text3;
            default:
                return null;
        }
    }

    public final List getSubscriptionInfo(boolean z) {
        KeyguardUpdateMonitor keyguardUpdateMonitor;
        List<SubscriptionInfo> filteredSubscriptionInfo;
        if ((this.mSubscriptionInfo == null || z) && (keyguardUpdateMonitor = this.mKeyguardUpdateMonitor) != null && (filteredSubscriptionInfo = keyguardUpdateMonitor.getFilteredSubscriptionInfo()) != null) {
            this.mSubscriptionInfo = new CopyOnWriteArrayList(filteredSubscriptionInfo);
        }
        if (this.mSubscriptionInfo == null) {
            this.mSubscriptionInfo = new CopyOnWriteArrayList();
        }
        return this.mSubscriptionInfo;
    }

    public final CharSequence joinNotEmpty(CharSequence charSequence, SparseArray sparseArray, int i) {
        if (sparseArray.size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        OplusQSNetworkControllerEx oplusNetworkControllerEx = getOplusNetworkControllerEx();
        boolean[] simForbiddenStatus = oplusNetworkControllerEx.getSimForbiddenStatus();
        boolean[] simInsertedStatus = oplusNetworkControllerEx.getSimInsertedStatus();
        int i2 = this.mSimSlotsNumber;
        boolean[] zArr = new boolean[i2];
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            if (i3 < simInsertedStatus.length && i3 < simForbiddenStatus.length) {
                zArr[i3] = simInsertedStatus[i3] && simForbiddenStatus[i3];
            }
            i3++;
        }
        int size = sparseArray.size();
        if (ListPopupWindow$$ExternalSyntheticOutline0.m(this.mContext) == 1) {
            for (int i4 = size - 1; i4 >= 0; i4--) {
                int iKeyAt = sparseArray.keyAt(i4);
                CharSequence charSequence2 = (CharSequence) sparseArray.valueAt(i4);
                if (!TextUtils.isEmpty(charSequence2) && checkSimValid(zArr, iKeyAt, i)) {
                    if (!TextUtils.isEmpty(sb)) {
                        sb.append(charSequence);
                    }
                    sb.append("\u2068");
                    sb.append(charSequence2);
                    sb.append("\u2069");
                }
            }
        } else {
            for (int i5 = 0; i5 < size; i5++) {
                int iKeyAt2 = sparseArray.keyAt(i5);
                CharSequence charSequence3 = (CharSequence) sparseArray.valueAt(i5);
                if (!TextUtils.isEmpty(charSequence3) && checkSimValid(zArr, iKeyAt2, i)) {
                    if (!TextUtils.isEmpty(sb)) {
                        sb.append(charSequence);
                    }
                    sb.append(charSequence3);
                }
            }
        }
        boolean z = false;
        for (int i6 = 0; i6 < i2; i6++) {
            if (i6 < simInsertedStatus.length && simInsertedStatus[i6]) {
                if (i6 >= i2 || !zArr[i6]) {
                    z = false;
                    break;
                }
                z = true;
            }
        }
        return z ? String.valueOf(sparseArray.valueAt(0)) : sb.toString();
    }

    public final CharSequence makeCarrierStringOnLocked(CharSequence charSequence, CharSequence charSequence2) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        return (zIsEmpty || zIsEmpty2) ? !zIsEmpty ? charSequence : !zIsEmpty2 ? charSequence2 : "" : this.mContext.getString(R.string.keyguard_carrier_name_with_sim_locked_template, charSequence2, charSequence);
    }

    public final void postToCallbackVisible(boolean z) {
        Iterator it = this.mCarrierTextCallbacks.iterator();
        while (it.hasNext()) {
            CarrierTextCallback carrierTextCallback = (CarrierTextCallback) ((WeakReference) it.next()).get();
            if (carrierTextCallback != null) {
                OplusQSCarrierTextController$$ExternalSyntheticLambda2 oplusQSCarrierTextController$$ExternalSyntheticLambda2 = new OplusQSCarrierTextController$$ExternalSyntheticLambda2(1);
                oplusQSCarrierTextController$$ExternalSyntheticLambda2.f$0 = carrierTextCallback;
                oplusQSCarrierTextController$$ExternalSyntheticLambda2.f$1 = z;
                VarHandle.storeStoreFence();
                this.mMainHandler.post(oplusQSCarrierTextController$$ExternalSyntheticLambda2);
            }
        }
    }

    public final void removeCallback(CarrierTextCallback carrierTextCallback) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        int i = 1;
        int size = this.mCarrierTextCallbacks.size() - 1;
        while (true) {
            copyOnWriteArrayList = this.mCarrierTextCallbacks;
            if (size < 0) {
                break;
            }
            if (((WeakReference) copyOnWriteArrayList.get(size)).get() == carrierTextCallback) {
                this.mCarrierTextCallbacks.remove(size);
            }
            size--;
        }
        if (copyOnWriteArrayList.size() == 0) {
            TelephonyManager telephonyManager = getTelephonyManager();
            if (this.mKeyguardUpdateMonitor != null) {
                OplusQSCarrierTextController$$ExternalSyntheticLambda1 oplusQSCarrierTextController$$ExternalSyntheticLambda1 = new OplusQSCarrierTextController$$ExternalSyntheticLambda1(i);
                oplusQSCarrierTextController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                this.mMainHandler.post(oplusQSCarrierTextController$$ExternalSyntheticLambda1);
                this.mWakefulnessLifecycle.removeObserver(this.mWakefulnessObserver);
            }
            telephonyManager.listen(this.mPhoneStateListener, 0);
            NetworkControllerImpl networkControllerImpl = (NetworkControllerImpl) this.mNetworkController;
            networkControllerImpl.mCallbackHandler.obtainMessage(6, 0, 0, this).sendToTarget();
            networkControllerImpl.removeCallback(this.mSignalCallback);
            this.mIsRegister = false;
        }
    }

    public final void setActiveSubscriptionInfoList() {
        List<UiccCardInfo> uiccCardsInfo;
        List selectableSubscriptionInfoList = SubscriptionManager.from(this.mContext).getSelectableSubscriptionInfoList();
        ArrayList arrayList = null;
        if (selectableSubscriptionInfoList != null && !selectableSubscriptionInfoList.isEmpty() && (uiccCardsInfo = getUiccCardsInfo()) != null && !uiccCardsInfo.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < uiccCardsInfo.size(); i++) {
                UiccCardInfo uiccCardInfo = uiccCardsInfo.get(i);
                if (uiccCardInfo != null) {
                    for (int i2 = 0; i2 < selectableSubscriptionInfoList.size(); i2++) {
                        SubscriptionInfo subscriptionInfo = (SubscriptionInfo) selectableSubscriptionInfoList.get(i2);
                        ArrayList arrayList3 = new ArrayList();
                        Collection<UiccPortInfo> ports = uiccCardInfo.getPorts();
                        if (ports != null) {
                            Iterator<UiccPortInfo> it = ports.iterator();
                            while (it.hasNext()) {
                                String iccId = it.next().getIccId();
                                if (!TextUtils.isEmpty(iccId)) {
                                    arrayList3.add(iccId);
                                }
                            }
                        }
                        if (subscriptionInfo != null) {
                            String iccId2 = subscriptionInfo.getIccId();
                            if (arrayList3.contains(iccId2 == null ? null : iccId2.replaceAll("(?i)f*$", ""))) {
                                arrayList2.add(subscriptionInfo);
                            }
                        }
                    }
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            this.mSubscriptionInfo = new CopyOnWriteArrayList(arrayList);
        }
    }

    @Override // com.android.systemui.statusbar.connectivity.NetworkController.EmergencyListener
    public void setEmergencyCallsOnly(boolean z) {
        this.mEmergencyShouldUpdate = z;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder("setEmergencyCallsOnly mEmergencyShouldUpdate=");
            sb.append(this.mEmergencyShouldUpdate);
            sb.append(" mLastEmergencyShouldUpdate=");
            ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_QS, "OplusQSCarrierTextController", sb, this.mLastEmergencyShouldUpdate);
        }
        if (this.mEmergencyShouldUpdate != this.mLastEmergencyShouldUpdate) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_QS, "OplusQSCarrierTextController", "setEmergencyCallsOnly updateCarrierText");
            }
            updateCarrierTextInBgThread(false);
        }
        this.mLastEmergencyShouldUpdate = this.mEmergencyShouldUpdate;
    }

    public void setListening(CarrierTextCallback carrierTextCallback) {
        Iterator it = this.mCarrierTextCallbacks.iterator();
        while (it.hasNext()) {
            if (((CarrierTextCallback) ((WeakReference) it.next()).get()) == carrierTextCallback) {
                return;
            }
        }
        TelephonyManager telephonyManager = getTelephonyManager();
        if (carrierTextCallback != null) {
            this.mCarrierTextCallbacks.add(new WeakReference(carrierTextCallback));
            if (this.mIsRegister) {
                return;
            }
            boolean zIsDataCapable = ((TelephonyManager) this.mContext.getSystemService(TelephonyManager.class)).isDataCapable();
            OplusQSCarrierTextController$$ExternalSyntheticLambda0 oplusQSCarrierTextController$$ExternalSyntheticLambda0 = new OplusQSCarrierTextController$$ExternalSyntheticLambda0();
            oplusQSCarrierTextController$$ExternalSyntheticLambda0.f$0 = zIsDataCapable;
            VarHandle.storeStoreFence();
            int i = 0;
            if (((Boolean) DejankUtils.whitelistIpcs(oplusQSCarrierTextController$$ExternalSyntheticLambda0)).booleanValue()) {
                this.mKeyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
                OplusQSCarrierTextController$$ExternalSyntheticLambda1 oplusQSCarrierTextController$$ExternalSyntheticLambda1 = new OplusQSCarrierTextController$$ExternalSyntheticLambda1(i);
                oplusQSCarrierTextController$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                this.mMainHandler.post(oplusQSCarrierTextController$$ExternalSyntheticLambda1);
                this.mWakefulnessLifecycle.addObserver(this.mWakefulnessObserver);
                telephonyManager.listen(this.mPhoneStateListener, 4194304);
                this.mIsRegister = true;
            } else {
                this.mKeyguardUpdateMonitor = null;
                carrierTextCallback.updateCarrierInfo(new OplusCarrierTextCallbackInfo("", "", false, false));
                this.mIsRegister = false;
            }
            NetworkControllerImpl networkControllerImpl = (NetworkControllerImpl) this.mNetworkController;
            networkControllerImpl.mCallbackHandler.obtainMessage(6, 1, 0, this).sendToTarget();
            networkControllerImpl.mCallbackHandler.setEmergencyCallsOnly(networkControllerImpl.isEmergencyOnly());
            networkControllerImpl.addCallback(this.mSignalCallback);
        }
    }

    public void setShowDataUsage(boolean z) {
        this.mShowDataUsage = z;
    }

    public final void updateCarrierTextInBgThread(boolean z) {
        OplusQSCarrierTextController$$ExternalSyntheticLambda2 oplusQSCarrierTextController$$ExternalSyntheticLambda2 = new OplusQSCarrierTextController$$ExternalSyntheticLambda2(0);
        oplusQSCarrierTextController$$ExternalSyntheticLambda2.f$0 = this;
        oplusQSCarrierTextController$$ExternalSyntheticLambda2.f$1 = z;
        VarHandle.storeStoreFence();
        AsyncTask.execute(oplusQSCarrierTextController$$ExternalSyntheticLambda2);
    }
}
