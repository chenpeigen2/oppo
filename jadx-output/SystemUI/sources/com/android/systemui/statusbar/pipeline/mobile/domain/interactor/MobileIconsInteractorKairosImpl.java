package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import android.os.ParcelUuid;
import com.android.systemui.KairosActivatable;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import com.android.systemui.util.CarrierConfigTracker;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsInteractorKairosImpl implements MobileIconsInteractorKairos, KairosBuilder {
    public static final Companion Companion = new Companion();
    private static final String LOGGING_PREFIX = "Intr";
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activeDataConnectionHasDataEnabled;
    private final State activeDataIconInteractor;
    private final State alwaysShowDataRatIcon;
    private final State alwaysUseCdmaLevel;
    private final CarrierConfigTracker carrierConfigTracker;
    private final Context context;
    private final State defaultDataIconInteractor;
    private final FeatureFlagsClassic featureFlagsClassic;
    private final State filteredSubscriptions;
    private final State forcingCellularValidation;
    private final Incremental icons;
    private final State isDefaultConnectionFailed;
    private final State isForceHidden;
    private final State isSingleCarrier;
    private final State isStackable;
    private final State isUserSetUp;
    private final MobileConnectionsRepositoryKairos mobileConnectionsRepo;
    private final State mobileIsDefault;
    private final State subscriptionsBasedFilteredSubs;
    private final TableLogBuffer tableLogger;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface Module {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            public static final /* synthetic */ Companion $$INSTANCE = new Companion();

            public final Set<KairosActivatable> kairosActivatable(Provider provider) {
                return SetsKt__SetsKt.emptySet();
            }
        }
    }

    /* renamed from: $r8$lambda$0Z3UZc9wpK_1Z2L5aVFh-lFNEDU, reason: not valid java name */
    public static Unit m6815$r8$lambda$0Z3UZc9wpK_1Z2L5aVFhlFNEDU(State state, MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, BuildScope buildScope) {
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.isDefaultConnectionFailed"), state, mobileIconsInteractorKairosImpl.tableLogger, LOGGING_PREFIX, "isDefaultConnectionFailed");
        return Unit.INSTANCE;
    }

    public static List $r8$lambda$1gU2dZG2likHjVNCyjxXhsMXRMo(MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, Collection collection) {
        Sequence sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(collection);
        if (mobileIconsInteractorKairosImpl.featureFlagsClassic.isEnabled(Flags.INSTANCE.getFILTER_PROVISIONING_NETWORK_SUBSCRIPTIONS())) {
            sequenceAsSequence = SequencesKt___SequencesKt.filter(sequenceAsSequence, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18(0));
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(sequenceAsSequence, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda18(1)));
    }

    public static State $r8$lambda$7Fil_uNKjiz5mIrpL1DTxvZCdvo(MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, ConnectivityRepository connectivityRepository, BuildScope buildScope) {
        State state = mobileIconsInteractorKairosImpl.subscriptionsBasedFilteredSubs;
        State activeMobileDataSubscriptionId = mobileIconsInteractorKairosImpl.mobileConnectionsRepo.getActiveMobileDataSubscriptionId();
        State state2 = buildScope.toState(connectivityRepository.getVcnSubId(), TaggingKt.nameTag("MobileIconsInteractorKairosImpl.vcnSubId"));
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda25 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda25 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda25();
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda25.f$0 = mobileIconsInteractorKairosImpl;
        VarHandle.storeStoreFence();
        State stateCombine = CombineKt.combine(state, activeMobileDataSubscriptionId, state2, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda25);
        DiffableExtensionsKairosKt.logListDiffsForTable(buildScope, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.filteredSubscriptions"), stateCombine, mobileIconsInteractorKairosImpl.tableLogger, LOGGING_PREFIX, "filteredSubscriptions");
        return stateCombine;
    }

    /* renamed from: $r8$lambda$9trRB6bMS6AK-XkuTDo9L8vo_C8, reason: not valid java name */
    public static State m6816$r8$lambda$9trRB6bMS6AKXkuTDo9L8vo_C8(MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, BuildScope buildScope) {
        State stateFlatten = StateKt.flatten(buildScope.holdState(buildScope.mapLatestBuild(FilterKt.filter(mobileIconsInteractorKairosImpl.mobileConnectionsRepo.getActiveSubChangedInGroupEvent(), mobileIconsInteractorKairosImpl.mobileConnectionsRepo.getDefaultConnectionIsValidated()), TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidationNewInnerState"), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(1)), StateKt.stateOf(Boolean.FALSE), TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidation")));
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileIconsInteractorKairos.forcingCellularValidation::logDiffs"), stateFlatten, mobileIconsInteractorKairosImpl.tableLogger, LOGGING_PREFIX, "forcingValidation");
        return stateFlatten;
    }

    /* renamed from: $r8$lambda$EV_oIMW94iCcuidq-UbWLUFmTSk, reason: not valid java name */
    public static Incremental m6817$r8$lambda$EV_oIMW94iCcuidqUbWLUFmTSk(MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, BuildScope buildScope) {
        State map = StateKt.map(mobileIconsInteractorKairosImpl.getFilteredSubscriptions(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(6));
        Incremental mobileConnectionsBySubId = mobileIconsInteractorKairosImpl.mobileConnectionsRepo.getMobileConnectionsBySubId();
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11(2);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11.f$0 = map;
        VarHandle.storeStoreFence();
        Incremental incrementalFilterIncrementally = buildScope.filterIncrementally(mobileConnectionsBySubId, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11);
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda112 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11(1);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda112.f$0 = mobileIconsInteractorKairosImpl;
        VarHandle.storeStoreFence();
        return buildScope.applyLatestSpecForKey(IncrementalKt.mapValues(incrementalFilterIncrementally, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda112), (Integer) null, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.icons"));
    }

    /* renamed from: $r8$lambda$H_i2UTPjx0lVFI2bVyVD-ROAGfA, reason: not valid java name */
    public static Unit m6818$r8$lambda$H_i2UTPjx0lVFI2bVyVDROAGfA(State state, MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, BuildScope buildScope) {
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.mobileIsDefault"), state, mobileIconsInteractorKairosImpl.tableLogger, LOGGING_PREFIX, "mobileIsDefault");
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$JSfk6RvNMdpU0rkSw-raHSrEZiA, reason: not valid java name */
    public static List m6819$r8$lambda$JSfk6RvNMdpU0rkSwraHSrEZiA(MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, List list, Integer num, Integer num2) {
        if (list.size() == 2) {
            SubscriptionModel subscriptionModel = (SubscriptionModel) list.get(0);
            SubscriptionModel subscriptionModel2 = (SubscriptionModel) list.get(1);
            ParcelUuid groupUuid = subscriptionModel.getGroupUuid();
            boolean z = subscriptionModel.isOpportunistic;
            if (groupUuid != null && Intrinsics.areEqual(subscriptionModel.getGroupUuid(), subscriptionModel2.getGroupUuid()) && (z || subscriptionModel2.isOpportunistic)) {
                if (mobileIconsInteractorKairosImpl.carrierConfigTracker.getAlwaysShowPrimarySignalBarInOpportunisticNetworkDefault()) {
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

    /* renamed from: $r8$lambda$rpSoedOF-UQ9QbMBK0Igb8Hpg4o, reason: not valid java name */
    public static Unit m6820$r8$lambda$rpSoedOFUQ9QbMBK0Igb8Hpg4o(State state, MobileIconsInteractorKairosImpl mobileIconsInteractorKairosImpl, BuildScope buildScope) {
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.isSingleCarrier"), state, mobileIconsInteractorKairosImpl.tableLogger, LOGGING_PREFIX, "isSingleCarrier");
        return Unit.INSTANCE;
    }

    public MobileIconsInteractorKairosImpl(MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos, CarrierConfigTracker carrierConfigTracker, TableLogBuffer tableLogBuffer, ConnectivityRepository connectivityRepository, UserSetupRepository userSetupRepository, Context context, FeatureFlagsClassic featureFlagsClassic) {
        this.mobileConnectionsRepo = mobileConnectionsRepositoryKairos;
        this.carrierConfigTracker = carrierConfigTracker;
        this.tableLogger = tableLogBuffer;
        this.context = context;
        this.featureFlagsClassic = featureFlagsClassic;
        final int i = 0;
        State stateCombine = CombineKt.combine(mobileConnectionsRepositoryKairos.getMobileIsDefault(), mobileConnectionsRepositoryKairos.getHasCarrierMergedConnection(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i) {
                    case 0:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() || ((Boolean) obj3).booleanValue());
                    case 1:
                        Integer num = (Integer) obj2;
                        Map map = (Map) obj3;
                        if (num != null) {
                            return (MobileIconInteractorKairos) map.get(num);
                        }
                        return null;
                    default:
                        Integer num2 = (Integer) obj2;
                        Map map2 = (Map) obj3;
                        if (num2 == null || num2.intValue() == -1) {
                            return null;
                        }
                        return (MobileIconInteractorKairos) map2.get(num2);
                }
            }
        });
        final int i2 = 2;
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4(i2);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4.f$0 = stateCombine;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4);
        this.mobileIsDefault = stateCombine;
        this.activeDataConnectionHasDataEnabled = StateKt.flatMap(mobileConnectionsRepositoryKairos.getActiveMobileDataRepository(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(i2));
        State unfilteredSubscriptions = getUnfilteredSubscriptions();
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11.f$0 = this;
        VarHandle.storeStoreFence();
        this.subscriptionsBasedFilteredSubs = StateKt.map(unfilteredSubscriptions, mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda11);
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12.f$0 = this;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12.f$1 = connectivityRepository;
        VarHandle.storeStoreFence();
        this.filteredSubscriptions = buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda12);
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        this.icons = buildIncremental(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13);
        this.isStackable = StateKt.flatMap(getIcons(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(3));
        final int i3 = 1;
        this.activeDataIconInteractor = CombineKt.combine(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), getIcons(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i3) {
                    case 0:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() || ((Boolean) obj3).booleanValue());
                    case 1:
                        Integer num = (Integer) obj2;
                        Map map = (Map) obj3;
                        if (num != null) {
                            return (MobileIconInteractorKairos) map.get(num);
                        }
                        return null;
                    default:
                        Integer num2 = (Integer) obj2;
                        Map map2 = (Map) obj3;
                        if (num2 == null || num2.intValue() == -1) {
                            return null;
                        }
                        return (MobileIconInteractorKairos) map2.get(num2);
                }
            }
        });
        this.defaultDataIconInteractor = CombineKt.combine(mobileConnectionsRepositoryKairos.getDefaultDataSubId(), getIcons(), new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                switch (i2) {
                    case 0:
                        return Boolean.valueOf(((Boolean) obj2).booleanValue() || ((Boolean) obj3).booleanValue());
                    case 1:
                        Integer num = (Integer) obj2;
                        Map map = (Map) obj3;
                        if (num != null) {
                            return (MobileIconInteractorKairos) map.get(num);
                        }
                        return null;
                    default:
                        Integer num2 = (Integer) obj2;
                        Map map2 = (Map) obj3;
                        if (num2 == null || num2.intValue() == -1) {
                            return null;
                        }
                        return (MobileIconInteractorKairos) map2.get(num2);
                }
            }
        });
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda132 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda13(i3);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda132.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda132);
        this.forcingCellularValidation = stateBuildState;
        this.alwaysShowDataRatIcon = StateKt.map(mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(i));
        this.alwaysUseCdmaLevel = StateKt.map(mobileConnectionsRepositoryKairos.getDefaultDataSubRatConfig(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(7));
        State map = StateKt.map(getFilteredSubscriptions(), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(8));
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda42 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda42.f$0 = map;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda42.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda42);
        this.isSingleCarrier = map;
        State stateCombine2 = CombineKt.combine(getMobileIsDefault(), mobileConnectionsRepositoryKairos.getDefaultConnectionIsValidated(), stateBuildState, new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda5());
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda43 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda4(i3);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda43.f$0 = stateCombine2;
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda43.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda43);
        this.isDefaultConnectionFailed = stateCombine2;
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda7 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda7 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda7(i);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda7.f$0 = userSetupRepository;
        VarHandle.storeStoreFence();
        this.isUserSetUp = buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda7);
        MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda7 mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda72 = new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda7(i3);
        mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda72.f$0 = connectivityRepository;
        VarHandle.storeStoreFence();
        this.isForceHidden = buildState(mobileIconsInteractorKairosImpl$$ExternalSyntheticLambda72);
    }

    private final State getUnfilteredSubscriptions() {
        return this.mobileConnectionsRepo.getSubscriptions();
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getActiveDataConnectionHasDataEnabled() {
        return this.activeDataConnectionHasDataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getActiveDataIconInteractor() {
        return this.activeDataIconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getAlwaysShowDataRatIcon() {
        return this.alwaysShowDataRatIcon;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getAlwaysUseCdmaLevel() {
        return this.alwaysUseCdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getDefaultDataIconInteractor() {
        return this.defaultDataIconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getDefaultMobileIconGroup() {
        return this.mobileConnectionsRepo.getDefaultMobileIconGroup();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getDefaultMobileIconMapping() {
        return this.mobileConnectionsRepo.getDefaultMobileIconMapping();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getFilteredSubscriptions() {
        return this.filteredSubscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public Incremental getIcons() {
        return this.icons;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State isDefaultConnectionFailed() {
        return this.isDefaultConnectionFailed;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State isDeviceInEmergencyCallsOnlyMode() {
        return this.mobileConnectionsRepo.isDeviceEmergencyCallCapable();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State isForceHidden() {
        return this.isForceHidden;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State isSingleCarrier() {
        return this.isSingleCarrier;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State isStackable() {
        return this.isStackable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairos
    public State isUserSetUp() {
        return this.isUserSetUp;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
