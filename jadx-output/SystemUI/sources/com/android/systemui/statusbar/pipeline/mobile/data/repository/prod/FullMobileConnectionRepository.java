package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.util.IndentingPrintWriter;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class FullMobileConnectionRepository implements MobileConnectionRepository {
    public static final String COL_CARRIER_ID = "carrierId";
    public static final String COL_CARRIER_NETWORK_CHANGE = "carrierNetworkChangeActive";
    public static final String COL_CDMA_LEVEL = "cdmaLevel";
    public static final String COL_EMERGENCY = "emergencyOnly";
    public static final String COL_IS_GSM = "isGsm";
    public static final String COL_IS_IN_SERVICE = "isInService";
    public static final String COL_IS_NTN = "isNtn";
    public static final String COL_OPERATOR = "operatorName";
    public static final String COL_PRIMARY_LEVEL = "primaryLevel";
    public static final String COL_ROAMING = "roaming";
    public static final String COL_SATELLITE_LEVEL = "satelliteLevel";
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _isCarrierMerged;
    private final StateFlow activeRepo;
    private final StateFlow allowNetworkSliceIndicator;
    private final StateFlow carrierId;
    private final Lazy carrierMergedRepo$delegate;
    private final CarrierMergedConnectionRepository.Factory carrierMergedRepoFactory;
    private final StateFlow carrierName;
    private final StateFlow carrierNetworkChangeActive;
    private final StateFlow cdmaLevel;
    private final StateFlow cdmaRoaming;
    private final StateFlow dataActivityDirection;
    private final StateFlow dataConnectionState;
    private final StateFlow dataEnabled;
    private final NetworkNameModel defaultNetworkName;
    private final StateFlow displayInfoNetworkType;
    private final StateFlow hasPrioritizedNetworkCapabilities;
    private final StateFlow inflateSignalStrength;
    private final StateFlow isAllowedDuringAirplaneMode;
    private final StateFlow isCarrierMerged;
    private final StateFlow isEmergencyOnly;
    private final StateFlow isGsm;
    private final StateFlow isInService;
    private final StateFlow isNonTerrestrial;
    private final StateFlow isRoaming;
    private final StateFlow isSoftSimCard;
    private final Lazy mobileRepo$delegate;
    private final MobileConnectionRepositoryImpl.Factory mobileRepoFactory;
    private final StateFlow networkName;
    private final String networkNameSeparator;
    private final StateFlow numberOfLevels;
    private final StateFlow operatorAlphaShort;
    private final StateFlow primaryLevel;
    private final StateFlow resolvedNetworkType;
    private final StateFlow satelliteLevel;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        public static final Companion Companion = new Companion();
        private final CarrierMergedConnectionRepository.Factory carrierMergedRepoFactory;
        private final TableLogBufferFactory logFactory;
        private final MobileConnectionRepositoryImpl.Factory mobileRepoFactory;
        private final CoroutineScope scope;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public final String tableBufferLogName(int i) {
                return ActionsConstraints$$ExternalSyntheticOutline0.m(i, "MobileConnectionLog[", "]");
            }
        }

        public Factory(CoroutineScope coroutineScope, TableLogBufferFactory tableLogBufferFactory, MobileConnectionRepositoryImpl.Factory factory, CarrierMergedConnectionRepository.Factory factory2) {
            this.scope = coroutineScope;
            this.logFactory = tableLogBufferFactory;
            this.mobileRepoFactory = factory;
            this.carrierMergedRepoFactory = factory2;
        }

        public final FullMobileConnectionRepository build(int i, boolean z, Flow flow, NetworkNameModel networkNameModel, String str) {
            return new FullMobileConnectionRepository(i, z, this.logFactory.getOrCreate(Companion.tableBufferLogName(i), 100), flow, networkNameModel, str, this.scope, this.mobileRepoFactory, this.carrierMergedRepoFactory);
        }
    }

    public static MobileConnectionRepository $r8$lambda$dP86PTaeECz4aoWxzvHh54p2J3k(FullMobileConnectionRepository fullMobileConnectionRepository, boolean z) {
        return z ? fullMobileConnectionRepository.getCarrierMergedRepo() : fullMobileConnectionRepository.getMobileRepo();
    }

    public FullMobileConnectionRepository(int i, boolean z, TableLogBuffer tableLogBuffer, Flow flow, NetworkNameModel networkNameModel, String str, CoroutineScope coroutineScope, MobileConnectionRepositoryImpl.Factory factory, CarrierMergedConnectionRepository.Factory factory2) {
        this.subId = i;
        this.tableLogBuffer = tableLogBuffer;
        this.defaultNetworkName = networkNameModel;
        this.networkNameSeparator = str;
        this.mobileRepoFactory = factory;
        this.carrierMergedRepoFactory = factory2;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z));
        this._isCarrierMerged = MutableStateFlow;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(MutableStateFlow, getTableLogBuffer(), "", "isCarrierMerged", z);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(z));
        this.isCarrierMerged = stateFlowStateIn;
        FullMobileConnectionRepository$$ExternalSyntheticLambda0 fullMobileConnectionRepository$$ExternalSyntheticLambda0 = new FullMobileConnectionRepository$$ExternalSyntheticLambda0();
        fullMobileConnectionRepository$$ExternalSyntheticLambda0.f$0 = this;
        fullMobileConnectionRepository$$ExternalSyntheticLambda0.f$1 = flow;
        VarHandle.storeStoreFence();
        this.mobileRepo$delegate = LazyKt__LazyJVMKt.lazy(fullMobileConnectionRepository$$ExternalSyntheticLambda0);
        FullMobileConnectionRepository$$ExternalSyntheticLambda1 fullMobileConnectionRepository$$ExternalSyntheticLambda1 = new FullMobileConnectionRepository$$ExternalSyntheticLambda1();
        fullMobileConnectionRepository$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.carrierMergedRepo$delegate = LazyKt__LazyJVMKt.lazy(fullMobileConnectionRepository$$ExternalSyntheticLambda1);
        MobileConnectionRepository carrierMergedRepo = z ? getCarrierMergedRepo() : getMobileRepo();
        FullMobileConnectionRepository$$ExternalSyntheticLambda2 fullMobileConnectionRepository$$ExternalSyntheticLambda2 = new FullMobileConnectionRepository$$ExternalSyntheticLambda2();
        fullMobileConnectionRepository$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(stateFlowStateIn);
        FullMobileConnectionRepository$activeRepo$lambda$3$$inlined$mapDirect$1 fullMobileConnectionRepository$activeRepo$lambda$3$$inlined$mapDirect$1 = new FullMobileConnectionRepository$activeRepo$lambda$3$$inlined$mapDirect$1();
        fullMobileConnectionRepository$activeRepo$lambda$3$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        fullMobileConnectionRepository$activeRepo$lambda$3$$inlined$mapDirect$1.$callee$inlined = fullMobileConnectionRepository$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(fullMobileConnectionRepository$activeRepo$lambda$3$$inlined$mapDirect$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), carrierMergedRepo);
        this.activeRepo = stateFlowStateIn2;
        this.carrierId = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCarrierId().getValue());
        this.cdmaRoaming = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCdmaRoaming().getValue());
        this.isEmergencyOnly = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$3(3, null)), getTableLogBuffer(), "", "emergencyOnly", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isEmergencyOnly().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isEmergencyOnly().getValue());
        this.isRoaming = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$4(3, null)), getTableLogBuffer(), "", "roaming", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isRoaming().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isRoaming().getValue());
        this.operatorAlphaShort = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$5(3, null)), getTableLogBuffer(), "", "operatorName", (String) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getOperatorAlphaShort().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getOperatorAlphaShort().getValue());
        this.isInService = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$6(3, null)), getTableLogBuffer(), "", "isInService", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isInService().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isInService().getValue());
        this.isNonTerrestrial = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$7(3, null)), getTableLogBuffer(), "", "isNtn", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isNonTerrestrial().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isNonTerrestrial().getValue());
        this.isGsm = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$8(3, null)), getTableLogBuffer(), "", "isGsm", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isGsm().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isGsm().getValue());
        this.cdmaLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$9(3, null)), getTableLogBuffer(), "", "cdmaLevel", ((Number) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCdmaLevel().getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCdmaLevel().getValue());
        this.primaryLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$10(3, null)), getTableLogBuffer(), "", "primaryLevel", ((Number) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getPrimaryLevel().getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getPrimaryLevel().getValue());
        this.satelliteLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$11(3, null)), getTableLogBuffer(), "", "satelliteLevel", ((Number) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getSatelliteLevel().getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getSatelliteLevel().getValue());
        this.dataConnectionState = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$12(3, null)), getTableLogBuffer(), "", (Diffable) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getDataConnectionState().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getDataConnectionState().getValue());
        this.dataActivityDirection = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$13(3, null)), getTableLogBuffer(), "", (Diffable) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getDataActivityDirection().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getDataActivityDirection().getValue());
        this.carrierNetworkChangeActive = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$14(3, null)), getTableLogBuffer(), "", "carrierNetworkChangeActive", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCarrierNetworkChangeActive().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCarrierNetworkChangeActive().getValue());
        this.resolvedNetworkType = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$15(3, null)), getTableLogBuffer(), "", (Diffable) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getResolvedNetworkType().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getResolvedNetworkType().getValue());
        this.dataEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$16(3, null)), getTableLogBuffer(), "", "dataEnabled", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getDataEnabled().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getDataEnabled().getValue());
        this.inflateSignalStrength = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$17(3, null)), getTableLogBuffer(), "", "inflate", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getInflateSignalStrength().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getInflateSignalStrength().getValue());
        this.allowNetworkSliceIndicator = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$18(3, null)), getTableLogBuffer(), "", "allowSlice", ((Boolean) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getAllowNetworkSliceIndicator().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getAllowNetworkSliceIndicator().getValue());
        this.numberOfLevels = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$19(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getNumberOfLevels().getValue());
        this.networkName = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$20(3, null)), getTableLogBuffer(), "intent", (Diffable) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getNetworkName().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getNetworkName().getValue());
        this.carrierName = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$21(3, null)), getTableLogBuffer(), "sub", (Diffable) ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCarrierName().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getCarrierName().getValue());
        this.isAllowedDuringAirplaneMode = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$22(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isAllowedDuringAirplaneMode().getValue());
        this.hasPrioritizedNetworkCapabilities = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$23(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getHasPrioritizedNetworkCapabilities().getValue());
        this.isSoftSimCard = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$24(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).isSoftSimCard().getValue());
        this.displayInfoNetworkType = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$25(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((MobileConnectionRepository) stateFlowStateIn2.getValue()).getDisplayInfoNetworkType().getValue());
    }

    public static /* synthetic */ void getActiveRepo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    private final MobileConnectionRepository getCarrierMergedRepo() {
        return (MobileConnectionRepository) this.carrierMergedRepo$delegate.getValue();
    }

    private final MobileConnectionRepository getMobileRepo() {
        return (MobileConnectionRepository) this.mobileRepo$delegate.getValue();
    }

    public final void dump(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("MobileConnectionRepository[" + getSubId() + "]");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("carrierMerged=" + this._isCarrierMerged.getValue());
        indentingPrintWriter.print("Type (cellular or carrier merged): ");
        MobileConnectionRepository mobileConnectionRepository = (MobileConnectionRepository) this.activeRepo.getValue();
        if (mobileConnectionRepository instanceof CarrierMergedConnectionRepository) {
            indentingPrintWriter.println("Carrier merged");
        } else if (mobileConnectionRepository instanceof MobileConnectionRepositoryImpl) {
            indentingPrintWriter.println("Cellular");
        }
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("Provider: " + this.activeRepo.getValue());
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.decreaseIndent();
    }

    public final StateFlow getActiveRepo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.activeRepo;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierName() {
        return this.carrierName;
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
    public StateFlow getCdmaRoaming() {
        return this.cdmaRoaming;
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
    public StateFlow getDataEnabled() {
        return this.dataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDisplayInfoNetworkType() {
        return this.displayInfoNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    public final boolean getIsCarrierMerged() {
        return ((Boolean) this._isCarrierMerged.getValue()).booleanValue();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getNetworkName() {
        return this.networkName;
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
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
        return ((MobileConnectionRepository) this.activeRepo.getValue()).isInEcmMode(continuation);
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public void setDataEnabled(boolean z) {
        ((MobileConnectionRepository) this.activeRepo.getValue()).setDataEnabled(z);
    }

    public final void setIsCarrierMerged(boolean z) {
        this._isCarrierMerged.setValue(Boolean.valueOf(z));
    }
}
