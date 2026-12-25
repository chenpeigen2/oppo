package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import android.os.ParcelUuid;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import com.android.systemui.util.CarrierConfigTracker;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MobileIconsInteractorImpl implements MobileIconsInteractor {
    public static final Companion Companion = new Companion();
    private static final String LOGGING_PREFIX = "Intr";
    private final StateFlow activeDataConnectionHasDataEnabled;
    private final StateFlow activeDataIconInteractor;
    private final StateFlow activeMobileDataSubscriptionId;
    private final StateFlow alwaysShowDataRatIcon;
    private final StateFlow alwaysUseCdmaLevel;
    private final CarrierConfigTracker carrierConfigTracker;
    private final Context context;
    private final StateFlow defaultDataIconInteractor;
    private final StateFlow defaultDataSubId;
    private final StateFlow defaultMobileIconGroup;
    private final StateFlow defaultMobileIconMapping;
    private final FeatureFlagsClassic featureFlagsClassic;
    private final Flow filteredSubscriptions;
    private final StateFlow forcingCellularValidation;
    private final StateFlow icons;
    private final StateFlow isDefaultConnectionFailed;
    private final Flow isDeviceInEmergencyCallsOnlyMode;
    private final Flow isForceHidden;
    private final StateFlow isSingleCarrier;
    private final Flow isStackable;
    private final StateFlow isUserSetUp;
    private final StateFlow mobileCellularSubId;
    private final MobileConnectionsRepository mobileConnectionsRepo;
    private final StateFlow mobileIsDefault;
    private final Map<Integer, WeakReference<MobileIconInteractor>> reuseCache = new LinkedHashMap();
    private final CoroutineScope scope;
    private final Flow subscriptionsBasedFilteredSubs;
    private final TableLogBuffer tableLogger;
    private final Flow unfilteredSubscriptions;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorImpl$isDefaultConnectionFailed$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function4 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        /* synthetic */ boolean Z$2;
        int label;

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(4, (Continuation) obj4);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            anonymousClass1.Z$2 = zBooleanValue3;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            boolean z3 = this.Z$2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z4 = false;
            if (z && !z3 && !z2) {
                z4 = true;
            }
            return Boxing.boxBoolean(z4);
        }
    }

    public MobileIconsInteractorImpl(MobileConnectionsRepository mobileConnectionsRepository, CarrierConfigTracker carrierConfigTracker, TableLogBuffer tableLogBuffer, ConnectivityRepository connectivityRepository, UserSetupRepository userSetupRepository, CoroutineScope coroutineScope, Context context, FeatureFlagsClassic featureFlagsClassic) {
        this.mobileConnectionsRepo = mobileConnectionsRepository;
        this.carrierConfigTracker = carrierConfigTracker;
        this.tableLogger = tableLogBuffer;
        this.scope = coroutineScope;
        this.context = context;
        this.featureFlagsClassic = featureFlagsClassic;
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.combine(mobileConnectionsRepository.getMobileIsDefault(), mobileConnectionsRepository.getHasCarrierMergedConnection(), new MobileIconsInteractorImpl$mobileIsDefault$1(3, null)), tableLogBuffer, LOGGING_PREFIX, "mobileIsDefault", false);
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.mobileIsDefault = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.activeMobileDataSubscriptionId = mobileConnectionsRepository.getActiveMobileDataSubscriptionId();
        this.mobileCellularSubId = mobileConnectionsRepository.getMobileCellularSubId();
        this.activeDataConnectionHasDataEnabled = FlowKt.stateIn(FlowKt.transformLatest(mobileConnectionsRepository.getActiveMobileDataRepository(), new MobileIconsInteractorImpl$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        StateFlow activeMobileDataSubscriptionId = mobileConnectionsRepository.getActiveMobileDataSubscriptionId();
        MobileIconsInteractorImpl$$ExternalSyntheticLambda0 mobileIconsInteractorImpl$$ExternalSyntheticLambda0 = new MobileIconsInteractorImpl$$ExternalSyntheticLambda0(0);
        mobileIconsInteractorImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(activeMobileDataSubscriptionId);
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$1 = new MobileIconsInteractorImpl$special$$inlined$map$1(2);
        mobileIconsInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowConflate;
        mobileIconsInteractorImpl$special$$inlined$map$1.this$0 = mobileIconsInteractorImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.activeDataIconInteractor = FlowKt.stateIn(mobileIconsInteractorImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        StateFlow defaultDataSubId = mobileConnectionsRepository.getDefaultDataSubId();
        MobileIconsInteractorImpl$$ExternalSyntheticLambda0 mobileIconsInteractorImpl$$ExternalSyntheticLambda02 = new MobileIconsInteractorImpl$$ExternalSyntheticLambda0(1);
        mobileIconsInteractorImpl$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate2 = FlowKt.conflate(defaultDataSubId);
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$12 = new MobileIconsInteractorImpl$special$$inlined$map$1(3);
        mobileIconsInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = flowConflate2;
        mobileIconsInteractorImpl$special$$inlined$map$12.this$0 = mobileIconsInteractorImpl$$ExternalSyntheticLambda02;
        VarHandle.storeStoreFence();
        this.defaultDataIconInteractor = FlowKt.stateIn(mobileIconsInteractorImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        StateFlow subscriptions = mobileConnectionsRepository.getSubscriptions();
        this.unfilteredSubscriptions = subscriptions;
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$13 = new MobileIconsInteractorImpl$special$$inlined$map$1(0);
        mobileIconsInteractorImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = subscriptions;
        mobileIconsInteractorImpl$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(mobileIconsInteractorImpl$special$$inlined$map$13);
        this.subscriptionsBasedFilteredSubs = flowDistinctUntilChanged;
        this.filteredSubscriptions = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged, mobileConnectionsRepository.getActiveMobileDataSubscriptionId(), connectivityRepository.getVcnSubId(), new MobileIconsInteractorImpl$filteredSubscriptions$1(this, null))), tableLogBuffer, LOGGING_PREFIX, "filteredSubscriptions", CollectionsKt__CollectionsKt.emptyList()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this.defaultDataSubId = mobileConnectionsRepository.getDefaultDataSubId();
        Flow filteredSubscriptions = getFilteredSubscriptions();
        MobileIconsInteractorImpl$$ExternalSyntheticLambda0 mobileIconsInteractorImpl$$ExternalSyntheticLambda03 = new MobileIconsInteractorImpl$$ExternalSyntheticLambda0(2);
        mobileIconsInteractorImpl$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate3 = FlowKt.conflate(filteredSubscriptions);
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$14 = new MobileIconsInteractorImpl$special$$inlined$map$1(4);
        mobileIconsInteractorImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = flowConflate3;
        mobileIconsInteractorImpl$special$$inlined$map$14.this$0 = mobileIconsInteractorImpl$$ExternalSyntheticLambda03;
        VarHandle.storeStoreFence();
        this.icons = FlowKt.stateIn(mobileIconsInteractorImpl$special$$inlined$map$14, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this.isStackable = FlowKt.transformLatest(getIcons(), new MobileIconsInteractorImpl$special$$inlined$flatMapLatest$2(3, null));
        Flow activeSubChangedInGroupEvent = mobileConnectionsRepository.getActiveSubChangedInGroupEvent();
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$15 = new MobileIconsInteractorImpl$special$$inlined$map$1(1);
        mobileIconsInteractorImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = activeSubChangedInGroupEvent;
        mobileIconsInteractorImpl$special$$inlined$map$15.this$0 = this;
        VarHandle.storeStoreFence();
        StateFlow stateFlowStateIn = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(mobileIconsInteractorImpl$special$$inlined$map$15, new MobileIconsInteractorImpl$forcingCellularValidation$2(3, null)), tableLogBuffer, LOGGING_PREFIX, "forcingValidation", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.forcingCellularValidation = stateFlowStateIn;
        this.defaultMobileIconMapping = FlowKt.stateIn(mobileConnectionsRepository.getDefaultMobileIconMapping(), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MapsKt__MapsKt.emptyMap());
        StateFlow defaultDataSubRatConfig = mobileConnectionsRepository.getDefaultDataSubRatConfig();
        MobileIconsInteractorImpl$$ExternalSyntheticLambda3 mobileIconsInteractorImpl$$ExternalSyntheticLambda3 = new MobileIconsInteractorImpl$$ExternalSyntheticLambda3(0);
        Flow flowConflate4 = FlowKt.conflate(defaultDataSubRatConfig);
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$16 = new MobileIconsInteractorImpl$special$$inlined$map$1(5);
        mobileIconsInteractorImpl$special$$inlined$map$16.$this_unsafeTransform$inlined = flowConflate4;
        mobileIconsInteractorImpl$special$$inlined$map$16.this$0 = mobileIconsInteractorImpl$$ExternalSyntheticLambda3;
        VarHandle.storeStoreFence();
        this.alwaysShowDataRatIcon = FlowKt.stateIn(mobileIconsInteractorImpl$special$$inlined$map$16, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        StateFlow defaultDataSubRatConfig2 = mobileConnectionsRepository.getDefaultDataSubRatConfig();
        MobileIconsInteractorImpl$$ExternalSyntheticLambda3 mobileIconsInteractorImpl$$ExternalSyntheticLambda32 = new MobileIconsInteractorImpl$$ExternalSyntheticLambda3(1);
        Flow flowConflate5 = FlowKt.conflate(defaultDataSubRatConfig2);
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$17 = new MobileIconsInteractorImpl$special$$inlined$map$1(6);
        mobileIconsInteractorImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = flowConflate5;
        mobileIconsInteractorImpl$special$$inlined$map$17.this$0 = mobileIconsInteractorImpl$$ExternalSyntheticLambda32;
        VarHandle.storeStoreFence();
        this.alwaysUseCdmaLevel = FlowKt.stateIn(mobileIconsInteractorImpl$special$$inlined$map$17, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        Flow filteredSubscriptions2 = getFilteredSubscriptions();
        MobileIconsInteractorImpl$special$$inlined$map$2 mobileIconsInteractorImpl$special$$inlined$map$2 = new MobileIconsInteractorImpl$special$$inlined$map$2(0);
        mobileIconsInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = filteredSubscriptions2;
        VarHandle.storeStoreFence();
        this.isSingleCarrier = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) mobileIconsInteractorImpl$special$$inlined$map$2, tableLogBuffer, LOGGING_PREFIX, "isSingleCarrier", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.defaultMobileIconGroup = FlowKt.stateIn(mobileConnectionsRepository.getDefaultMobileIconGroup(), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), TelephonyIcons.G);
        this.isDefaultConnectionFailed = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.combine(getMobileIsDefault(), mobileConnectionsRepository.getDefaultConnectionIsValidated(), stateFlowStateIn, new AnonymousClass1(4, null)), tableLogBuffer, LOGGING_PREFIX, "isDefaultConnectionFailed", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isUserSetUp = userSetupRepository.isUserSetUp();
        StateFlow forceHiddenSlots = connectivityRepository.getForceHiddenSlots();
        MobileIconsInteractorImpl$special$$inlined$map$2 mobileIconsInteractorImpl$special$$inlined$map$22 = new MobileIconsInteractorImpl$special$$inlined$map$2(2);
        mobileIconsInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = forceHiddenSlots;
        VarHandle.storeStoreFence();
        this.isForceHidden = FlowKt.stateIn(mobileIconsInteractorImpl$special$$inlined$map$22, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isDeviceInEmergencyCallsOnlyMode = mobileConnectionsRepository.isDeviceEmergencyCallCapable();
    }

    public static final List access$filterBasedOnProvisioning(MobileIconsInteractorImpl mobileIconsInteractorImpl, List list) {
        if (!mobileIconsInteractorImpl.featureFlagsClassic.isEnabled(Flags.INSTANCE.getFILTER_PROVISIONING_NETWORK_SUBSCRIPTIONS())) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SubscriptionModel) obj).getProfileClass() != 1) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final List access$filterSubsBasedOnOpportunistic(MobileIconsInteractorImpl mobileIconsInteractorImpl, List list, Integer num, Integer num2) {
        mobileIconsInteractorImpl.getClass();
        if (list.size() == 2) {
            SubscriptionModel subscriptionModel = (SubscriptionModel) list.get(0);
            SubscriptionModel subscriptionModel2 = (SubscriptionModel) list.get(1);
            ParcelUuid groupUuid = subscriptionModel.getGroupUuid();
            boolean z = subscriptionModel.isOpportunistic;
            if (groupUuid != null && Intrinsics.areEqual(subscriptionModel.getGroupUuid(), subscriptionModel2.getGroupUuid()) && (z || subscriptionModel2.isOpportunistic)) {
                if (mobileIconsInteractorImpl.carrierConfigTracker.getAlwaysShowPrimarySignalBarInOpportunisticNetworkDefault()) {
                    return z ? CollectionsKt__CollectionsJVMKt.listOf(subscriptionModel2) : CollectionsKt__CollectionsJVMKt.listOf(subscriptionModel);
                }
                if (num2 != null) {
                    num = num2;
                }
                return (num != null && subscriptionModel.getSubscriptionId() == num.intValue()) ? CollectionsKt__CollectionsJVMKt.listOf(subscriptionModel) : CollectionsKt__CollectionsJVMKt.listOf(subscriptionModel2);
            }
        }
        return list;
    }

    public final MobileIconInteractor createMobileConnectionInteractorForSubId(int i) {
        StateFlow subscriptions = this.mobileConnectionsRepo.getSubscriptions();
        MobileIconsInteractorImpl$createMobileConnectionInteractorForSubId$lambda$22$$inlined$map$1 mobileIconsInteractorImpl$createMobileConnectionInteractorForSubId$lambda$22$$inlined$map$1 = new MobileIconsInteractorImpl$createMobileConnectionInteractorForSubId$lambda$22$$inlined$map$1();
        mobileIconsInteractorImpl$createMobileConnectionInteractorForSubId$lambda$22$$inlined$map$1.$this_unsafeTransform$inlined = subscriptions;
        mobileIconsInteractorImpl$createMobileConnectionInteractorForSubId$lambda$22$$inlined$map$1.$subId$inlined = i;
        VarHandle.storeStoreFence();
        MobileIconInteractor mobileIconInteractorCreateOplusMobileIconInteractor = OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().createOplusMobileIconInteractor(i, this.scope, new MobileIconInteractorImpl(this.scope, getActiveDataConnectionHasDataEnabled(), getAlwaysShowDataRatIcon(), getAlwaysUseCdmaLevel(), isSingleCarrier(), getMobileIsDefault(), getMobileCellularSubId(), getDefaultMobileIconMapping(), getDefaultMobileIconGroup(), isDefaultConnectionFailed(), isForceHidden(), this.mobileConnectionsRepo.getRepoForSubId(i), this.context, mobileIconsInteractorImpl$createMobileConnectionInteractorForSubId$lambda$22$$inlined$map$1, new MobileIconCarrierIdOverridesImpl()), mobileIconsInteractorImpl$createMobileConnectionInteractorForSubId$lambda$22$$inlined$map$1);
        this.reuseCache.put(Integer.valueOf(i), new WeakReference<>(mobileIconInteractorCreateOplusMobileIconInteractor));
        return mobileIconInteractorCreateOplusMobileIconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getActiveDataConnectionHasDataEnabled() {
        return this.activeDataConnectionHasDataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getActiveDataIconInteractor() {
        return this.activeDataIconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getAlwaysShowDataRatIcon() {
        return this.alwaysShowDataRatIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getAlwaysUseCdmaLevel() {
        return this.alwaysUseCdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getDefaultDataIconInteractor() {
        return this.defaultDataIconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public Flow getFilteredSubscriptions() {
        return this.filteredSubscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getIcons() {
        return this.icons;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public MobileIconInteractor getMobileConnectionInteractorForSubId(int i) {
        MobileIconInteractor mobileIconInteractorCreateMobileConnectionInteractorForSubId;
        MobileIconInteractor mobileIconInteractor;
        WeakReference<MobileIconInteractor> weakReference = this.reuseCache.get(Integer.valueOf(i));
        if (weakReference != null && (mobileIconInteractor = weakReference.get()) != null) {
            return mobileIconInteractor;
        }
        synchronized (this.reuseCache) {
            try {
                WeakReference<MobileIconInteractor> weakReference2 = this.reuseCache.get(Integer.valueOf(i));
                if (weakReference2 == null || (mobileIconInteractorCreateMobileConnectionInteractorForSubId = weakReference2.get()) == null) {
                    mobileIconInteractorCreateMobileConnectionInteractorForSubId = createMobileConnectionInteractorForSubId(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mobileIconInteractorCreateMobileConnectionInteractorForSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow isDefaultConnectionFailed() {
        return this.isDefaultConnectionFailed;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public Flow isDeviceInEmergencyCallsOnlyMode() {
        return this.isDeviceInEmergencyCallsOnlyMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public Flow isForceHidden() {
        return this.isForceHidden;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow isSingleCarrier() {
        return this.isSingleCarrier;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public Flow isStackable() {
        return this.isStackable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow isUserSetUp() {
        return this.isUserSetUp;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow getDefaultDataSubId() {
        return this.defaultDataSubId;
    }
}
