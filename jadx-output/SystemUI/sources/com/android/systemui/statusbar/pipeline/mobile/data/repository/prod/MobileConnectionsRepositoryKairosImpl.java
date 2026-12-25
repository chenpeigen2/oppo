package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.UserHandle;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.Dumpable;
import com.android.systemui.KairosActivatable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.SelectorKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateSelector;
import com.android.systemui.kairos.SwitchKt;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxy;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionsRepositoryKairosImpl implements MobileConnectionsRepositoryKairos, Dumpable, KairosBuilder {
    public static final Companion Companion = new Companion();
    private static final String LOGGING_PREFIX = "Repo";
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activeMobileDataRepository;
    private final State activeMobileDataSubscriptionId;

    @SuppressLint({"MissingPermission"})
    private final Events activeSubChangedInGroupEvent;
    private final CoroutineDispatcher bgDispatcher;
    private final Events carrierConfigChangedEvent;
    private final StateSelector carrierMergedSelector;
    private final State carrierMergedSubId;
    private final Context context;
    private final State defaultConnectionIsValidated;
    private final State defaultConnections;
    private final State defaultDataSubId;
    private final State defaultDataSubRatConfig;
    private final State defaultMobileIconGroup;
    private final State defaultMobileIconMapping;
    private DumpCache dumpCache;
    private final State hasCarrierMergedConnection;
    private final State isAnySimSecure;
    private final State isDeviceEmergencyCallCapable;
    private final State isInEcmMode;
    private final State isInEcmModeTopLevel;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final MobileInputLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final State mobileCellularSubId;
    private final Incremental mobileConnectionsBySubId;
    private final State mobileIsDefault;
    private final Lazy mobileRepoFactory;
    private final Events mobileSubscriptionsChangeEvent;
    private final Events serviceStateChangedEvent;
    private final SubscriptionManager subscriptionManager;
    private final SubscriptionManagerProxy subscriptionManagerProxy;
    private final State subscriptions;
    private final State subscriptionsById;
    private final TableLogBuffer tableLogger;
    private final TelephonyManager telephonyManager;
    private final State telephonyManagerState;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ConnectionRepoFactory {
        Function1 create(int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DumpCache {
        private final Map<Integer, MobileConnectionRepositoryKairos> repos;

        /* JADX WARN: Multi-variable type inference failed */
        public DumpCache(Map<Integer, ? extends MobileConnectionRepositoryKairos> map) {
            this.repos = map;
        }

        public final Map<Integer, MobileConnectionRepositoryKairos> component1() {
            return this.repos;
        }

        public final DumpCache copy(Map<Integer, ? extends MobileConnectionRepositoryKairos> map) {
            return new DumpCache(map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DumpCache) && Intrinsics.areEqual(this.repos, ((DumpCache) obj).repos);
        }

        public final Map<Integer, MobileConnectionRepositoryKairos> getRepos() {
            return this.repos;
        }

        public final int hashCode() {
            return this.repos.hashCode();
        }

        public String toString() {
            return "DumpCache(repos=" + this.repos + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Module {
        public static final Module INSTANCE = new Module();

        public final Set<KairosActivatable> kairosActivatable(Provider provider) {
            return SetsKt__SetsKt.emptySet();
        }
    }

    public static Unit $r8$lambda$86j247zOpWiZKtYr2fytj2Cw5y4(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, Map map) {
        mobileConnectionsRepositoryKairosImpl.logger.logDefaultMobileIconMapping(map);
        return Unit.INSTANCE;
    }

    public static State $r8$lambda$CDb0oqRBAwEeVlHOP0UPBA1SWjg(WifiRepository wifiRepository, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, AirplaneModeRepository airplaneModeRepository, BuildScope buildScope) {
        State stateCombine = CombineKt.combine(buildScope.toState(wifiRepository.getWifiNetwork(), TaggingKt.nameTag("MobileConnectionsRepositoryKairos.wifiNetwork")), mobileConnectionsRepositoryKairosImpl.defaultConnections, buildScope.toState(airplaneModeRepository.isAirplaneMode(), TaggingKt.nameTag("MobileConnectionsRepositoryKairos.isAirplaneMode")), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32());
        DiffableExtensionsKairosKt.logIntDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.carrierMergedSubId"), stateCombine, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "carrierMergedSubId");
        return stateCombine;
    }

    public static Unit $r8$lambda$Dmdm3_JoBMp2a1GHz8XyGZ_0pS0(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, MobileMappings.Config config) {
        mobileConnectionsRepositoryKairosImpl.logger.logDefaultDataSubRatConfig(config);
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$FP-Emtl96cA5pkUiVpSRbuG5NOs, reason: not valid java name */
    public static State m6811$r8$lambda$FPEmtl96cA5pkUiVpSRbuG5NOs(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        State state = buildScope.toState(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryKairosImpl$isAnySimSecure$1$1(mobileConnectionsRepositoryKairosImpl, null)), mobileConnectionsRepositoryKairosImpl.mainDispatcher), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isAnySimSecure"));
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isAnySimSecure::logDiffs"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "isAnySimSecure");
        return state;
    }

    public static Unit $r8$lambda$Mo1p3skAG_bOxEIJlqjyHnuY7sM(State state, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultConnectionIsValidated"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "defaultConnectionIsValidated");
        return Unit.INSTANCE;
    }

    public static Function1 $r8$lambda$N6gOM20LQROp01OfdwKvbw12ZBI(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, Map.Entry entry) {
        int iIntValue = ((Number) entry.getKey()).intValue();
        entry.getValue();
        return ((ConnectionRepoFactory) mobileConnectionsRepositoryKairosImpl.mobileRepoFactory.get()).create(iIntValue);
    }

    /* renamed from: $r8$lambda$PjMoAhU2iyQ0mXFLVzF3uhjhK-U, reason: not valid java name */
    public static Unit m6812$r8$lambda$PjMoAhU2iyQ0mXFLVzF3uhjhKU(State state, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.mobileIsDefault"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "mobileIsDefault");
        return Unit.INSTANCE;
    }

    public static State $r8$lambda$RkR0F2uYMcsKrpRht_3MWuGmkzc(BroadcastDispatcher broadcastDispatcher, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        State state = buildScope.toState(FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED"), (UserHandle) null, 0, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(9), 14), new MobileConnectionsRepositoryKairosImpl$defaultDataSubId$1$2(mobileConnectionsRepositoryKairosImpl, null)), null, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubId"));
        DiffableExtensionsKairosKt.logIntDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubId::logDiffs"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "defaultSubId");
        return state;
    }

    public static Unit $r8$lambda$VGiVf_caG_NnWxUoXa_8gsNSPWQ(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, Map map) {
        mobileConnectionsRepositoryKairosImpl.dumpCache = new DumpCache(map);
        return Unit.INSTANCE;
    }

    public static MobileMappings.Config $r8$lambda$Y06AGbQz6d4HE2DfppbBEGxmpzs(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) throws Resources.NotFoundException {
        MobileMappings.Config config = MobileMappings.Config.readConfig(mobileConnectionsRepositoryKairosImpl.context);
        NameTag nameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubRatConfig");
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2(1);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$1 = mobileConnectionsRepositoryKairosImpl;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$0 = config;
        VarHandle.storeStoreFence();
        BuildScopeKt.effect$default(buildScope, nameTag, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2, 1);
        return config;
    }

    public static Incremental $r8$lambda$d_8JfLNQLqSJTDMi8L0FQa0AAos(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        Incremental incrementalAsIncremental = IncrementalKt.asIncremental(StateKt.map(mobileConnectionsRepositoryKairosImpl.subscriptionsById, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(10)), (NameTag) null);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4.f$0 = mobileConnectionsRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        Incremental incrementalApplyLatestSpecForKey = buildScope.applyLatestSpecForKey(IncrementalKt.mapValues(incrementalAsIncremental, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4), (Integer) null, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.mobileConnectionsBySubId"));
        NameTag nameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.dumpCache");
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(4);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42.f$0 = mobileConnectionsRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        buildScope.observe(incrementalApplyLatestSpecForKey, EmptyCoroutineContext.INSTANCE, nameTag, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42);
        return incrementalApplyLatestSpecForKey;
    }

    public static State $r8$lambda$dwmYxbDY6y36vKb2gCJIjWWcOIU(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        Events eventsMergeLeft = MergeKt.mergeLeft(StateKt.getChanges(mobileConnectionsRepositoryKairosImpl.getDefaultDataSubId()), mobileConnectionsRepositoryKairosImpl.carrierConfigChangedEvent);
        NameTag nameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubRatConfig::rebuildOn");
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(9);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5.f$0 = mobileConnectionsRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        return BuildScopeKt.rebuildOn(buildScope, eventsMergeLeft, nameTag, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5);
    }

    /* renamed from: $r8$lambda$f-b5sgC0Ll88lC2Qryuq4ytjXV4, reason: not valid java name */
    public static State m6813$r8$lambda$fb5sgC0Ll88lC2Qryuq4ytjXV4(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        Events events = mobileConnectionsRepositoryKairosImpl.serviceStateChangedEvent;
        NameTag nameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isDeviceEmergencyCallCapable::rebuildOn");
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5.f$0 = mobileConnectionsRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        State stateHoldState = buildScope.holdState(SwitchKt.switchEvents(BuildScopeKt.rebuildOn(buildScope, events, nameTag, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5)), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isDeviceEmergencyCallCapable"));
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.isDeviceEmergencyCallCapable::logDiffs"), stateHoldState, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "deviceEmergencyOnly");
        return stateHoldState;
    }

    public static Unit $r8$lambda$kXaa8Z0nLL84lGDXG4G3asmEWyY(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl) {
        mobileConnectionsRepositoryKairosImpl.logger.logActionCarrierConfigChanged();
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$nbuZ4lPCJ6js91F-C3xDVZEEpNQ, reason: not valid java name */
    public static Unit m6814$r8$lambda$nbuZ4lPCJ6js91FC3xDVZEEpNQ(State state, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.hasCarrierMergedConnection"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "hasCarrierMergedConnection");
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$os2NwSCVzrpMqgZro6h0YukNFBI(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, SignalIcon$MobileIconGroup signalIcon$MobileIconGroup) {
        mobileConnectionsRepositoryKairosImpl.logger.logDefaultMobileIconGroup(signalIcon$MobileIconGroup);
        return Unit.INSTANCE;
    }

    public static State $r8$lambda$tA9mqkn3IC5OObqYhMpQ5jGgB3A(MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        Events eventsMergeLeft = MergeKt.mergeLeft(mobileConnectionsRepositoryKairosImpl.mobileSubscriptionsChangeEvent, StateKt.getChanges(mobileConnectionsRepositoryKairosImpl.carrierMergedSubId));
        NameTag nameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.subscriptions::rebuildOn");
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5.f$0 = mobileConnectionsRepositoryKairosImpl;
        VarHandle.storeStoreFence();
        State stateHoldState = buildScope.holdState(SwitchKt.switchEvents(BuildScopeKt.rebuildOn(buildScope, eventsMergeLeft, nameTag, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5)), CollectionsKt__CollectionsKt.emptyList(), TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.subscriptions"));
        DiffableExtensionsKairosKt.logListDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.subscriptions::logDiffs"), stateHoldState, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "subscriptions");
        return stateHoldState;
    }

    public static Unit $r8$lambda$uZOH14_uyq7ITgoUM6aeq2JwEjc(State state, MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl, BuildScope buildScope) {
        DiffableExtensionsKairosKt.logIntDiffsForTable(buildScope, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.activeMobileDataSubscriptionId"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, LOGGING_PREFIX, "activeSubId");
        return Unit.INSTANCE;
    }

    public MobileConnectionsRepositoryKairosImpl(ConnectivityRepository connectivityRepository, SubscriptionManager subscriptionManager, SubscriptionManagerProxy subscriptionManagerProxy, TelephonyManager telephonyManager, MobileInputLogger mobileInputLogger, TableLogBuffer tableLogBuffer, MobileMappingsProxy mobileMappingsProxy, BroadcastDispatcher broadcastDispatcher, Context context, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, AirplaneModeRepository airplaneModeRepository, WifiRepository wifiRepository, KeyguardUpdateMonitor keyguardUpdateMonitor, DumpManager dumpManager, Lazy lazy) {
        this.subscriptionManager = subscriptionManager;
        this.subscriptionManagerProxy = subscriptionManagerProxy;
        this.telephonyManager = telephonyManager;
        this.logger = mobileInputLogger;
        this.tableLogger = tableLogBuffer;
        this.context = context;
        this.bgDispatcher = coroutineDispatcher;
        this.mainDispatcher = coroutineDispatcher2;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mobileRepoFactory = lazy;
        dumpManager.registerNormalDumpable("MobileConnectionsRepositoryKairos", this);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0();
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0.f$0 = wifiRepository;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0.f$1 = this;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0.f$2 = airplaneModeRepository;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda0);
        this.carrierMergedSubId = stateBuildState;
        int i = 4;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(i);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileSubscriptionsChangeEvent = buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5);
        int i2 = 1;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(i2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3.f$0 = broadcastDispatcher;
        VarHandle.storeStoreFence();
        this.serviceStateChangedEvent = buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3);
        int i3 = 5;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda52 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(i3);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        this.isDeviceEmergencyCallCapable = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda52);
        int i4 = 6;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda53 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(i4);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        this.subscriptions = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda53);
        this.subscriptionsById = StateKt.map(getSubscriptions(), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i3));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda54 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(7);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda54.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileConnectionsBySubId = buildIncremental(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda54);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda55 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(8);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda55.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState2 = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda55);
        this.telephonyManagerState = stateBuildState2;
        State map = StateKt.map(stateBuildState2, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i4));
        int i5 = 3;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i5);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12.f$0 = map;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12);
        this.activeMobileDataSubscriptionId = map;
        this.activeMobileDataRepository = CombineKt.combine(getActiveMobileDataSubscriptionId(), getMobileConnectionsBySubId(), new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda1());
        int i6 = 0;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2(i6);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$0 = broadcastDispatcher;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        this.defaultDataSubId = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(i6);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32.f$0 = broadcastDispatcher;
        VarHandle.storeStoreFence();
        Events eventsBuildEvents = buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda32);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(i6);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.carrierConfigChangedEvent = EventsKt.onEach(eventsBuildEvents, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda56 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(i6);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda56.f$0 = this;
        VarHandle.storeStoreFence();
        this.defaultDataSubRatConfig = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda56);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6(i6);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6.f$0 = this;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6.f$1 = mobileMappingsProxy;
        VarHandle.storeStoreFence();
        this.defaultMobileIconMapping = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda6(i2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62.f$0 = this;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62.f$1 = mobileMappingsProxy;
        VarHandle.storeStoreFence();
        this.defaultMobileIconGroup = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda62);
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda57 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(10);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda57.f$0 = this;
        VarHandle.storeStoreFence();
        this.isAnySimSecure = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda57);
        int i7 = 2;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(i7);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33.f$0 = connectivityRepository;
        VarHandle.storeStoreFence();
        State stateBuildState3 = buildState(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda33);
        this.defaultConnections = stateBuildState3;
        State map2 = StateKt.map(stateBuildState3, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i6));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i6);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122.f$0 = map2;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda122);
        this.mobileIsDefault = map2;
        this.mobileCellularSubId = StateKt.map(stateBuildState3, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i2));
        State map3 = StateKt.map(stateBuildState, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i7));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123.f$0 = map3;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda123);
        this.hasCarrierMergedConnection = map3;
        State map4 = StateKt.map(stateBuildState3, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i5));
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda12(i7);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124.f$0 = map4;
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda124);
        this.defaultConnectionIsValidated = map4;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda58 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda5(i2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda58.f$0 = this;
        VarHandle.storeStoreFence();
        this.activeSubChangedInGroupEvent = buildEvents(mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda58);
        State map5 = StateKt.map(stateBuildState2, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(i));
        this.isInEcmModeTopLevel = map5;
        MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4 mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42 = new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda4(i2);
        mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42.f$0 = this;
        VarHandle.storeStoreFence();
        this.isInEcmMode = StateKt.flatMap(map5, mobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda42);
        this.carrierMergedSelector = SelectorKt.selector(stateBuildState, null);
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

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        DumpCache dumpCache = this.dumpCache;
        if (dumpCache == null) {
            return;
        }
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, " ");
        indentingPrintWriter.println("Connection cache:");
        indentingPrintWriter.increaseIndent();
        for (Map.Entry<Integer, MobileConnectionRepositoryKairos> entry : dumpCache.getRepos().entrySet()) {
            indentingPrintWriter.println(entry.getKey().intValue() + IssueRecordingState.TAG_TITLE_DELIMITER + entry.getValue());
        }
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println("Connections (" + dumpCache.getRepos().size() + " total):");
        indentingPrintWriter.increaseIndent();
        for (MobileConnectionRepositoryKairos mobileConnectionRepositoryKairos : dumpCache.getRepos().values()) {
            if (mobileConnectionRepositoryKairos instanceof FullMobileConnectionRepositoryKairos) {
                ((FullMobileConnectionRepositoryKairos) mobileConnectionRepositoryKairos).dump(indentingPrintWriter);
            }
        }
        indentingPrintWriter.decreaseIndent();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public Events getActiveSubChangedInGroupEvent() {
        return this.activeSubChangedInGroupEvent;
    }

    public final StateSelector getCarrierMergedSelector() {
        return this.carrierMergedSelector;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultConnectionIsValidated() {
        return this.defaultConnectionIsValidated;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public Incremental getMobileConnectionsBySubId() {
        return this.mobileConnectionsBySubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getSubscriptions() {
        return this.subscriptions;
    }

    public final State getSubscriptionsById() {
        return this.subscriptionsById;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State isAnySimSecure() {
        return this.isAnySimSecure;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State isInEcmMode() {
        return this.isInEcmMode;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }
}
