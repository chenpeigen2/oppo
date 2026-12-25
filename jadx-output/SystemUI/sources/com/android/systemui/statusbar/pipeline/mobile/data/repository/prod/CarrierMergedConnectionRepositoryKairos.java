package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyManager;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__IndentKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CarrierMergedConnectionRepositoryKairos implements MobileConnectionRepositoryKairos, KairosBuilder {
    public static final Companion Companion = new Companion();
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State allowNetworkSliceIndicator;
    private final State carrierId;
    private final State carrierNetworkChangeActive;
    private final State cdmaLevel;
    private final State cdmaRoaming;
    private final State dataActivityDirection;
    private final State dataConnectionState;
    private final State defaultNumberOfLevels;
    private final State hasPrioritizedNetworkCapabilities;
    private final State inflateSignalStrength;
    private final State isAllowedDuringAirplaneMode;
    private final State isEmergencyOnly;
    private final State isGsm;
    private final State isInEcmMode;
    private final State isInService;
    private final State isNonTerrestrial;
    private final State isRoaming;
    private final State isWifiDefault;
    private final State isWifiEnabled;
    private final State network;
    private final State networkName;
    private final State numberOfLevels;
    private final State operatorAlphaShort;
    private final State primaryLevel;
    private final State resolvedNetworkType;
    private final State satelliteLevel;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;
    private final TelephonyManager telephonyManager;
    private final State wifiNetwork;
    private final WifiRepository wifiRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        private final CarrierConfigRepository carrierConfigRepository;
        private final TelephonyManager telephonyManager;
        private final WifiRepository wifiRepository;

        public Factory(TelephonyManager telephonyManager, CarrierConfigRepository carrierConfigRepository, WifiRepository wifiRepository) {
            this.telephonyManager = telephonyManager;
            this.carrierConfigRepository = carrierConfigRepository;
            this.wifiRepository = wifiRepository;
        }

        public final CarrierMergedConnectionRepositoryKairos build(int i, TableLogBuffer tableLogBuffer, MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos) {
            return new CarrierMergedConnectionRepositoryKairos(i, tableLogBuffer, this.telephonyManager.createForSubscriptionId(i), this.carrierConfigRepository.getOrCreateConfigForSubId(Integer.valueOf(i)), this.wifiRepository, mobileConnectionRepositoryKairos.isInEcmMode());
        }
    }

    /* renamed from: $r8$lambda$15C_WA3wxLW-rHTS0SlqgWOLxUo, reason: not valid java name */
    public static NetworkNameModel.SimDerived m6800$r8$lambda$15C_WA3wxLWrHTS0SlqgWOLxUo(CarrierMergedConnectionRepositoryKairos carrierMergedConnectionRepositoryKairos) {
        return new NetworkNameModel.SimDerived(carrierMergedConnectionRepositoryKairos.telephonyManager.getSimOperatorName());
    }

    public CarrierMergedConnectionRepositoryKairos(int i, TableLogBuffer tableLogBuffer, TelephonyManager telephonyManager, SystemUiCarrierConfig systemUiCarrierConfig, WifiRepository wifiRepository, State state) {
        this.subId = i;
        this.tableLogBuffer = tableLogBuffer;
        this.telephonyManager = telephonyManager;
        this.wifiRepository = wifiRepository;
        this.isInEcmMode = state;
        if (telephonyManager.getSubscriptionId() != getSubId()) {
            throw new IllegalStateException(StringsKt__IndentKt.trimMargin(MutableVectorKt$$ExternalSyntheticOutline0.m("CarrierMergedRepo: TelephonyManager should be created with subId(", getSubId(), telephonyManager.getSubscriptionId(), ").\n                    | Found ", " instead."), "|").toString());
        }
        final int i2 = 0;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i2);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0);
        this.isWifiEnabled = stateBuildState;
        final int i3 = 2;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda02 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i3);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState2 = buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda02);
        this.isWifiDefault = stateBuildState2;
        final int i4 = 3;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda03 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i4);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState3 = buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda03);
        this.wifiNetwork = stateBuildState3;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5();
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        State stateCombine = CombineKt.combine(stateBuildState, stateBuildState2, stateBuildState3, carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda5);
        this.network = stateCombine;
        Boolean bool = Boolean.FALSE;
        this.cdmaRoaming = StateKt.stateOf(bool);
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6();
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.networkName = StateKt.map(stateCombine, carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda6);
        State map = StateKt.map(stateBuildState3, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i4) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.getLevel() : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
                        return Integer.valueOf(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged ? ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).getNumberOfLevels() : MobileConnectionRepositoryKairos.Companion.getDEFAULT_NUM_LEVELS());
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.getLevel() : 0);
                }
            }
        });
        this.defaultNumberOfLevels = map;
        final int i5 = 4;
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda04 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i5);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda04.f$0 = systemUiCarrierConfig;
        VarHandle.storeStoreFence();
        this.inflateSignalStrength = buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda04);
        this.numberOfLevels = MobileConnectionRepository.Companion.createNumberOfLevelsState(getInflateSignalStrength(), map);
        this.primaryLevel = StateKt.map(stateCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i5) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.getLevel() : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
                        return Integer.valueOf(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged ? ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).getNumberOfLevels() : MobileConnectionRepositoryKairos.Companion.getDEFAULT_NUM_LEVELS());
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.getLevel() : 0);
                }
            }
        });
        final int i6 = 1;
        this.cdmaLevel = StateKt.map(stateCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i6) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.getLevel() : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
                        return Integer.valueOf(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged ? ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).getNumberOfLevels() : MobileConnectionRepositoryKairos.Companion.getDEFAULT_NUM_LEVELS());
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.getLevel() : 0);
                }
            }
        });
        CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0 carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda05 = new CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda0(i6);
        carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        this.dataActivityDirection = buildState(carrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda05);
        this.resolvedNetworkType = StateKt.map(stateCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.getLevel() : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
                        return Integer.valueOf(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged ? ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).getNumberOfLevels() : MobileConnectionRepositoryKairos.Companion.getDEFAULT_NUM_LEVELS());
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.getLevel() : 0);
                }
            }
        });
        this.dataConnectionState = StateKt.map(stateCombine, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepositoryKairos$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                switch (i3) {
                    case 0:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE : ResolvedNetworkType.UnknownNetworkType.INSTANCE;
                    case 1:
                        WifiNetworkModel.CarrierMerged carrierMerged = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged != null ? carrierMerged.getLevel() : 0);
                    case 2:
                        return ((WifiNetworkModel.CarrierMerged) obj2) != null ? DataConnectionState.Connected : DataConnectionState.Disconnected;
                    case 3:
                        WifiNetworkModel wifiNetworkModel = (WifiNetworkModel) obj2;
                        return Integer.valueOf(wifiNetworkModel instanceof WifiNetworkModel.CarrierMerged ? ((WifiNetworkModel.CarrierMerged) wifiNetworkModel).getNumberOfLevels() : MobileConnectionRepositoryKairos.Companion.getDEFAULT_NUM_LEVELS());
                    default:
                        WifiNetworkModel.CarrierMerged carrierMerged2 = (WifiNetworkModel.CarrierMerged) obj2;
                        return Integer.valueOf(carrierMerged2 != null ? carrierMerged2.getLevel() : 0);
                }
            }
        });
        this.isRoaming = StateKt.stateOf(bool);
        this.carrierId = StateKt.stateOf(-1);
        this.allowNetworkSliceIndicator = StateKt.stateOf(bool);
        this.isEmergencyOnly = StateKt.stateOf(bool);
        this.operatorAlphaShort = StateKt.stateOf(null);
        Boolean bool2 = Boolean.TRUE;
        this.isInService = StateKt.stateOf(bool2);
        this.isNonTerrestrial = StateKt.stateOf(bool);
        this.isGsm = StateKt.stateOf(bool);
        this.carrierNetworkChangeActive = StateKt.stateOf(bool);
        this.satelliteLevel = StateKt.stateOf(0);
        this.isAllowedDuringAirplaneMode = StateKt.stateOf(bool2);
        this.hasPrioritizedNetworkCapabilities = StateKt.stateOf(bool);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder, com.android.systemui.KairosActivatable
    public void activate(BuildScope buildScope) {
        this.$$delegate_0.activate(buildScope);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> Events buildEvents(Function1 function1) {
        return this.$$delegate_0.buildEvents(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <K, V> Incremental buildIncremental(Function1 function1) {
        return this.$$delegate_0.buildIncremental(function1);
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public <R> State buildState(Function1 function1) {
        return this.$$delegate_0.buildState(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierName() {
        return getNetworkName();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCdmaLevel() {
        return this.cdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCdmaRoaming() {
        return this.cdmaRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataActivityDirection() {
        return this.dataActivityDirection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataConnectionState() {
        return this.dataConnectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataEnabled() {
        return this.isWifiEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getNumberOfLevels() {
        return this.numberOfLevels;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getOperatorAlphaShort() {
        return this.operatorAlphaShort;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getPrimaryLevel() {
        return this.primaryLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getResolvedNetworkType() {
        return this.resolvedNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getSatelliteLevel() {
        return this.satelliteLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    public final WifiRepository getWifiRepository() {
        return this.wifiRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isGsm() {
        return this.isGsm;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isInEcmMode() {
        return this.isInEcmMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public void setDataEnabled(boolean z) {
        this.telephonyManager.setDataEnabledForReason(0, z);
    }
}
