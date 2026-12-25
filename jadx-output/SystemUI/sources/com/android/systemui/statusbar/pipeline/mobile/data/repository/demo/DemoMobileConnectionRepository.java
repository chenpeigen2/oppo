package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoMobileConnectionRepository implements MobileConnectionRepository {
    private static final String CARRIER_MERGED_NAME = "Carrier Merged Network";
    public static final Companion Companion = new Companion();
    private static final String DEMO_CARRIER_NAME = "Demo Carrier";
    private final MutableStateFlow _carrierId;
    private final MutableStateFlow _carrierNetworkChangeActive;
    private final MutableStateFlow _cdmaLevel;
    private final MutableStateFlow _dataActivityDirection;
    private final MutableStateFlow _dataConnectionState;
    private final MutableStateFlow _defaultNumberOfLevels;
    private final MutableStateFlow _inflateSignalStrength;
    private final MutableStateFlow _isEmergencyOnly;
    private final MutableStateFlow _isGsm;
    private final MutableStateFlow _isInService;
    private final MutableStateFlow _isNonTerrestrial;
    private final MutableStateFlow _isRoaming;
    private final MutableStateFlow _operatorAlphaShort;
    private final MutableStateFlow _primaryLevel;
    private final MutableStateFlow _resolvedNetworkType;
    private final MutableStateFlow _satelliteLevel;
    private final MutableStateFlow allowNetworkSliceIndicator;
    private final StateFlow carrierId;
    private final MutableStateFlow carrierName;
    private final StateFlow carrierNetworkChangeActive;
    private final StateFlow cdmaLevel;
    private final MutableStateFlow cdmaRoaming;
    private final StateFlow dataActivityDirection;
    private final StateFlow dataConnectionState;
    private final MutableStateFlow dataEnabled;
    private final MutableStateFlow hasPrioritizedNetworkCapabilities;
    private final StateFlow inflateSignalStrength;
    private final MutableStateFlow isAllowedDuringAirplaneMode;
    private final StateFlow isEmergencyOnly;
    private final StateFlow isGsm;
    private final StateFlow isInService;
    private final StateFlow isNonTerrestrial;
    private final StateFlow isRoaming;
    private final StateFlow isSoftSimCard;
    private final MutableStateFlow networkName;
    private final StateFlow numberOfLevels;
    private final StateFlow operatorAlphaShort;
    private final StateFlow primaryLevel;
    private final StateFlow resolvedNetworkType;
    private final StateFlow satelliteLevel;
    private final CoroutineScope scope;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DemoMobileConnectionRepository(int i, TableLogBuffer tableLogBuffer, CoroutineScope coroutineScope) {
        this.subId = i;
        this.tableLogBuffer = tableLogBuffer;
        this.scope = coroutineScope;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(-1);
        this._carrierId = MutableStateFlow;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable((Flow) MutableStateFlow, getTableLogBuffer(), "", "carrierId", ((Number) MutableStateFlow.getValue()).intValue());
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.carrierId = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow.getValue());
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._inflateSignalStrength = MutableStateFlow2;
        this.inflateSignalStrength = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow2, getTableLogBuffer(), "", "inflate", ((Boolean) MutableStateFlow2.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow2.getValue());
        Boolean bool2 = Boolean.TRUE;
        this.allowNetworkSliceIndicator = StateFlowKt.MutableStateFlow(bool2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isEmergencyOnly = MutableStateFlow3;
        this.isEmergencyOnly = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow3, getTableLogBuffer(), "", "emergencyOnly", ((Boolean) MutableStateFlow3.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow3.getValue());
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._isRoaming = MutableStateFlow4;
        this.isRoaming = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow4, getTableLogBuffer(), "", "roaming", ((Boolean) MutableStateFlow4.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow4.getValue());
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this._operatorAlphaShort = MutableStateFlow5;
        this.operatorAlphaShort = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow5, getTableLogBuffer(), "", "operatorName", (String) MutableStateFlow5.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow5.getValue());
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._isInService = MutableStateFlow6;
        this.isInService = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow6, getTableLogBuffer(), "", "isInService", ((Boolean) MutableStateFlow6.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow6.getValue());
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(bool);
        this._isNonTerrestrial = MutableStateFlow7;
        this.isNonTerrestrial = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow7, getTableLogBuffer(), "", "isNtn", ((Boolean) MutableStateFlow7.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow7.getValue());
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(bool);
        this._isGsm = MutableStateFlow8;
        this.isGsm = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow8, getTableLogBuffer(), "", "isGsm", ((Boolean) MutableStateFlow8.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow8.getValue());
        MutableStateFlow MutableStateFlow9 = StateFlowKt.MutableStateFlow(0);
        this._cdmaLevel = MutableStateFlow9;
        this.cdmaLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) MutableStateFlow9, getTableLogBuffer(), "", "cdmaLevel", ((Number) MutableStateFlow9.getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow9.getValue());
        MutableStateFlow MutableStateFlow10 = StateFlowKt.MutableStateFlow(0);
        this._primaryLevel = MutableStateFlow10;
        this.primaryLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) MutableStateFlow10, getTableLogBuffer(), "", "primaryLevel", ((Number) MutableStateFlow10.getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow10.getValue());
        MutableStateFlow MutableStateFlow11 = StateFlowKt.MutableStateFlow(0);
        this._satelliteLevel = MutableStateFlow11;
        this.satelliteLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) MutableStateFlow11, getTableLogBuffer(), "", "satelliteLevel", ((Number) MutableStateFlow11.getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow11.getValue());
        MutableStateFlow MutableStateFlow12 = StateFlowKt.MutableStateFlow(DataConnectionState.Disconnected);
        this._dataConnectionState = MutableStateFlow12;
        this.dataConnectionState = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow12, getTableLogBuffer(), "", (Diffable) MutableStateFlow12.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow12.getValue());
        MutableStateFlow MutableStateFlow13 = StateFlowKt.MutableStateFlow(new DataActivityModel(false, false));
        this._dataActivityDirection = MutableStateFlow13;
        this.dataActivityDirection = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow13, getTableLogBuffer(), "", (Diffable) MutableStateFlow13.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow13.getValue());
        MutableStateFlow MutableStateFlow14 = StateFlowKt.MutableStateFlow(bool);
        this._carrierNetworkChangeActive = MutableStateFlow14;
        this.carrierNetworkChangeActive = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow14, getTableLogBuffer(), "", "carrierNetworkChangeActive", ((Boolean) MutableStateFlow14.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow14.getValue());
        MutableStateFlow MutableStateFlow15 = StateFlowKt.MutableStateFlow(ResolvedNetworkType.UnknownNetworkType.INSTANCE);
        this._resolvedNetworkType = MutableStateFlow15;
        this.resolvedNetworkType = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(MutableStateFlow15, getTableLogBuffer(), "", (Diffable) MutableStateFlow15.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow15.getValue());
        MobileConnectionRepository.Companion companion2 = MobileConnectionRepository.Companion;
        MutableStateFlow MutableStateFlow16 = StateFlowKt.MutableStateFlow(Integer.valueOf(companion2.getDEFAULT_NUM_LEVELS()));
        this._defaultNumberOfLevels = MutableStateFlow16;
        this.numberOfLevels = companion2.createNumberOfLevelsFlow(coroutineScope, MutableStateFlow2, MutableStateFlow16);
        this.dataEnabled = StateFlowKt.MutableStateFlow(bool2);
        this.cdmaRoaming = StateFlowKt.MutableStateFlow(bool);
        this.networkName = StateFlowKt.MutableStateFlow(new NetworkNameModel.IntentDerived(DEMO_CARRIER_NAME));
        this.carrierName = StateFlowKt.MutableStateFlow(new NetworkNameModel.SubscriptionDerived(DEMO_CARRIER_NAME));
        this.isAllowedDuringAirplaneMode = StateFlowKt.MutableStateFlow(bool);
        this.hasPrioritizedNetworkCapabilities = StateFlowKt.MutableStateFlow(bool);
        this.isSoftSimCard = StateFlowKt.MutableStateFlow(bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCdmaLevel() {
        return this.cdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataActivityDirection() {
        return this.dataActivityDirection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataConnectionState() {
        return this.dataConnectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public /* bridge */ /* synthetic */ StateFlow getDisplayInfoNetworkType() {
        return super.getDisplayInfoNetworkType();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getNumberOfLevels() {
        return this.numberOfLevels;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getOperatorAlphaShort() {
        return this.operatorAlphaShort;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getPrimaryLevel() {
        return this.primaryLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getResolvedNetworkType() {
        return this.resolvedNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getSatelliteLevel() {
        return this.satelliteLevel;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isGsm() {
        return this.isGsm;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public Object isInEcmMode(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isSoftSimCard() {
        return this.isSoftSimCard;
    }

    public final void processCarrierMergedEvent(FakeWifiEventModel.CarrierMerged carrierMerged) {
        MutableStateFlow dataEnabled = getDataEnabled();
        Boolean bool = Boolean.TRUE;
        dataEnabled.setValue(bool);
        getNetworkName().setValue(new NetworkNameModel.IntentDerived(CARRIER_MERGED_NAME));
        getCarrierName().setValue(new NetworkNameModel.SubscriptionDerived(CARRIER_MERGED_NAME));
        this._carrierId.setValue(-1);
        MutableStateFlow cdmaRoaming = getCdmaRoaming();
        Boolean bool2 = Boolean.FALSE;
        cdmaRoaming.setValue(bool2);
        this._primaryLevel.setValue(Integer.valueOf(carrierMerged.getLevel()));
        this._cdmaLevel.setValue(Integer.valueOf(carrierMerged.getLevel()));
        this._defaultNumberOfLevels.setValue(Integer.valueOf(carrierMerged.getNumberOfLevels()));
        this._inflateSignalStrength.setValue(Boolean.valueOf(carrierMerged.getInflateSignalStrength()));
        this._dataActivityDirection.setValue(DataActivityModelKt.toMobileDataActivityModel(carrierMerged.getActivity()));
        this._resolvedNetworkType.setValue(ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE);
        this._dataConnectionState.setValue(DataConnectionState.Connected);
        this._isRoaming.setValue(bool2);
        this._isEmergencyOnly.setValue(bool2);
        this._operatorAlphaShort.setValue(null);
        this._isInService.setValue(bool);
        this._isGsm.setValue(bool2);
        this._carrierNetworkChangeActive.setValue(bool2);
        isAllowedDuringAirplaneMode().setValue(bool);
        getHasPrioritizedNetworkCapabilities().setValue(bool2);
    }

    public final void processDemoMobileEvent(FakeNetworkEventModel.Mobile mobile, ResolvedNetworkType resolvedNetworkType) {
        getDataEnabled().setValue(Boolean.TRUE);
        getNetworkName().setValue(new NetworkNameModel.IntentDerived(mobile.getName()));
        getCarrierName().setValue(new NetworkNameModel.SubscriptionDerived(mobile.getName() + " " + mobile.getSubId()));
        MutableStateFlow mutableStateFlow = this._carrierId;
        Integer carrierId = mobile.getCarrierId();
        mutableStateFlow.setValue(Integer.valueOf(carrierId != null ? carrierId.intValue() : -1));
        this._inflateSignalStrength.setValue(Boolean.valueOf(mobile.getInflateStrength()));
        getCdmaRoaming().setValue(Boolean.valueOf(mobile.getRoaming()));
        this._isRoaming.setValue(Boolean.valueOf(mobile.getRoaming()));
        MutableStateFlow mutableStateFlow2 = this._isEmergencyOnly;
        Boolean bool = Boolean.FALSE;
        mutableStateFlow2.setValue(bool);
        this._operatorAlphaShort.setValue(mobile.getName());
        MutableStateFlow mutableStateFlow3 = this._isInService;
        Integer level = mobile.getLevel();
        mutableStateFlow3.setValue(Boolean.valueOf((level != null ? level.intValue() : 0) > 0));
        this._isGsm.setValue(bool);
        MutableStateFlow mutableStateFlow4 = this._cdmaLevel;
        Integer level2 = mobile.getLevel();
        mutableStateFlow4.setValue(Integer.valueOf(level2 != null ? level2.intValue() : 0));
        MutableStateFlow mutableStateFlow5 = this._primaryLevel;
        Integer level3 = mobile.getLevel();
        mutableStateFlow5.setValue(Integer.valueOf(level3 != null ? level3.intValue() : 0));
        this._dataConnectionState.setValue(DataConnectionState.Connected);
        MutableStateFlow mutableStateFlow6 = this._dataActivityDirection;
        Integer activity = mobile.getActivity();
        mutableStateFlow6.setValue(DataActivityModelKt.toMobileDataActivityModel(activity != null ? activity.intValue() : 0));
        this._carrierNetworkChangeActive.setValue(Boolean.valueOf(mobile.getCarrierNetworkChange()));
        this._resolvedNetworkType.setValue(resolvedNetworkType);
        this._isNonTerrestrial.setValue(Boolean.valueOf(mobile.getNtn()));
        isAllowedDuringAirplaneMode().setValue(bool);
        getHasPrioritizedNetworkCapabilities().setValue(Boolean.valueOf(mobile.getSlice()));
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public void setDataEnabled(boolean z) {
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow getCdmaRoaming() {
        return this.cdmaRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow getDataEnabled() {
        return this.dataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }
}
