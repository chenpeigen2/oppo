package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.KairosActivatable;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.ToColdFlowKt;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepository;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileIconsInteractorKairosAdapter implements MobileIconsInteractor, KairosBuilder {
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final StateFlow activeDataConnectionHasDataEnabled;
    private final StateFlow activeDataIconInteractor;
    private final StateFlow alwaysShowDataRatIcon;
    private final StateFlow alwaysUseCdmaLevel;
    private final StateFlow defaultDataIconInteractor;
    private final StateFlow defaultMobileIconGroup;
    private final StateFlow defaultMobileIconMapping;
    private final Flow filteredSubscriptions;
    private final StateFlow icons;
    private final StateFlow interactorsBySubId;
    private final Incremental interactorsBySubIdK;
    private final StateFlow isDefaultConnectionFailed;
    private final Flow isForceHidden;
    private final StateFlow isSingleCarrier;
    private final StateFlow isStackable;
    private final MobileIconsInteractorKairos kairosInteractor;
    private final TableLogBufferFactory logFactory;
    private final StateFlow mobileCellularSubId;
    private final StateFlow mobileIsDefault;
    private final MobileConnectionsRepository repo;
    private final UserSetupRepository userSetupRepo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Module {
        public static final Module INSTANCE = new Module();

        public final Set<KairosActivatable> kairosActivatable(Provider provider) {
            return SetsKt__SetsKt.emptySet();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1, reason: invalid class name */
    public final class AnonymousClass1 implements MobileIconInteractor {
        public /* synthetic */ int $subId;
        public Flow activity;
        public Flow alwaysShowDataRatIcon;
        public Flow isDataConnected;
        public Flow isDataEnabled;
        public Flow isEmergencyOnly;
        public Flow isInService;
        public StateFlow mobileCellularSubId;
        public Flow mobileIsDefault;
        public int subscriptionId;
        public TableLogBuffer tableLogBuffer;
        public /* synthetic */ MobileIconsInteractorKairosAdapter this$0;

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getActivity() {
            return this.activity;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getAlwaysShowDataRatIcon() {
            return this.alwaysShowDataRatIcon;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getCarrierName() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getCarrierNetworkChangeActive() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public StateFlow getDisplayInfoNetworkType() {
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getMobileCellularSubId() {
            return this.mobileCellularSubId;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getMobileIsDefault() {
            return this.mobileIsDefault;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getNetworkName() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getNetworkTypeIconGroup() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public Flow getShowSliceAttribution() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public StateFlow getSignalLevelIcon() {
            return null;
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
        public final Flow isAllowedDuringAirplaneMode() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isDataConnected() {
            return this.isDataConnected;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isDataEnabled() {
            return this.isDataEnabled;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isEmergencyOnly() {
            return this.isEmergencyOnly;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isForceHidden() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isInService() {
            return this.isInService;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isNonTerrestrial() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isRoaming() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final Flow isSingleCarrier() {
            return null;
        }

        @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor
        public final StateFlow isSoftSimCard() {
            throw new NotImplementedError("An operation is not implemented: Not yet implemented");
        }

        public final Flow latest(Function1 function1) {
            return LatestConflatedKt.flatMapLatestConflated(this.this$0.interactorsBySubId, new MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$latest$1(this.$subId, null, function1));
        }
    }

    public static Incremental $r8$lambda$1IXPKbQjaOTky7MdxiYgQq7Nknc(MobileIconsInteractorKairosAdapter mobileIconsInteractorKairosAdapter, BuildScope buildScope) {
        Incremental icons = mobileIconsInteractorKairosAdapter.kairosInteractor.getIcons();
        MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda4 mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda4 = new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda4();
        mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda4.f$0 = mobileIconsInteractorKairosAdapter;
        VarHandle.storeStoreFence();
        return buildScope.applyLatestSpecForKey(IncrementalKt.mapValues(icons, mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda4), (Integer) null, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.interactorsBySubIdK"));
    }

    public MobileIconsInteractorKairosAdapter(MobileIconsInteractorKairos mobileIconsInteractorKairos, MobileConnectionsRepository mobileConnectionsRepository, MobileConnectionsRepositoryKairos mobileConnectionsRepositoryKairos, KairosNetwork kairosNetwork, CoroutineScope coroutineScope, Context context, MobileMappingsProxy mobileMappingsProxy, UserSetupRepository userSetupRepository, TableLogBufferFactory tableLogBufferFactory) {
        this.kairosInteractor = mobileIconsInteractorKairos;
        this.repo = mobileConnectionsRepository;
        this.userSetupRepo = userSetupRepository;
        this.logFactory = tableLogBufferFactory;
        this.mobileCellularSubId = mobileConnectionsRepository.getMobileCellularSubId();
        MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0 mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0 = new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0();
        mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = buildIncremental(mobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda0);
        this.interactorsBySubIdK = incrementalBuildIncremental;
        Flow coldConflatedFlow = ToColdFlowKt.toColdConflatedFlow(incrementalBuildIncremental, kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.interactorsBySubId"));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.interactorsBySubId = FlowKt.stateIn(coldConflatedFlow, coroutineScope, companion.getEagerly(), MapsKt__MapsKt.emptyMap());
        this.mobileIsDefault = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.getMobileIsDefault(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.mobileIsDefault")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileConnectionsRepository.getMobileIsDefault().getValue());
        this.filteredSubscriptions = ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.getFilteredSubscriptions(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.filteredSubscriptions"));
        this.icons = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(StateKt.map(incrementalBuildIncremental, new MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda1()), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.icons")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        Flow coldConflatedFlow2 = ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.isStackable(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isStackable"));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isStackable = FlowKt.stateIn(coldConflatedFlow2, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.activeDataConnectionHasDataEnabled = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.getActiveDataConnectionHasDataEnabled(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.activeDataConnectionHasDataEnabled")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        final int i = 0;
        this.activeDataIconInteractor = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(CombineKt.combine(mobileConnectionsRepositoryKairos.getActiveMobileDataSubscriptionId(), incrementalBuildIncremental, new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Integer num = (Integer) obj2;
                Map map = (Map) obj3;
                switch (i) {
                    case 0:
                        break;
                    default:
                        if (num != null && num.intValue() != -1) {
                            break;
                        }
                        break;
                }
                return (MobileIconInteractor) map.get(num);
            }
        }), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.activeDataIconInteractor")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        final int i2 = 1;
        this.defaultDataIconInteractor = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(CombineKt.combine(mobileConnectionsRepositoryKairos.getDefaultDataSubId(), incrementalBuildIncremental, new Function3() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Integer num = (Integer) obj2;
                Map map = (Map) obj3;
                switch (i2) {
                    case 0:
                        break;
                    default:
                        if (num != null && num.intValue() != -1) {
                            break;
                        }
                        break;
                }
                return (MobileIconInteractor) map.get(num);
            }
        }), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.defaultDataIconInteractor")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.alwaysShowDataRatIcon = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.getAlwaysShowDataRatIcon(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.alwaysShowDataRatIcon")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.alwaysUseCdmaLevel = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.getAlwaysUseCdmaLevel(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.alwaysUseCdmaLevel")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isSingleCarrier = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.isSingleCarrier(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isSingleCarrier")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.defaultMobileIconMapping = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.getDefaultMobileIconMapping(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.defaultMobileIconMapping")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MapsKt__MapsKt.emptyMap());
        this.defaultMobileIconGroup = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.getDefaultMobileIconGroup(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.defaultMobileIconGroup")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), mobileMappingsProxy.getDefaultIcons(MobileMappings.Config.readConfig(context)));
        this.isDefaultConnectionFailed = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.isDefaultConnectionFailed(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isDefaultConnectionFailed")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isForceHidden = FlowKt.stateIn(ToColdFlowKt.toColdConflatedFlow(mobileIconsInteractorKairos.isForceHidden(), kairosNetwork, TaggingKt.nameTag("MobileIconsInteractorKairosAdapter.isForceHidden")), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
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
        return this.repo.getActiveMobileDataSubscriptionId();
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
    public Flow getDefaultDataSubId() {
        return this.repo.getDefaultDataSubId();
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
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$subId = i;
        anonymousClass1.this$0 = this;
        anonymousClass1.subscriptionId = i;
        anonymousClass1.tableLogBuffer = this.logFactory.getOrCreate(FullMobileConnectionRepository.Factory.Companion.tableBufferLogName(i), 100);
        final int i2 = 0;
        anonymousClass1.activity = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i2) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.getMobileIsDefault();
                    case 2:
                        return mobileIconInteractor.isDataConnected();
                    case 3:
                        return mobileIconInteractor.isInService();
                    case 4:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 5:
                        return mobileIconInteractor.isDataEnabled();
                    default:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                }
            }
        });
        final int i3 = 1;
        anonymousClass1.mobileIsDefault = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i3) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.getMobileIsDefault();
                    case 2:
                        return mobileIconInteractor.isDataConnected();
                    case 3:
                        return mobileIconInteractor.isInService();
                    case 4:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 5:
                        return mobileIconInteractor.isDataEnabled();
                    default:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                }
            }
        });
        anonymousClass1.mobileCellularSubId = this.repo.getMobileCellularSubId();
        final int i4 = 2;
        anonymousClass1.isDataConnected = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i4) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.getMobileIsDefault();
                    case 2:
                        return mobileIconInteractor.isDataConnected();
                    case 3:
                        return mobileIconInteractor.isInService();
                    case 4:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 5:
                        return mobileIconInteractor.isDataEnabled();
                    default:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                }
            }
        });
        final int i5 = 3;
        anonymousClass1.isInService = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i5) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.getMobileIsDefault();
                    case 2:
                        return mobileIconInteractor.isDataConnected();
                    case 3:
                        return mobileIconInteractor.isInService();
                    case 4:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 5:
                        return mobileIconInteractor.isDataEnabled();
                    default:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                }
            }
        });
        final int i6 = 4;
        anonymousClass1.isEmergencyOnly = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i6) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.getMobileIsDefault();
                    case 2:
                        return mobileIconInteractor.isDataConnected();
                    case 3:
                        return mobileIconInteractor.isInService();
                    case 4:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 5:
                        return mobileIconInteractor.isDataEnabled();
                    default:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                }
            }
        });
        final int i7 = 5;
        anonymousClass1.isDataEnabled = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i7) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.getMobileIsDefault();
                    case 2:
                        return mobileIconInteractor.isDataConnected();
                    case 3:
                        return mobileIconInteractor.isInService();
                    case 4:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 5:
                        return mobileIconInteractor.isDataEnabled();
                    default:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                }
            }
        });
        final int i8 = 6;
        anonymousClass1.alwaysShowDataRatIcon = anonymousClass1.latest(new Function1() { // from class: com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractorKairosAdapter$getMobileConnectionInteractorForSubId$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                MobileIconInteractor mobileIconInteractor = (MobileIconInteractor) obj;
                switch (i8) {
                    case 0:
                        return mobileIconInteractor.getActivity();
                    case 1:
                        return mobileIconInteractor.getMobileIsDefault();
                    case 2:
                        return mobileIconInteractor.isDataConnected();
                    case 3:
                        return mobileIconInteractor.isInService();
                    case 4:
                        return mobileIconInteractor.isEmergencyOnly();
                    case 5:
                        return mobileIconInteractor.isDataEnabled();
                    default:
                        return mobileIconInteractor.getAlwaysShowDataRatIcon();
                }
            }
        });
        throw new UnsupportedOperationException("temp to do");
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
        return this.repo.isDeviceEmergencyCallCapable();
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
    public StateFlow isUserSetUp() {
        return this.userSetupRepo.isUserSetUp();
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public StateFlow isStackable() {
        return this.isStackable;
    }
}
