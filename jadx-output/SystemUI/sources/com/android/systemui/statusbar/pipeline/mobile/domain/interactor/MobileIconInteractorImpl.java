package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileIconCarrierIdOverrides;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconInteractorImpl implements MobileIconInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MobileIconInteractor";
    private final StateFlow activity;
    private final StateFlow alwaysShowDataRatIcon;
    private final StateFlow carrierIdIconOverrideExists;
    private final MobileIconCarrierIdOverrides carrierIdOverrides;
    private final StateFlow carrierName;
    private final StateFlow carrierNetworkChangeActive;
    private final Flow cellularIcon;
    private final StateFlow cellularShownLevel;
    private final Context context;
    private final StateFlow defaultNetworkType;
    private final StateFlow displayInfoNetworkType;
    private final StateFlow isAllowedDuringAirplaneMode;
    private final StateFlow isDataConnected;
    private final StateFlow isDataEnabled;
    private final StateFlow isEmergencyOnly;
    private final Flow isForceHidden;
    private final StateFlow isInService;
    private final StateFlow isNonTerrestrial;
    private final StateFlow isRoaming;
    private final StateFlow isSingleCarrier;
    private final StateFlow isSoftSimCard;
    private final StateFlow level;
    private final StateFlow mobileCellularSubId;
    private final StateFlow mobileIconMappings;
    private final StateFlow mobileIsDefault;
    private final StateFlow networkName;
    private final StateFlow networkTypeIconGroup;
    private final StateFlow numberOfLevels;
    private final Flow satelliteIcon;
    private final Flow satelliteIconV2;
    private final StateFlow satelliteShownLevel;
    private final StateFlow satelliteShownLevelV2;
    private final StateFlow showExclamationMarkForCellular;
    private final StateFlow showExclamationMarkForSatellite;
    private final StateFlow showSliceAttribution;
    private final StateFlow signalLevelIcon;
    public final int subscriptionId;
    private final TableLogBuffer tableLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorImpl$isRoaming$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function5 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        /* synthetic */ boolean Z$3;
        int label;

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(5, (Continuation) obj5);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            anonymousClass1.Z$3 = zBooleanValue4;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            boolean z4 = this.Z$3;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z5 = false;
            if (!z && (!z2 ? z4 : z3)) {
                z5 = true;
            }
            return Boxing.boxBoolean(z5);
        }
    }

    public MobileIconInteractorImpl(CoroutineScope coroutineScope, StateFlow stateFlow, StateFlow stateFlow2, StateFlow stateFlow3, StateFlow stateFlow4, StateFlow stateFlow5, StateFlow stateFlow6, StateFlow stateFlow7, StateFlow stateFlow8, StateFlow stateFlow9, Flow flow, MobileConnectionRepository mobileConnectionRepository, Context context, Flow flow2, MobileIconCarrierIdOverrides mobileIconCarrierIdOverrides) {
        this.alwaysShowDataRatIcon = stateFlow2;
        this.isSingleCarrier = stateFlow4;
        this.mobileIsDefault = stateFlow5;
        this.mobileCellularSubId = stateFlow6;
        this.isForceHidden = flow;
        this.context = context;
        this.carrierIdOverrides = mobileIconCarrierIdOverrides;
        this.subscriptionId = mobileConnectionRepository.getSubId();
        this.tableLogBuffer = mobileConnectionRepository.getTableLogBuffer();
        this.activity = mobileConnectionRepository.getDataActivityDirection();
        this.isDataEnabled = mobileConnectionRepository.getDataEnabled();
        this.carrierNetworkChangeActive = mobileConnectionRepository.getCarrierNetworkChangeActive();
        StateFlow carrierId = mobileConnectionRepository.getCarrierId();
        MobileIconInteractorImpl$special$$inlined$map$1 mobileIconInteractorImpl$special$$inlined$map$1 = new MobileIconInteractorImpl$special$$inlined$map$1();
        mobileIconInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = carrierId;
        mobileIconInteractorImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(mobileIconInteractorImpl$special$$inlined$map$1);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.carrierIdIconOverrideExists = stateFlowStateIn;
        this.networkName = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepository.getOperatorAlphaShort(), mobileConnectionRepository.getNetworkName(), new MobileIconInteractorImpl$networkName$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionRepository.getNetworkName().getValue());
        this.carrierName = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepository.getOperatorAlphaShort(), mobileConnectionRepository.getCarrierName(), new MobileIconInteractorImpl$carrierName$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ((NetworkNameModel) mobileConnectionRepository.getCarrierName().getValue()).getName());
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(FlowKt.combine(stateFlow7, stateFlow8, mobileConnectionRepository.isRoaming(), flow2, OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().isOplusFeatureChanged(mobileConnectionRepository.getSubId(), flow2), new MobileIconInteractorImpl$mobileIconMappings$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), stateFlow7.getValue());
        this.mobileIconMappings = stateFlowStateIn2;
        StateFlow stateFlowStateIn3 = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepository.getResolvedNetworkType(), stateFlowStateIn2, stateFlow8, new MobileIconInteractorImpl$defaultNetworkType$1(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), stateFlow8.getValue());
        this.defaultNetworkType = stateFlowStateIn3;
        this.networkTypeIconGroup = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(stateFlowStateIn3, stateFlowStateIn, new MobileIconInteractorImpl$networkTypeIconGroup$1(this, mobileConnectionRepository, null))), getTableLogBuffer(), "", new NetworkTypeIconModel.DefaultIcon((SignalIcon$MobileIconGroup) stateFlow8.getValue())), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new NetworkTypeIconModel.DefaultIcon((SignalIcon$MobileIconGroup) stateFlow8.getValue()));
        this.showSliceAttribution = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepository.getAllowNetworkSliceIndicator(), mobileConnectionRepository.getHasPrioritizedNetworkCapabilities(), new MobileIconInteractorImpl$showSliceAttribution$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isNonTerrestrial = mobileConnectionRepository.isNonTerrestrial();
        this.isRoaming = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepository.getCarrierNetworkChangeActive(), mobileConnectionRepository.isGsm(), mobileConnectionRepository.isRoaming(), mobileConnectionRepository.getCdmaRoaming(), new AnonymousClass1(5, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        StateFlow stateFlowStateIn4 = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepository.isGsm(), mobileConnectionRepository.getPrimaryLevel(), mobileConnectionRepository.getCdmaLevel(), stateFlow3, new MobileIconInteractorImpl$level$1(mobileConnectionRepository, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.level = stateFlowStateIn4;
        StateFlow numberOfLevels = mobileConnectionRepository.getNumberOfLevels();
        this.numberOfLevels = numberOfLevels;
        StateFlow dataConnectionState = mobileConnectionRepository.getDataConnectionState();
        MobileIconInteractorImpl$special$$inlined$map$2 mobileIconInteractorImpl$special$$inlined$map$2 = new MobileIconInteractorImpl$special$$inlined$map$2(0);
        mobileIconInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = dataConnectionState;
        VarHandle.storeStoreFence();
        this.isDataConnected = FlowKt.stateIn(mobileIconInteractorImpl$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isInService = mobileConnectionRepository.isInService();
        this.isSoftSimCard = mobileConnectionRepository.isSoftSimCard();
        this.displayInfoNetworkType = mobileConnectionRepository.getDisplayInfoNetworkType();
        this.isEmergencyOnly = mobileConnectionRepository.isEmergencyOnly();
        this.isAllowedDuringAirplaneMode = mobileConnectionRepository.isAllowedDuringAirplaneMode();
        Flow flowCombine = FlowKt.combine(stateFlow, stateFlow9, isInService(), new MobileIconInteractorImpl$showExclamationMarkForCellular$1(4, null));
        SharingStarted sharingStartedWhileSubscribed$default2 = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool2 = Boolean.TRUE;
        StateFlow stateFlowStateIn5 = FlowKt.stateIn(flowCombine, coroutineScope, sharingStartedWhileSubscribed$default2, bool2);
        this.showExclamationMarkForCellular = stateFlowStateIn5;
        StateFlow stateFlowIsInService = isInService();
        MobileIconInteractorImpl$special$$inlined$map$2 mobileIconInteractorImpl$special$$inlined$map$22 = new MobileIconInteractorImpl$special$$inlined$map$2(1);
        mobileIconInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = stateFlowIsInService;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn6 = FlowKt.stateIn(mobileIconInteractorImpl$special$$inlined$map$22, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool2);
        this.showExclamationMarkForSatellite = stateFlowStateIn6;
        StateFlow stateFlowStateIn7 = FlowKt.stateIn(FlowKt.combine(stateFlowStateIn4, isInService(), mobileConnectionRepository.getInflateSignalStrength(), new MobileIconInteractorImpl$cellularShownLevel$1(mobileConnectionRepository, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.cellularShownLevel = stateFlowStateIn7;
        StateFlow stateFlowStateIn8 = FlowKt.stateIn(mobileConnectionRepository.getSatelliteLevel(), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.satelliteShownLevel = stateFlowStateIn8;
        StateFlow stateFlowStateIn9 = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepository.getSatelliteLevel(), isInService(), mobileConnectionRepository.getInflateSignalStrength(), new MobileIconInteractorImpl$satelliteShownLevelV2$1(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.satelliteShownLevelV2 = stateFlowStateIn9;
        this.cellularIcon = FlowKt.combine(stateFlowStateIn7, numberOfLevels, stateFlowStateIn5, getCarrierNetworkChangeActive(), new MobileIconInteractorImpl$cellularIcon$1(5, null));
        MobileIconInteractorImpl$special$$inlined$map$2 mobileIconInteractorImpl$special$$inlined$map$23 = new MobileIconInteractorImpl$special$$inlined$map$2(2);
        mobileIconInteractorImpl$special$$inlined$map$23.$this_unsafeTransform$inlined = stateFlowStateIn8;
        VarHandle.storeStoreFence();
        this.satelliteIcon = mobileIconInteractorImpl$special$$inlined$map$23;
        this.satelliteIconV2 = FlowKt.combine(stateFlowStateIn9, numberOfLevels, stateFlowStateIn6, new MobileIconInteractorImpl$satelliteIconV2$1(4, null));
        SignalIconModel.CellularTypeIconModel.Cellular cellular = new SignalIconModel.CellularTypeIconModel.Cellular(((Number) stateFlowStateIn7.getValue()).intValue(), ((Number) numberOfLevels.getValue()).intValue(), ((Boolean) stateFlowStateIn5.getValue()).booleanValue(), ((Boolean) getCarrierNetworkChangeActive().getValue()).booleanValue());
        this.signalLevelIcon = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(isNonTerrestrial(), new MobileIconInteractorImpl$signalLevelIcon$lambda$5$$inlined$flatMapLatest$1(this, null))), getTableLogBuffer(), "icon", cellular), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), cellular);
    }

    public final MobileIconCarrierIdOverrides getCarrierIdOverrides() {
        return this.carrierIdOverrides;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getDisplayInfoNetworkType() {
        return this.displayInfoNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getSignalLevelIcon() {
        return this.signalLevelIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public int getSubscriptionId() {
        return this.subscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public Flow isForceHidden() {
        return this.isForceHidden;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isSoftSimCard() {
        return this.isSoftSimCard;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getActivity() {
        return this.activity;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getAlwaysShowDataRatIcon() {
        return this.alwaysShowDataRatIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getNetworkTypeIconGroup() {
        return this.networkTypeIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow getShowSliceAttribution() {
        return this.showSliceAttribution;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isDataConnected() {
        return this.isDataConnected;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isDataEnabled() {
        return this.isDataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
    public StateFlow isSingleCarrier() {
        return this.isSingleCarrier;
    }
}
