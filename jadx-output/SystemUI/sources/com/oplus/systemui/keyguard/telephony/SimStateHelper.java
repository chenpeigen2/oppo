package com.oplus.systemui.keyguard.telephony;

import android.content.Context;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.OplusTelephonyManager;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.telephony.euicc.EuiccManager;
import android.util.Log;
import android.util.SparseBooleanArray;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.qs.OplusQuickSettingsEx;
import com.oplus.systemui.aod.controller.BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0;
import com.oplus.systemui.qs.utils.SimStateUtil;
import com.oplus.telephony.CarrierLockInfo;
import com.oplus.telephony.RadioManager;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.CustomizeFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SimStateHelper {
    private static final String FEATURE_AVAILABLE = "1";
    private static final String MTK_GEMINI_FEATURE = "mtk.gemini.support";
    private static final String OPLUS_PIN_RETRY_REMAINS_SIM_0 = "oplus.radio.sim.retry.pin1";
    private static final String OPLUS_PIN_RETRY_REMAINS_SIM_1 = "oplus.radio.sim.retry.pin1.2";
    private static final String OPLUS_PUK_RETRY_REMAINS_SIM_0 = "oplus.radio.sim.retry.puk1";
    private static final String OPLUS_PUK_RETRY_REMAINS_SIM_1 = "oplus.radio.sim.retry.puk1.2";
    private static final String PLATFORM_QCOM_STRING = "oplus.hw.manufacturer.qualcomm";
    private static final String TAG = "SimStateHelper";
    public static boolean isMultiSimEnable;
    public static boolean isPukUnlockEnable;
    private static volatile SimStateHelper sInstance;
    private final Context mContext;
    public boolean mHasEmergencyOnlySim1;
    public boolean mHasEmergencyOnlySim2;
    public boolean mHasServiceSim1;
    public boolean mHasServiceSim2;
    private TelephonyManager telephonyManager;
    public static final Companion Companion = new Companion();
    private static final Set<Integer> RESTRICT_OPERATOR_CODE = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 3, 6});
    public static int phoneCount = 1;
    private final SparseBooleanArray mEsimLockedState = new SparseBooleanArray();
    private final SparseBooleanArray mSimPinWasUnlocked = new SparseBooleanArray();
    private volatile KeyguardSecurityModel.SecurityMode securityMode = KeyguardSecurityModel.SecurityMode.Invalid;
    private final HashMap<Integer, SimData> mSimDatas = new HashMap<>();
    private final HashMap<Integer, SimData> simDataBySlotId = new HashMap<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SimStateHelper getInstance(Context context) {
            if (SimStateHelper.sInstance == null) {
                synchronized (SimStateHelper.class) {
                    if (SimStateHelper.sInstance == null) {
                        SimStateHelper.sInstance = new SimStateHelper(context);
                    }
                }
            }
            SimStateHelper simStateHelper = SimStateHelper.sInstance;
            simStateHelper.getClass();
            return simStateHelper;
        }

        public final int getPhoneCount() {
            return SimStateHelper.phoneCount;
        }

        public final String hexString2BinaryString(String str) {
            StringBuilder sb = new StringBuilder();
            if (str == null) {
                return null;
            }
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                String strSubstring = str.substring(i, i2);
                char cCharAt = str.charAt(i);
                if ((Intrinsics.compare((int) cCharAt, 48) >= 0 && Intrinsics.compare((int) cCharAt, 57) <= 0) || ((Intrinsics.compare((int) cCharAt, 97) >= 0 && Intrinsics.compare((int) cCharAt, 102) <= 0) || (Intrinsics.compare((int) cCharAt, 65) >= 0 && Intrinsics.compare((int) cCharAt, 70) <= 0))) {
                    CharsKt__CharJVMKt.checkRadix(16);
                    sb.append(toBinary(Integer.parseInt(strSubstring, 16), 4));
                }
                i = i2;
            }
            return sb.toString();
        }

        public final String toBinary(int i, int i2) {
            String strSubstring = Integer.toBinaryString(1 << i2).substring(1);
            String binaryString = Integer.toBinaryString(i);
            return binaryString.length() < i2 ? strSubstring.substring(binaryString.length()).concat(binaryString) : binaryString;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class SimData {
        public int mSimState;
        public int mSlotId;
        public int mSubId;

        public SimData(int i, int i2, int i3) {
            this.mSubId = i;
            this.mSlotId = i2;
            this.mSimState = i3;
        }

        public final SimData copy(int i, int i2, int i3) {
            return new SimData(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SimData)) {
                return false;
            }
            SimData simData = (SimData) obj;
            return this.mSubId == simData.mSubId && this.mSlotId == simData.mSlotId && this.mSimState == simData.mSimState;
        }

        public final int getMSimState() {
            return this.mSimState;
        }

        public final int getMSlotId() {
            return this.mSlotId;
        }

        public final int getMSubId() {
            return this.mSubId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.mSimState) + MonoSpline$$ExternalSyntheticOutline0.m(this.mSlotId, Integer.hashCode(this.mSubId) * 31, 31);
        }

        public final void setMSimState(int i) {
            this.mSimState = i;
        }

        public final void setMSlotId(int i) {
            this.mSlotId = i;
        }

        public final void setMSubId(int i) {
            this.mSubId = i;
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.mSubId, "}", FloatList$$ExternalSyntheticOutline0.m("SimData{state=", this.mSimState, this.mSlotId, ",slotId=", ",mSubId="));
        }
    }

    public SimStateHelper(Context context) {
        this.mContext = context;
        context.getClass();
        boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature(PLATFORM_QCOM_STRING);
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        phoneCount = telephonyManager.getPhoneCount();
        isMultiSimEnable = telephonyManager.isMultiSimEnabled();
        isPukUnlockEnable = context.getResources().getBoolean(R.bool.config_enable_puk_unlock_screen);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m(", sIsPukUnlockEnable=", "SimStateHelper-->", KeyguardLogger$$ExternalSyntheticOutline0.m("loadMSimInfo(), phoneCount=", phoneCount, ", isPlatformQcom=", ", isMultiSimEnable=", zHasSystemFeature), isMultiSimEnable, isPukUnlockEnable));
        }
        Object systemService = context.getSystemService("phone");
        this.telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
    }

    public static final SimStateHelper getInstance(Context context) {
        return Companion.getInstance(context);
    }

    private final Integer getSimLockOperator() {
        SimStateUtil.INSTANCE.getClass();
        if (SimStateUtil.isChannelLockSupport()) {
            RadioManager radioManagerCreateForSlotId = RadioManager.createForSlotId(this.mContext, 0);
            CarrierLockInfo carrierLockInfo = radioManagerCreateForSlotId != null ? radioManagerCreateForSlotId.getCarrierLockInfo() : null;
            if (carrierLockInfo != null) {
                int operator = carrierLockInfo.getOperator();
                Integer numValueOf = Integer.valueOf(operator);
                ExifInterface$$ExternalSyntheticOutline1.m(operator, "sts sim lock operator: ", TAG);
                return numValueOf;
            }
        } else {
            Bundle bundleRequestForTelephonyEvent = requestForTelephonyEvent(0, 6008, null);
            if (bundleRequestForTelephonyEvent != null) {
                int i = bundleRequestForTelephonyEvent.getInt("result");
                Integer numValueOf2 = Integer.valueOf(i);
                ExifInterface$$ExternalSyntheticOutline1.m(i, "sim lock operator: ", TAG);
                return numValueOf2;
            }
        }
        return null;
    }

    public static boolean isVoWifiState(int i) {
        return ((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getQsNetworkControllerEx().isVoWifiState(i);
    }

    public final int getLockState(int i) {
        Bundle bundle = new Bundle();
        SimStateUtil.INSTANCE.getClass();
        if (SimStateUtil.isChannelLockSupport()) {
            RadioManager radioManagerCreateForSlotId = RadioManager.createForSlotId(this.mContext, i);
            int carrierLockState = radioManagerCreateForSlotId != null ? radioManagerCreateForSlotId.getCarrierLockState() : -1;
            ExifInterface$$ExternalSyntheticOutline1.m("sts slot:", i, carrierLockState, ", lock state:", TAG);
            return carrierLockState;
        }
        if (i == 0) {
            bundle = requestForTelephonyEvent(0, 6016, null);
        } else if (1 == i) {
            bundle = requestForTelephonyEvent(1, 6017, null);
        } else {
            Log.d(TAG, "slot is not 0 or 1, so return -1");
        }
        Log.d(TAG, "slot:" + i + ", lock state:" + bundle);
        if (bundle != null) {
            return bundle.getInt("result");
        }
        return -1;
    }

    public final KeyguardSecurityModel.SecurityMode getSecurityMode() {
        return this.securityMode;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] getSimPinLockedIds() {
        /*
            r9 = this;
            int r0 = com.oplus.systemui.keyguard.telephony.SimStateHelper.phoneCount
            r1 = 0
            r2 = r1
        L4:
            if (r2 >= r0) goto L57
            int[] r3 = android.telephony.SubscriptionManager.getSubId(r2)
            java.lang.String r4 = "SimStateHelper-->"
            java.lang.String r5 = "SystemUi--Keyguard"
            java.lang.String r6 = "Keyguard"
            if (r3 == 0) goto L43
            int r7 = r3.length
            if (r7 != 0) goto L17
            r7 = 1
            goto L18
        L17:
            r7 = r1
        L18:
            if (r7 != 0) goto L43
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto L33
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r6 == 0) goto L33
            r6 = r3[r1]
            java.lang.String r7 = "getSimPinLockedIds(), slotId="
            java.lang.String r8 = ", mSubId="
            java.lang.String r4 = com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(r7, r2, r6, r8, r4)
            android.util.Log.d(r5, r4)
        L33:
            r4 = r3[r1]
            int r4 = r9.getSimState(r4)
            r5 = 2
            if (r4 != r5) goto L54
            r9 = r3[r1]
            int[] r9 = new int[]{r2, r9}
            return r9
        L43:
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L54
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r3 == 0) goto L54
            java.lang.String r3 = "getSimPinLockedIds(), getSubId null, slotId="
            com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r2, r3, r4, r5)
        L54:
            int r2 = r2 + 1
            goto L4
        L57:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.telephony.SimStateHelper.getSimPinLockedIds():int[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] getSimPukLockedIds() {
        /*
            r9 = this;
            int r0 = com.oplus.systemui.keyguard.telephony.SimStateHelper.phoneCount
            r1 = 0
            r2 = r1
        L4:
            if (r2 >= r0) goto L57
            int[] r3 = android.telephony.SubscriptionManager.getSubId(r2)
            java.lang.String r4 = "SimStateHelper-->"
            java.lang.String r5 = "SystemUi--Keyguard"
            java.lang.String r6 = "Keyguard"
            if (r3 == 0) goto L43
            int r7 = r3.length
            if (r7 != 0) goto L17
            r7 = 1
            goto L18
        L17:
            r7 = r1
        L18:
            if (r7 != 0) goto L43
            boolean r7 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r7 == 0) goto L33
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r6 == 0) goto L33
            r6 = r3[r1]
            java.lang.String r7 = "getSimPukLockedIds(), slotId="
            java.lang.String r8 = ", mSubId="
            java.lang.String r4 = com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m(r7, r2, r6, r8, r4)
            android.util.Log.d(r5, r4)
        L33:
            r4 = r3[r1]
            int r4 = r9.getSimState(r4)
            r5 = 3
            if (r4 != r5) goto L54
            r9 = r3[r1]
            int[] r9 = new int[]{r2, r9}
            return r9
        L43:
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r3 == 0) goto L54
            boolean r3 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r6)
            if (r3 == 0) goto L54
            java.lang.String r3 = "getSimPukLockedIds(), getSubId null, slotId="
            com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0.m(r2, r3, r4, r5)
        L54:
            int r2 = r2 + 1
            goto L4
        L57:
            r9 = 0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.telephony.SimStateHelper.getSimPukLockedIds():int[]");
    }

    public final int getSimState(int i) {
        HashMap<Integer, SimData> map = this.mSimDatas;
        map.getClass();
        if (!map.containsKey(Integer.valueOf(i))) {
            return 0;
        }
        SimData simData = this.mSimDatas.get(Integer.valueOf(i));
        simData.getClass();
        return simData.getMSimState();
    }

    public final int getSimStateBySlotId(int i) {
        HashMap<Integer, SimData> map = this.simDataBySlotId;
        map.getClass();
        if (!map.containsKey(Integer.valueOf(i))) {
            return 0;
        }
        SimData simData = this.simDataBySlotId.get(Integer.valueOf(i));
        simData.getClass();
        return simData.getMSimState();
    }

    public final void handleServiceStateChanged(int i, ServiceState serviceState) {
        int voiceRegState;
        boolean z = serviceState != null && (serviceState.isEmergencyOnly() || ((voiceRegState = serviceState.getVoiceRegState()) == 1 ? !(serviceState.getDataRegState() == 1 || serviceState.getDataRegState() == 3 || serviceState.getDataRegState() == 2) : !(voiceRegState != 2 && voiceRegState == 3)));
        boolean z2 = serviceState != null && serviceState.isEmergencyOnly();
        if (i == 0) {
            z = (z == this.mHasServiceSim1 && z2 == this.mHasEmergencyOnlySim1) ? false : true;
            this.mHasServiceSim1 = z;
            this.mHasEmergencyOnlySim1 = z2;
        } else if (i == 1) {
            z = (z == this.mHasServiceSim2 && z2 == this.mHasEmergencyOnlySim2) ? false : true;
            this.mHasServiceSim2 = z;
            this.mHasEmergencyOnlySim2 = z2;
        }
        if (z && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sb = new StringBuilder("SimStateHelper-->");
            sb.append("handleServiceStateChanged(" + i + "), voiceRegState = " + (serviceState != null ? Integer.valueOf(serviceState.getVoiceRegState()) : null) + ", getDataRegState = " + (serviceState != null ? Integer.valueOf(serviceState.getDataRegState()) : null) + ", isEmergencyOnly = " + z2);
            Log.d("SystemUi--Keyguard", sb.toString());
        }
    }

    public final void handleSimStateChanged(int i, int i2, int i3) {
        TelephonyManager telephonyManager;
        if (!SubscriptionManager.isValidSubscriptionId(i)) {
            if (i3 == 1) {
                HashMap<Integer, SimData> map = this.mSimDatas;
                map.getClass();
                for (SimData simData : map.values()) {
                    simData.getClass();
                    if (simData.getMSlotId() == i2) {
                        simData.setMSimState(1);
                    }
                }
            }
            if ((i3 == 0 || i3 == 6) && isEsimLockedBySlot(i2)) {
                HashMap<Integer, SimData> map2 = this.mSimDatas;
                map2.getClass();
                Iterator<SimData> it = map2.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SimData next = it.next();
                    next.getClass();
                    if (next.getMSlotId() == i2) {
                        if (next.getMSimState() == 2 && (telephonyManager = this.telephonyManager) != null && telephonyManager.getSimState(i2) == 2) {
                            KgdLogUtil.w(TAG, "handleValidSubscriptionIdForEsim, current is SIM_STATE_PIN_REQUIRED, ignore " + i3);
                            break;
                        }
                        next.setMSimState(i3);
                    }
                }
            }
        }
        HashMap<Integer, SimData> map3 = this.mSimDatas;
        map3.getClass();
        SimData simData2 = map3.get(Integer.valueOf(i));
        updateSimPinAlreadyUnlocked(simData2, i2, i3);
        if (simData2 == null) {
            simData2 = new SimData(i, i2, i3);
            this.mSimDatas.put(Integer.valueOf(i), simData2);
        } else {
            simData2.setMSubId(i);
            simData2.setMSlotId(i2);
            simData2.setMSimState(i3);
        }
        updateSimDataBySlotId(i, i2, i3);
        boolean zIsEsimLocked = isEsimLocked(i);
        this.mEsimLockedState.put(i2, zIsEsimLocked);
        KgdLogUtil.i(TAG, "handleSimStateChanged(), " + simData2 + ",isEsimLocked=" + zIsEsimLocked);
    }

    public final boolean isAirPlaneMode() {
        return Settings.Global.getInt(this.mContext.getContentResolver(), QsSettingsValueProxy.AIRPLANE_MODE_ON, 0) != 0;
    }

    public final boolean isEmergencyOnlyBySlot(int i, int i2, boolean z) {
        return i < 2 ? !(i != 1 || !z || isVoWifiState(0) || isVoWifiState(1)) : !(i2 == 0 ? !this.mHasEmergencyOnlySim1 || isVoWifiState(0) : !(i2 == 1 && this.mHasEmergencyOnlySim2 && !isVoWifiState(1)));
    }

    public final boolean isEsimLocked(int i) {
        Context context;
        Object systemService;
        SubscriptionInfo activeSubscriptionInfo;
        return CustomizeFeatureOption.sIsSupportEsimCard && (context = this.mContext) != null && i != -1 && (systemService = context.getSystemService("euicc")) != null && ((EuiccManager) systemService).isEnabled() && this.mContext.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0 && (activeSubscriptionInfo = SubscriptionManager.from(this.mContext).getActiveSubscriptionInfo(i)) != null && activeSubscriptionInfo.isEmbedded();
    }

    public final boolean isEsimLockedBySlot(int i) {
        if (CustomizeFeatureOption.sIsSupportEsimCard) {
            return this.mEsimLockedState.get(i);
        }
        return false;
    }

    public final boolean isFeatureValid(int i) {
        SimStateUtil.INSTANCE.getClass();
        if (SimStateUtil.isChannelLockSupport()) {
            RadioManager radioManagerCreateForSlotId = RadioManager.createForSlotId(this.mContext, 0);
            CarrierLockInfo carrierLockInfo = radioManagerCreateForSlotId != null ? radioManagerCreateForSlotId.getCarrierLockInfo() : null;
            String strHexString2BinaryString = Companion.hexString2BinaryString(carrierLockInfo != null ? carrierLockInfo.getFeature() : null);
            Fragment$5$$ExternalSyntheticOutline0.m("sts isFeatureValid--isFeatureValidString:", strHexString2BinaryString, TAG);
            if (strHexString2BinaryString != null && strHexString2BinaryString.length() > i && i >= 0) {
                String strSubstring = strHexString2BinaryString.substring(i, i + 1);
                Log.d(TAG, "isFeatureValid()>>value:".concat(strSubstring));
                return "1".equals(strSubstring);
            }
        } else {
            Bundle bundleRequestForTelephonyEvent = requestForTelephonyEvent(0, 6022, new Bundle());
            if (bundleRequestForTelephonyEvent != null) {
                String strHexString2BinaryString2 = Companion.hexString2BinaryString(bundleRequestForTelephonyEvent.getString("result"));
                Fragment$5$$ExternalSyntheticOutline0.m("isFeatureValid--isFeatureValidString:", strHexString2BinaryString2, TAG);
                if (strHexString2BinaryString2 != null && strHexString2BinaryString2.length() > i && i >= 0) {
                    String strSubstring2 = strHexString2BinaryString2.substring(i, i + 1);
                    Log.d(TAG, "isFeatureValid()>>value:".concat(strSubstring2));
                    return "1".equals(strSubstring2);
                }
            }
        }
        return false;
    }

    public final boolean isLockOperator() {
        Integer simLockOperator = getSimLockOperator();
        return simLockOperator != null && simLockOperator.intValue() > 0;
    }

    public final boolean isLockRestrictOperator() {
        Integer simLockOperator = getSimLockOperator();
        return simLockOperator != null && RESTRICT_OPERATOR_CODE.contains(simLockOperator);
    }

    public final boolean isSimPinAlreadyUnlocked(int i) {
        return this.mSimPinWasUnlocked.get(i, false);
    }

    public final boolean isSimPinSecure() {
        HashMap<Integer, SimData> map = this.mSimDatas;
        if (map != null && !map.isEmpty()) {
            for (SimData simData : this.mSimDatas.values()) {
                simData.getClass();
                if (simData.getMSimState() == 2 || simData.getMSimState() == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void refreshSimState(int i, int i2, int i3) {
        HashMap<Integer, SimData> map = this.mSimDatas;
        map.getClass();
        SimData simData = map.get(Integer.valueOf(i));
        updateSimPinAlreadyUnlocked(simData, i2, i3);
        if (simData != null && simData.getMSimState() == 5 && i3 == 2) {
            return;
        }
        if (simData == null) {
            simData = new SimData(i, i2, i3);
            this.mSimDatas.put(Integer.valueOf(i), simData);
        } else {
            simData.setMSimState(i3);
        }
        updateSimDataBySlotId(i, i2, i3);
        boolean zIsEsimLocked = isEsimLocked(i);
        this.mEsimLockedState.put(i2, zIsEsimLocked);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "SimStateHelper-->".concat("refreshSimState(), " + simData + ",isEsimLocked=" + zIsEsimLocked));
        }
    }

    public final Bundle requestForTelephonyEvent(int i, int i2, Bundle bundle) {
        return OplusTelephonyManager.getInstance(this.mContext).requestForTelephonyEvent(i, i2, bundle);
    }

    public final void setSecurityMode() {
        int i = phoneCount;
        for (int i2 = 0; i2 < i; i2++) {
            int[] subId = SubscriptionManager.getSubId(i2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                BaseAodClockLayoutController$bindSceneViewHolder$2$$ExternalSyntheticOutline0.m(subId != null ? subId.length : -1, "setSecurityMode subId: ", "SystemUi--Keyguard", new StringBuilder("SimStateHelper-->"));
            }
            if (subId != null) {
                if (subId.length == 0) {
                    continue;
                } else {
                    int simState = getSimState(subId[0]);
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        KeyguardService$$ExternalSyntheticOutline0.m(simState, "setSecurityMode simState: ", "SimStateHelper-->", "SystemUi--Keyguard");
                    }
                    if (simState == 2) {
                        this.securityMode = KeyguardSecurityModel.SecurityMode.SimPin;
                        return;
                    } else if (simState == 3 && isPukUnlockEnable) {
                        this.securityMode = KeyguardSecurityModel.SecurityMode.SimPuk;
                        return;
                    }
                }
            }
        }
        this.securityMode = KeyguardSecurityModel.SecurityMode.None;
    }

    public final boolean showNoNetwork() {
        SimStateHelper companion = Companion.getInstance(this.mContext);
        return (companion.mHasServiceSim1 || companion.mHasServiceSim2 || isVoWifiState(0) || isVoWifiState(1)) ? false : true;
    }

    public final void updateSimDataBySlotId(int i, int i2, int i3) {
        HashMap<Integer, SimData> map = this.simDataBySlotId;
        map.getClass();
        SimData simData = map.get(Integer.valueOf(i2));
        if (simData == null) {
            this.simDataBySlotId.put(Integer.valueOf(i2), new SimData(i, i2, i3));
        } else {
            simData.setMSubId(i);
            simData.setMSlotId(i2);
            simData.setMSimState(i3);
        }
    }

    public final void updateSimPinAlreadyUnlocked(SimData simData, int i, int i2) {
        if (i2 != 5 || simData == null || simData.getMSimState() != 2) {
            this.mSimPinWasUnlocked.append(i, false);
            return;
        }
        this.mSimPinWasUnlocked.append(i, true);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "updateSimPinAlreadyUnlocked(), slotId =", "SimStateHelper-->", "SystemUi--Keyguard");
        }
    }
}
