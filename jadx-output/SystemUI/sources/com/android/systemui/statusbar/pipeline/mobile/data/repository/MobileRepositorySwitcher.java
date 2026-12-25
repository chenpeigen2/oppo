package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MobileRepositorySwitcher implements MobileConnectionsRepository {
    private final StateFlow activeMobileDataRepository;
    private final StateFlow activeMobileDataSubscriptionId;
    private final StateFlow activeRepo;
    private final Flow activeSubChangedInGroupEvent;
    private final StateFlow defaultConnectionIsValidated;
    private final StateFlow defaultDataSubId;
    private final StateFlow defaultDataSubRatConfig;
    private final Flow defaultMobileIconGroup;
    private final Flow defaultMobileIconMapping;
    private final DemoMobileConnectionsRepository demoMobileConnectionsRepository;
    private final StateFlow hasCarrierMergedConnection;
    private final Flow isAnySimSecure;
    private final StateFlow isDemoMode;
    private final StateFlow isDeviceEmergencyCallCapable;
    private final StateFlow mobileCellularSubId;
    private final StateFlow mobileIsDefault;
    private final MobileConnectionsRepositoryImpl realRepository;
    private final StateFlow subscriptions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileRepositorySwitcher$isDemoMode$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DemoModeController $demoModeController;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MobileRepositorySwitcher this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DemoModeController demoModeController, MobileRepositorySwitcher mobileRepositorySwitcher, Continuation continuation) {
            super(2, continuation);
            this.$demoModeController = demoModeController;
            this.this$0 = mobileRepositorySwitcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$demoModeController, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileRepositorySwitcher mobileRepositorySwitcher = this.this$0;
                MobileRepositorySwitcher$isDemoMode$1$callback$1 mobileRepositorySwitcher$isDemoMode$1$callback$1 = new MobileRepositorySwitcher$isDemoMode$1$callback$1();
                mobileRepositorySwitcher$isDemoMode$1$callback$1.this$0 = mobileRepositorySwitcher;
                mobileRepositorySwitcher$isDemoMode$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$demoModeController.addCallback((DemoMode) mobileRepositorySwitcher$isDemoMode$1$callback$1);
                DemoModeController demoModeController = this.$demoModeController;
                MobileRepositorySwitcher$isDemoMode$1$$ExternalSyntheticLambda0 mobileRepositorySwitcher$isDemoMode$1$$ExternalSyntheticLambda0 = new MobileRepositorySwitcher$isDemoMode$1$$ExternalSyntheticLambda0();
                mobileRepositorySwitcher$isDemoMode$1$$ExternalSyntheticLambda0.f$0 = demoModeController;
                mobileRepositorySwitcher$isDemoMode$1$$ExternalSyntheticLambda0.f$1 = mobileRepositorySwitcher$isDemoMode$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mobileRepositorySwitcher$isDemoMode$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, mobileRepositorySwitcher$isDemoMode$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static MobileConnectionsRepository $r8$lambda$02YNHvozjlCp693ac9kf99vFpT8(MobileRepositorySwitcher mobileRepositorySwitcher, boolean z) {
        return z ? mobileRepositorySwitcher.demoMobileConnectionsRepository : mobileRepositorySwitcher.realRepository;
    }

    public MobileRepositorySwitcher(CoroutineScope coroutineScope, MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl, DemoMobileConnectionsRepository demoMobileConnectionsRepository, DemoModeController demoModeController) {
        this.realRepository = mobileConnectionsRepositoryImpl;
        this.demoMobileConnectionsRepository = demoMobileConnectionsRepository;
        Flow flowConflatedCallbackFlow = FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(demoModeController, this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowConflatedCallbackFlow, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(demoModeController.isInDemoMode));
        this.isDemoMode = stateFlowStateIn;
        MobileRepositorySwitcher$$ExternalSyntheticLambda0 mobileRepositorySwitcher$$ExternalSyntheticLambda0 = new MobileRepositorySwitcher$$ExternalSyntheticLambda0();
        mobileRepositorySwitcher$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(stateFlowStateIn);
        MobileRepositorySwitcher$special$$inlined$mapDirect$1 mobileRepositorySwitcher$special$$inlined$mapDirect$1 = new MobileRepositorySwitcher$special$$inlined$mapDirect$1();
        mobileRepositorySwitcher$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        mobileRepositorySwitcher$special$$inlined$mapDirect$1.$callee$inlined = mobileRepositorySwitcher$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn2 = FlowKt.stateIn(mobileRepositorySwitcher$special$$inlined$mapDirect$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl);
        this.activeRepo = stateFlowStateIn2;
        this.subscriptions = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getSubscriptions().getValue());
        this.activeMobileDataSubscriptionId = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getActiveMobileDataSubscriptionId().getValue());
        this.activeMobileDataRepository = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$3(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getActiveMobileDataRepository().getValue());
        this.activeSubChangedInGroupEvent = FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$4(3, null));
        this.defaultDataSubRatConfig = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$5(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getDefaultDataSubRatConfig().getValue());
        this.defaultMobileIconMapping = FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$6(3, null));
        this.defaultMobileIconGroup = FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$7(3, null));
        this.isDeviceEmergencyCallCapable = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$8(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.isDeviceEmergencyCallCapable().getValue());
        this.isAnySimSecure = FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$9(3, null));
        this.defaultDataSubId = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$10(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getDefaultDataSubId().getValue());
        this.mobileIsDefault = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$11(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getMobileIsDefault().getValue());
        this.mobileCellularSubId = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$12(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getMobileCellularSubId().getValue());
        this.hasCarrierMergedConnection = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$13(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getHasCarrierMergedConnection().getValue());
        this.defaultConnectionIsValidated = FlowKt.stateIn(FlowKt.transformLatest(stateFlowStateIn2, new MobileRepositorySwitcher$special$$inlined$flatMapLatest$14(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepositoryImpl.getDefaultConnectionIsValidated().getValue());
    }

    public static /* synthetic */ void getActiveRepo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    public final StateFlow getActiveRepo$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.activeRepo;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow getActiveSubChangedInGroupEvent() {
        return this.activeSubChangedInGroupEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getDefaultConnectionIsValidated() {
        return this.defaultConnectionIsValidated;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    public final DemoMobileConnectionsRepository getDemoMobileConnectionsRepository() {
        return this.demoMobileConnectionsRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public boolean getIsAnySimSecure() {
        return ((MobileConnectionsRepository) this.activeRepo.getValue()).getIsAnySimSecure();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    public final MobileConnectionsRepositoryImpl getRealRepository() {
        return this.realRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public MobileConnectionRepository getRepoForSubId(int i) {
        return ((Boolean) this.isDemoMode.getValue()).booleanValue() ? this.demoMobileConnectionsRepository.getRepoForSubId(i) : this.realRepository.getRepoForSubId(i);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow isAnySimSecure() {
        return this.isAnySimSecure;
    }

    public final StateFlow isDemoMode() {
        return this.isDemoMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Object isInEcmMode(Continuation continuation) {
        return ((Boolean) this.isDemoMode.getValue()).booleanValue() ? this.demoMobileConnectionsRepository.isInEcmMode(continuation) : this.realRepository.isInEcmMode(continuation);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }
}
