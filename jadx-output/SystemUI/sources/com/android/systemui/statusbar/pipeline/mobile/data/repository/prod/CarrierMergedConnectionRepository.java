package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyManager;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CarrierMergedConnectionRepository implements MobileConnectionRepository {
    public static final Companion Companion = new Companion();
    private final StateFlow allowNetworkSliceIndicator;
    private final CoroutineContext bgContext;
    private final StateFlow carrierId;
    private final StateFlow carrierName;
    private final StateFlow carrierNetworkChangeActive;
    private final StateFlow cdmaLevel;
    private final StateFlow cdmaRoaming;
    private final StateFlow dataActivityDirection;
    private final StateFlow dataConnectionState;
    private final StateFlow dataEnabled;
    private final StateFlow defaultNumberOfLevels;
    private final StateFlow hasPrioritizedNetworkCapabilities;
    private final StateFlow inflateSignalStrength;
    private final StateFlow isAllowedDuringAirplaneMode;
    private final StateFlow isEmergencyOnly;
    private final StateFlow isGsm;
    private final StateFlow isInService;
    private final StateFlow isNonTerrestrial;
    private final StateFlow isRoaming;
    private final StateFlow isSoftSimCard;
    private final Flow network;
    private final StateFlow networkName;
    private final StateFlow numberOfLevels;
    private final StateFlow operatorAlphaShort;
    private final StateFlow primaryLevel;
    private final StateFlow resolvedNetworkType;
    private final MutableStateFlow satelliteLevel;
    private final CoroutineScope scope;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;
    private final TelephonyManager telephonyManager;
    private final WifiRepository wifiRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        private final CoroutineContext bgContext;
        private final CarrierConfigRepository carrierConfigRepository;
        private final CoroutineScope scope;
        private final TelephonyManager telephonyManager;
        private final WifiRepository wifiRepository;

        public Factory(TelephonyManager telephonyManager, CarrierConfigRepository carrierConfigRepository, CoroutineContext coroutineContext, CoroutineScope coroutineScope, WifiRepository wifiRepository) {
            this.telephonyManager = telephonyManager;
            this.carrierConfigRepository = carrierConfigRepository;
            this.bgContext = coroutineContext;
            this.scope = coroutineScope;
            this.wifiRepository = wifiRepository;
        }

        public final MobileConnectionRepository build(int i, TableLogBuffer tableLogBuffer) {
            return new CarrierMergedConnectionRepository(i, tableLogBuffer, this.telephonyManager.createForSubscriptionId(i), this.carrierConfigRepository.getOrCreateConfigForSubId(Integer.valueOf(i)), this.bgContext, this.scope, this.wifiRepository);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepository$isInEcmMode$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CarrierMergedConnectionRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(CarrierMergedConnectionRepository.this.telephonyManager.getEmergencyCallbackMode());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public CarrierMergedConnectionRepository(int i, TableLogBuffer tableLogBuffer, TelephonyManager telephonyManager, SystemUiCarrierConfig systemUiCarrierConfig, CoroutineContext coroutineContext, CoroutineScope coroutineScope, WifiRepository wifiRepository) {
        int i2 = 0;
        this.subId = i;
        this.tableLogBuffer = tableLogBuffer;
        this.telephonyManager = telephonyManager;
        this.bgContext = coroutineContext;
        this.scope = coroutineScope;
        this.wifiRepository = wifiRepository;
        if (telephonyManager.getSubscriptionId() != getSubId()) {
            Path$$ExternalSyntheticBUOutline0.m$1(MutableVectorKt$$ExternalSyntheticOutline0.m("CarrierMergedRepo: TelephonyManager should be created with subId(", getSubId(), telephonyManager.getSubscriptionId(), "). Found ", " instead."));
            throw null;
        }
        Flow flowCombine = FlowKt.combine(wifiRepository.isWifiEnabled(), wifiRepository.isWifiDefault(), wifiRepository.getWifiNetwork(), new CarrierMergedConnectionRepository$network$1(this, null));
        this.network = flowCombine;
        Boolean bool = Boolean.FALSE;
        this.cdmaRoaming = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        CarrierMergedConnectionRepository$special$$inlined$map$1 carrierMergedConnectionRepository$special$$inlined$map$1 = new CarrierMergedConnectionRepository$special$$inlined$map$1();
        carrierMergedConnectionRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowCombine;
        carrierMergedConnectionRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.networkName = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new NetworkNameModel.SimDerived(telephonyManager.getSimOperatorName()));
        this.carrierName = getNetworkName();
        StateFlow wifiNetwork = wifiRepository.getWifiNetwork();
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$3 = new CarrierMergedConnectionRepository$special$$inlined$map$3(4);
        carrierMergedConnectionRepository$special$$inlined$map$3.$this_unsafeTransform$inlined = wifiNetwork;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        MobileConnectionRepository.Companion companion2 = MobileConnectionRepository.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$3, coroutineScope, sharingStartedWhileSubscribed$default, Integer.valueOf(companion2.getDEFAULT_NUM_LEVELS()));
        this.defaultNumberOfLevels = stateFlowStateIn;
        this.inflateSignalStrength = systemUiCarrierConfig.getShouldInflateSignalStrength();
        this.numberOfLevels = companion2.createNumberOfLevelsFlow(coroutineScope, getInflateSignalStrength(), stateFlowStateIn);
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$32 = new CarrierMergedConnectionRepository$special$$inlined$map$3(i2);
        carrierMergedConnectionRepository$special$$inlined$map$32.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.primaryLevel = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$32, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$33 = new CarrierMergedConnectionRepository$special$$inlined$map$3(1);
        carrierMergedConnectionRepository$special$$inlined$map$33.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.cdmaLevel = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$33, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.dataActivityDirection = wifiRepository.getWifiActivity();
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$34 = new CarrierMergedConnectionRepository$special$$inlined$map$3(2);
        carrierMergedConnectionRepository$special$$inlined$map$34.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.resolvedNetworkType = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$34, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ResolvedNetworkType.UnknownNetworkType.INSTANCE);
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$35 = new CarrierMergedConnectionRepository$special$$inlined$map$3(3);
        carrierMergedConnectionRepository$special$$inlined$map$35.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        this.dataConnectionState = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$35, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), DataConnectionState.Disconnected);
        this.isRoaming = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.carrierId = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(-1));
        this.allowNetworkSliceIndicator = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.isEmergencyOnly = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.operatorAlphaShort = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(null));
        Boolean bool2 = Boolean.TRUE;
        this.isInService = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool2));
        this.isNonTerrestrial = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.isGsm = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.carrierNetworkChangeActive = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.satelliteLevel = StateFlowKt.MutableStateFlow(0);
        this.isAllowedDuringAirplaneMode = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool2));
        this.hasPrioritizedNetworkCapabilities = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.dataEnabled = wifiRepository.isWifiEnabled();
        this.isSoftSimCard = StateFlowKt.MutableStateFlow(bool);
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
    public /* bridge */ /* synthetic */ StateFlow getDisplayInfoNetworkType() {
        return super.getDisplayInfoNetworkType();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getInflateSignalStrength() {
        return this.inflateSignalStrength;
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
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    public final WifiRepository getWifiRepository() {
        return this.wifiRepository;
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
        return BuildersKt.withContext(this.bgContext, new AnonymousClass2(null), continuation);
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
        this.telephonyManager.setDataEnabledForReason(0, z);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public MutableStateFlow getSatelliteLevel() {
        return this.satelliteLevel;
    }
}
