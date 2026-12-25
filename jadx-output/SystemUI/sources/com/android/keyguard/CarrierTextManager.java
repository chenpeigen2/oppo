package com.android.keyguard;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Trace;
import android.provider.Settings;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.CarrierTextManagerLogger;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.statusbar.pipeline.satellite.ui.viewmodel.DeviceBasedSatelliteViewModel;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.telephony.TelephonyListenerManager;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CarrierTextManager {
    public final Executor mBgExecutor;
    protected final KeyguardUpdateMonitorCallback mCallback;
    public final Context mContext;
    public final boolean mIsEmergencyCallCapable;
    protected KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final CarrierTextManagerLogger mLogger;
    public final Executor mMainExecutor;
    public final CharSequence mSeparator;
    public final boolean mShowAirplaneMode;
    public final boolean mShowMissingSim;
    public final boolean[] mSimErrorState;
    public final int mSimSlotsNumber;
    public boolean mTelephonyCapable;
    public final TelephonyManager mTelephonyManager;
    public final WifiRepository mWifiRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.keyguard.CarrierTextManager$2, reason: invalid class name */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ CarrierTextManager this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onRefreshCarrierInfo() {
            CarrierTextManager carrierTextManager = this.this$0;
            carrierTextManager.mLogger.logUpdateCarrierTextForReason(1);
            carrierTextManager.updateCarrierText();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            CarrierTextManager carrierTextManager = this.this$0;
            CarrierTextManagerLogger carrierTextManagerLogger = carrierTextManager.mLogger;
            if (i2 < 0 || i2 >= carrierTextManager.mSimSlotsNumber) {
                StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "onSimStateChanged() - slotId invalid: ", " mTelephonyCapable: ");
                sbM.append(Boolean.toString(carrierTextManager.mTelephonyCapable));
                Log.d("CarrierTextController", sbM.toString());
                return;
            }
            carrierTextManagerLogger.logSimStateChangedCallback(i, i2, i3);
            StatusMode statusForIccState = carrierTextManager.getStatusForIccState(i3);
            boolean[] zArr = carrierTextManager.mSimErrorState;
            if (statusForIccState == StatusMode.SimIoError) {
                zArr[i2] = true;
                carrierTextManagerLogger.logUpdateCarrierTextForReason(3);
                carrierTextManager.updateCarrierText();
            } else if (zArr[i2]) {
                zArr[i2] = false;
                carrierTextManagerLogger.logUpdateCarrierTextForReason(3);
                carrierTextManager.updateCarrierText();
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTelephonyCapable(boolean z) {
            CarrierTextManager carrierTextManager = this.this$0;
            carrierTextManager.mLogger.logUpdateCarrierTextForReason(2);
            carrierTextManager.mTelephonyCapable = z;
            carrierTextManager.updateCarrierText();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class Builder {
        public final Executor mBgExecutor;
        public final Context mContext;
        public String mDebugLocation;
        public final DeviceBasedSatelliteViewModel mDeviceBasedSatelliteViewModel;
        public final JavaAdapter mJavaAdapter;
        public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
        public final CarrierTextManagerLogger mLogger;
        public final Executor mMainExecutor;
        public final String mSeparator;
        public boolean mShowAirplaneMode;
        public boolean mShowMissingSim;
        public final TelephonyListenerManager mTelephonyListenerManager;
        public final TelephonyManager mTelephonyManager;
        public final WakefulnessLifecycle mWakefulnessLifecycle;
        public final WifiRepository mWifiRepository;

        public Builder(Context context, Resources resources, WifiRepository wifiRepository, DeviceBasedSatelliteViewModel deviceBasedSatelliteViewModel, JavaAdapter javaAdapter, TelephonyManager telephonyManager, TelephonyListenerManager telephonyListenerManager, WakefulnessLifecycle wakefulnessLifecycle, Executor executor, Executor executor2, KeyguardUpdateMonitor keyguardUpdateMonitor, CarrierTextManagerLogger carrierTextManagerLogger) {
            this.mContext = context;
            this.mSeparator = resources.getString(R.string.mime_type_image);
            this.mWifiRepository = wifiRepository;
            this.mDeviceBasedSatelliteViewModel = deviceBasedSatelliteViewModel;
            this.mJavaAdapter = javaAdapter;
            this.mTelephonyManager = telephonyManager;
            this.mTelephonyListenerManager = telephonyListenerManager;
            this.mWakefulnessLifecycle = wakefulnessLifecycle;
            this.mMainExecutor = executor;
            this.mBgExecutor = executor2;
            this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
            this.mLogger = carrierTextManagerLogger;
        }

        public final CarrierTextManager build() {
            this.mLogger.setLocation(this.mDebugLocation);
            return new CarrierTextManager(this.mContext, this.mSeparator, this.mShowAirplaneMode, this.mShowMissingSim, this.mWifiRepository, this.mTelephonyManager, this.mMainExecutor, this.mBgExecutor, this.mKeyguardUpdateMonitor, this.mLogger);
        }

        public Builder setDebugLocationString(String str) {
            this.mDebugLocation = str;
            return this;
        }

        public Builder setShowAirplaneMode(boolean z) {
            this.mShowAirplaneMode = z;
            return this;
        }

        public Builder setShowMissingSim(boolean z) {
            this.mShowMissingSim = z;
            return this;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface CarrierTextCallback {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class StatusMode {
        public static final /* synthetic */ StatusMode[] $VALUES;
        public static final StatusMode NetworkLocked;
        public static final StatusMode Normal;
        public static final StatusMode SimIoError;
        public static final StatusMode SimLocked;
        public static final StatusMode SimMissing;
        public static final StatusMode SimMissingLocked;
        public static final StatusMode SimNotReady;
        public static final StatusMode SimPermDisabled;
        public static final StatusMode SimPukLocked;
        public static final StatusMode SimRestricted;
        public static final StatusMode SimUnknown;

        static {
            StatusMode statusMode = new StatusMode("Normal", 0);
            Normal = statusMode;
            StatusMode statusMode2 = new StatusMode("NetworkLocked", 1);
            NetworkLocked = statusMode2;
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
            StatusMode statusMode10 = new StatusMode("SimRestricted", 9);
            SimRestricted = statusMode10;
            StatusMode statusMode11 = new StatusMode("SimUnknown", 10);
            SimUnknown = statusMode11;
            $VALUES = new StatusMode[]{statusMode, statusMode2, statusMode3, statusMode4, statusMode5, statusMode6, statusMode7, statusMode8, statusMode9, statusMode10, statusMode11};
        }

        public static StatusMode valueOf(String str) {
            return (StatusMode) Enum.valueOf(StatusMode.class, str);
        }

        public static StatusMode[] values() {
            return (StatusMode[]) $VALUES.clone();
        }
    }

    public CarrierTextManager(Context context, CharSequence charSequence, boolean z, boolean z2, WifiRepository wifiRepository, TelephonyManager telephonyManager, Executor executor, Executor executor2, KeyguardUpdateMonitor keyguardUpdateMonitor, CarrierTextManagerLogger carrierTextManagerLogger) {
        new AtomicBoolean();
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = anonymousClass2;
        this.mContext = context;
        this.mIsEmergencyCallCapable = telephonyManager.isVoiceCapable() && context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        this.mShowAirplaneMode = z;
        this.mShowMissingSim = z2;
        this.mWifiRepository = wifiRepository;
        this.mTelephonyManager = telephonyManager;
        this.mSeparator = charSequence;
        int supportedModemCount = getTelephonyManager().getSupportedModemCount();
        this.mSimSlotsNumber = supportedModemCount;
        this.mSimErrorState = new boolean[supportedModemCount];
        this.mMainExecutor = executor;
        this.mBgExecutor = executor2;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mLogger = carrierTextManagerLogger;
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

    private String getAirplaneModeMessage() {
        return this.mShowAirplaneMode ? getContext().getString(com.android.systemui.R.string.airplane_mode) : "";
    }

    private Context getContext() {
        return this.mContext;
    }

    private String getMissingSimMessage() {
        return (this.mShowMissingSim && this.mTelephonyCapable) ? getContext().getString(com.android.systemui.R.string.keyguard_missing_sim_message_short) : "";
    }

    private TelephonyManager getTelephonyManager() {
        return this.mTelephonyManager;
    }

    public final CharSequence getCarrierTextForSimState(int i, CharSequence charSequence) {
        switch (getStatusForIccState(i).ordinal()) {
            case 0:
                return charSequence;
            case 1:
                return makeCarrierStringOnEmergencyCapable(this.mContext.getText(com.android.systemui.R.string.keyguard_network_locked_message), charSequence);
            case 2:
            case 3:
                return null;
            case 4:
                return makeCarrierStringOnLocked(getContext().getText(com.android.systemui.R.string.keyguard_sim_puk_locked_message), charSequence);
            case 5:
                return makeCarrierStringOnLocked(getContext().getText(com.android.systemui.R.string.keyguard_sim_locked_message), charSequence);
            case 6:
                return makeCarrierStringOnEmergencyCapable(getContext().getText(com.android.systemui.R.string.keyguard_permanent_disabled_sim_message_short), charSequence);
            case 7:
                return "";
            case 8:
                return makeCarrierStringOnEmergencyCapable(getContext().getText(com.android.systemui.R.string.keyguard_sim_error_message_short), charSequence);
            case 9:
            case 10:
            default:
                return null;
        }
    }

    public StatusMode getStatusForIccState(int i) {
        if (!this.mKeyguardUpdateMonitor.mDeviceProvisioned && (i == 1 || i == 7)) {
            return StatusMode.SimMissingLocked;
        }
        StatusMode statusMode = StatusMode.SimUnknown;
        switch (i) {
            case 0:
                return statusMode;
            case 1:
                return StatusMode.SimMissing;
            case 2:
                return StatusMode.SimLocked;
            case 3:
                return StatusMode.SimPukLocked;
            case 4:
                return StatusMode.NetworkLocked;
            case 5:
                return StatusMode.Normal;
            case 6:
                return StatusMode.SimNotReady;
            case 7:
                return StatusMode.SimPermDisabled;
            case 8:
                return StatusMode.SimIoError;
            case 9:
                return StatusMode.SimRestricted;
            default:
                return statusMode;
        }
    }

    public List<SubscriptionInfo> getSubscriptionInfo() {
        return this.mKeyguardUpdateMonitor.getFilteredSubscriptionInfo();
    }

    public final CharSequence makeCarrierStringOnEmergencyCapable(CharSequence charSequence, CharSequence charSequence2) {
        return this.mIsEmergencyCallCapable ? concatenate(charSequence, charSequence2, this.mSeparator) : charSequence;
    }

    public final CharSequence makeCarrierStringOnLocked(CharSequence charSequence, CharSequence charSequence2) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence2);
        return (zIsEmpty || zIsEmpty2) ? !zIsEmpty ? charSequence : !zIsEmpty2 ? charSequence2 : "" : this.mContext.getString(com.android.systemui.R.string.keyguard_carrier_name_with_sim_locked_template, charSequence2, charSequence);
    }

    public void postToCallback(CarrierTextCallbackInfo carrierTextCallbackInfo) {
    }

    public void setListening(CarrierTextCallback carrierTextCallback) {
    }

    public final void updateCarrierText() {
        boolean z;
        boolean z2;
        String airplaneModeMessage;
        CharSequence[] charSequenceArr;
        Trace.beginSection("CarrierTextManager#updateCarrierText");
        List<SubscriptionInfo> subscriptionInfo = getSubscriptionInfo();
        int size = subscriptionInfo.size();
        int[] iArr = new int[size];
        int i = this.mSimSlotsNumber;
        int[] iArr2 = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr2[i2] = -1;
        }
        CharSequence[] charSequenceArr2 = new CharSequence[size];
        CarrierTextManagerLogger carrierTextManagerLogger = this.mLogger;
        carrierTextManagerLogger.logUpdate(size);
        boolean z3 = false;
        boolean z4 = true;
        for (int i3 = 0; i3 < size; i3++) {
            int subscriptionId = subscriptionInfo.get(i3).getSubscriptionId();
            int simSlotIndex = subscriptionInfo.get(i3).getSimSlotIndex();
            charSequenceArr2[i3] = "";
            iArr[i3] = subscriptionId;
            iArr2[simSlotIndex] = i3;
            int simStateForSlotId = this.mKeyguardUpdateMonitor.getSimStateForSlotId(simSlotIndex);
            CharSequence carrierName = subscriptionInfo.get(i3).getCarrierName();
            CharSequence carrierTextForSimState = getCarrierTextForSimState(simStateForSlotId, carrierName);
            carrierTextManagerLogger.logUpdateLoopStart(subscriptionId, simStateForSlotId, String.valueOf(carrierName));
            if (carrierTextForSimState != null) {
                charSequenceArr2[i3] = carrierTextForSimState;
                z4 = false;
            }
            if (simStateForSlotId == 5) {
                Trace.beginSection("WFC check");
                ServiceState serviceState = (ServiceState) this.mKeyguardUpdateMonitor.mServiceStates.get(Integer.valueOf(subscriptionId));
                if (serviceState != null && serviceState.getDataRegistrationState() == 0 && (serviceState.getRilDataRadioTechnology() != 18 || this.mWifiRepository.isWifiConnectedWithValidSsid())) {
                    carrierTextManagerLogger.logUpdateWfcCheck();
                    z3 = true;
                }
                Trace.endSection();
            }
        }
        CharSequence charSequenceConcatenate = null;
        if (!z4 || z3) {
            z = true;
        } else if (size != 0) {
            charSequenceConcatenate = makeCarrierStringOnEmergencyCapable(getMissingSimMessage(), subscriptionInfo.get(0).getCarrierName());
            z = true;
        } else {
            CharSequence text = getContext().getText(R.string.font_family_display_1_material);
            z = true;
            Intent intentRegisterReceiver = getContext().registerReceiver(null, new IntentFilter("android.telephony.action.SERVICE_PROVIDERS_UPDATED"));
            if (intentRegisterReceiver != null) {
                String stringExtra = intentRegisterReceiver.getBooleanExtra("android.telephony.extra.SHOW_SPN", false) ? intentRegisterReceiver.getStringExtra("android.telephony.extra.SPN") : "";
                String stringExtra2 = intentRegisterReceiver.getBooleanExtra("android.telephony.extra.SHOW_PLMN", false) ? intentRegisterReceiver.getStringExtra("android.telephony.extra.PLMN") : "";
                carrierTextManagerLogger.logUpdateFromStickyBroadcast(stringExtra2, stringExtra);
                text = Objects.equals(stringExtra2, stringExtra) ? stringExtra2 : concatenate(stringExtra2, stringExtra, this.mSeparator);
            }
            charSequenceConcatenate = makeCarrierStringOnEmergencyCapable(getMissingSimMessage(), text);
        }
        if (TextUtils.isEmpty(charSequenceConcatenate)) {
            CharSequence charSequence = this.mSeparator;
            if (size == 0) {
                charSequenceConcatenate = "";
            } else {
                StringBuilder sb = new StringBuilder();
                for (int i4 = 0; i4 < size; i4++) {
                    if (!TextUtils.isEmpty(charSequenceArr2[i4])) {
                        if (!TextUtils.isEmpty(sb)) {
                            sb.append(charSequence);
                        }
                        sb.append(charSequenceArr2[i4]);
                    }
                }
                charSequenceConcatenate = sb.toString();
            }
        }
        CharSequence carrierTextForSimState2 = getCarrierTextForSimState(8, "");
        int i5 = 0;
        while (true) {
            if (i5 >= getTelephonyManager().getActiveModemCount()) {
                break;
            }
            if (this.mSimErrorState[i5]) {
                if (z4) {
                    charSequenceConcatenate = concatenate(carrierTextForSimState2, getContext().getText(R.string.font_family_display_1_material), this.mSeparator);
                    break;
                }
                int i6 = iArr2[i5];
                if (i6 != -1) {
                    charSequenceArr2[i6] = concatenate(carrierTextForSimState2, charSequenceArr2[i6], this.mSeparator);
                } else {
                    charSequenceConcatenate = concatenate(charSequenceConcatenate, carrierTextForSimState2, this.mSeparator);
                }
            }
            i5++;
        }
        if (z3 || Settings.Global.getInt(this.mContext.getContentResolver(), QsSettingsValueProxy.AIRPLANE_MODE_ON, 0) == 0) {
            z2 = false;
            airplaneModeMessage = charSequenceConcatenate;
            charSequenceArr = charSequenceArr2;
        } else {
            z2 = z;
            charSequenceArr = charSequenceArr2;
            airplaneModeMessage = getAirplaneModeMessage();
        }
        CarrierTextCallbackInfo carrierTextCallbackInfo = new CarrierTextCallbackInfo(airplaneModeMessage, charSequenceArr, !z4, iArr, z2);
        carrierTextManagerLogger.logCallbackSentFromUpdate(carrierTextCallbackInfo);
        postToCallback(carrierTextCallbackInfo);
        Trace.endSection();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class CarrierTextCallbackInfo {
        public final boolean airplaneMode;
        public final boolean anySimReady;
        public final CharSequence carrierText;
        public final CharSequence[] listOfCarriers;
        public final int[] subscriptionIds;

        public CarrierTextCallbackInfo(CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int[] iArr, boolean z2) {
            this.carrierText = charSequence;
            this.listOfCarriers = charSequenceArr;
            this.anySimReady = z;
            this.subscriptionIds = iArr;
            this.airplaneMode = z2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CarrierTextCallbackInfo{carrierText=");
            sb.append((Object) this.carrierText);
            sb.append(", listOfCarriers=");
            sb.append(Arrays.toString(this.listOfCarriers));
            sb.append(", anySimReady=");
            sb.append(this.anySimReady);
            sb.append(", isInSatelliteMode=false, subscriptionIds=");
            sb.append(Arrays.toString(this.subscriptionIds));
            sb.append(", airplaneMode=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.airplaneMode, '}');
        }

        public CarrierTextCallbackInfo(CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int[] iArr) {
            this(charSequence, charSequenceArr, z, iArr, false);
        }
    }
}
