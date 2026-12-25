package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.CellSignalStrengthCdma;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.satellite.NtnSignalStrength;
import com.android.settingslib.Utils;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionStateKt;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List cellSignalStrengths;
        CellSignalStrengthCdma cellSignalStrengthCdma;
        NtnSignalStrength signalStrength;
        boolean z = false;
        level = 0;
        level = 0;
        int level = 0;
        z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        z = false;
        boolean z4 = false;
        z = false;
        boolean z5 = false;
        z = false;
        switch (this.$r8$classId) {
            case 0:
                SignalStrength signalStrength2 = (SignalStrength) obj2;
                if (signalStrength2 != null && signalStrength2.isGsm()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                return Integer.valueOf(((Boolean) obj2).booleanValue() ? MobileConnectionRepository.Companion.getDEFAULT_NUM_LEVELS() + 1 : MobileConnectionRepository.Companion.getDEFAULT_NUM_LEVELS());
            case 2:
                return Unit.INSTANCE;
            case 3:
                ServiceState serviceState = (ServiceState) obj2;
                if (serviceState != null && serviceState.isEmergencyOnly()) {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            case 4:
                TelephonyDisplayInfo telephonyDisplayInfo = (TelephonyDisplayInfo) obj2;
                if (telephonyDisplayInfo != null && telephonyDisplayInfo.isRoaming()) {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 5:
                ServiceState serviceState2 = (ServiceState) obj2;
                if (serviceState2 != null && serviceState2.getRoaming()) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 6:
                ServiceState serviceState3 = (ServiceState) obj2;
                if (serviceState3 != null) {
                    return serviceState3.getOperatorAlphaShort();
                }
                return null;
            case 7:
                ServiceState serviceState4 = (ServiceState) obj2;
                if (serviceState4 != null && Utils.isInService(serviceState4)) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 8:
                SignalStrength signalStrength3 = (SignalStrength) obj2;
                if (signalStrength3 != null && (cellSignalStrengths = signalStrength3.getCellSignalStrengths(CellSignalStrengthCdma.class)) != null && (cellSignalStrengthCdma = (CellSignalStrengthCdma) CollectionsKt___CollectionsKt.firstOrNull(cellSignalStrengths)) != null) {
                    level = cellSignalStrengthCdma.getLevel();
                }
                return Integer.valueOf(level);
            case 9:
                CallbackEvent.OnCarrierRoamingNtnSignalStrengthChanged onCarrierRoamingNtnSignalStrengthChanged = ((TelephonyCallbackState) obj2).getOnCarrierRoamingNtnSignalStrengthChanged();
                if (onCarrierRoamingNtnSignalStrengthChanged == null || (signalStrength = onCarrierRoamingNtnSignalStrengthChanged.getSignalStrength()) == null) {
                    return null;
                }
                return Integer.valueOf(signalStrength.getLevel());
            case 10:
                CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged = ((TelephonyCallbackState) obj2).getOnDisplayInfoChanged();
                if (onDisplayInfoChanged != null) {
                    return onDisplayInfoChanged.getTelephonyDisplayInfo();
                }
                return null;
            case 11:
                CallbackEvent.OnDataConnectionStateChanged onDataConnectionStateChanged = ((TelephonyCallbackState) obj2).getOnDataConnectionStateChanged();
                if (onDataConnectionStateChanged != null) {
                    return DataConnectionStateKt.toDataConnectionType(onDataConnectionStateChanged.getDataState());
                }
                return null;
            case 12:
                CallbackEvent.OnDataActivity onDataActivity = ((TelephonyCallbackState) obj2).getOnDataActivity();
                if (onDataActivity != null) {
                    return DataActivityModelKt.toMobileDataActivityModel(onDataActivity.getDirection());
                }
                return null;
            case 13:
                CallbackEvent.OnDisplayInfoChanged onDisplayInfoChanged2 = ((TelephonyCallbackState) obj2).getOnDisplayInfoChanged();
                if (onDisplayInfoChanged2 != null) {
                    return onDisplayInfoChanged2.getTelephonyDisplayInfo();
                }
                return null;
            case 14:
                TelephonyCallbackState telephonyCallbackState = (TelephonyCallbackState) obj2;
                Pair pair = TuplesKt.to(telephonyCallbackState.getAddedCallbackModes(), telephonyCallbackState.getRemovedCallbackModes());
                Set set = (Set) pair.component1();
                Set set2 = (Set) pair.component2();
                if (set.isEmpty() && set2.isEmpty()) {
                    return null;
                }
                return pair;
            case 15:
                SignalStrength signalStrength4 = (SignalStrength) obj2;
                return Integer.valueOf(signalStrength4 != null ? signalStrength4.getLevel() : 0);
            case 16:
                return Boolean.valueOf(!((Set) obj2).isEmpty());
            case 17:
                CallbackEvent.OnCarrierNetworkChange onCarrierNetworkChange = ((TelephonyCallbackState) obj2).getOnCarrierNetworkChange();
                if (onCarrierNetworkChange != null) {
                    return Boolean.valueOf(onCarrierNetworkChange.getActive());
                }
                return null;
            case 18:
                CallbackEvent.OnServiceStateChanged onServiceStateChanged = ((TelephonyCallbackState) obj2).getOnServiceStateChanged();
                if (onServiceStateChanged != null) {
                    return onServiceStateChanged.getServiceState();
                }
                return null;
            case 19:
                CallbackEvent.OnDataEnabledChanged onDataEnabledChanged = ((TelephonyCallbackState) obj2).getOnDataEnabledChanged();
                if (onDataEnabledChanged != null) {
                    return Boolean.valueOf(onDataEnabledChanged.getEnabled());
                }
                return null;
            case 20:
                CallbackEvent.OnSignalStrengthChanged onSignalStrengthChanged = ((TelephonyCallbackState) obj2).getOnSignalStrengthChanged();
                if (onSignalStrengthChanged != null) {
                    return onSignalStrengthChanged.getSignalStrength();
                }
                return null;
            default:
                CallbackEvent.OnCarrierRoamingNtnModeChanged onCarrierRoamingNtnModeChanged = ((TelephonyCallbackState) obj2).getOnCarrierRoamingNtnModeChanged();
                if (onCarrierRoamingNtnModeChanged != null) {
                    return Boolean.valueOf(onCarrierRoamingNtnModeChanged.getActive());
                }
                return null;
        }
    }
}
