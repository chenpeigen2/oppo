package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import android.content.Context;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.FilterKt;
import com.android.systemui.kairos.GroupByKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoModeWifiDataSourceKairos;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DemoMobileConnectionsRepositoryKairos implements MobileConnectionsRepositoryKairos, KairosBuilder {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_CARRIER_NAME = "demo carrier";
    private static final String TAG = "DemoMobileConnectionsRepo";
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final State activeCarrierMergedSubscription;
    private final State activeMobileDataRepository;
    private final State activeMobileDataSubscriptionId;
    private final State activeMobileSubscriptions;
    private final Events activeSubChangedInGroupEvent;
    private final Events carrierMergedEvents;
    private final State defaultConnectionIsValidated;
    private final State defaultDataSubId;
    private final State defaultDataSubRatConfig;
    private final State defaultMobileIconGroup;
    private final State defaultMobileIconMapping;
    private final State hasCarrierMergedConnection;
    private final State isAnySimSecure;
    private final State isDeviceEmergencyCallCapable;
    private final State isInEcmMode;
    private final State lastSeenSubId;
    private final TableLogBufferFactory logFactory;
    private final State mobileCellularSubId;
    private final KeyedEvents mobileEventsBySubId;
    private final Events mobileEventsWithSubId;
    private final State mobileIsDefault;
    private final State mobileMappingsReverseLookup;
    private final Incremental reposBySubId;
    private final State subscriptionIds;
    private final State subscriptions;
    private final State subscriptionsById;
    private final DemoModeWifiDataSourceKairos wifiDataSource;
    private final KeyedEvents wifiEventsBySubId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        DemoMobileConnectionsRepositoryKairos create();
    }

    /* renamed from: $r8$lambda$-Ni3LjZEsO8moPqtewKznPN1E_A, reason: not valid java name */
    public static Pair m6797$r8$lambda$Ni3LjZEsO8moPqtewKznPN1E_A(DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos, TransactionScope transactionScope, FakeNetworkEventModel fakeNetworkEventModel) {
        if (fakeNetworkEventModel == null) {
            return null;
        }
        Integer subId = fakeNetworkEventModel.getSubId();
        if (subId == null) {
            subId = (Integer) transactionScope.sample(demoMobileConnectionsRepositoryKairos.lastSeenSubId);
        }
        if (subId != null) {
            return TuplesKt.to(Integer.valueOf(subId.intValue()), fakeNetworkEventModel);
        }
        return null;
    }

    public static Incremental $r8$lambda$9DuT7DIfurxNI_ZydO878aL8VWo(DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos, BuildScope buildScope) {
        Incremental incrementalAsIncremental = IncrementalKt.asIncremental(demoMobileConnectionsRepositoryKairos.subscriptionsById, (NameTag) null);
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(2);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0.f$0 = demoMobileConnectionsRepositoryKairos;
        VarHandle.storeStoreFence();
        return buildScope.applyLatestSpecForKey(IncrementalKt.mapValues(incrementalAsIncremental, demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0), (Integer) null, TaggingKt.nameTag("DemoMobileConnectionsRepositoryKairos.reposBySubId"));
    }

    /* renamed from: $r8$lambda$IFA2CUwZ4nSdtyME2t5-re-R92w, reason: not valid java name */
    public static Function1 m6798$r8$lambda$IFA2CUwZ4nSdtyME2t5reR92w(DemoMobileConnectionsRepositoryKairos demoMobileConnectionsRepositoryKairos, TransactionScope transactionScope, FakeNetworkEventModel fakeNetworkEventModel) {
        if (fakeNetworkEventModel != null) {
            if (fakeNetworkEventModel instanceof FakeNetworkEventModel.Mobile) {
                Integer subId = ((FakeNetworkEventModel.Mobile) fakeNetworkEventModel).getSubId();
                if (subId != null) {
                    int iIntValue = subId.intValue();
                    DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21(0);
                    demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21.f$0 = iIntValue;
                    VarHandle.storeStoreFence();
                    return demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21;
                }
            } else {
                if (!(fakeNetworkEventModel instanceof FakeNetworkEventModel.MobileDisabled)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                Integer subId2 = ((FakeNetworkEventModel.MobileDisabled) fakeNetworkEventModel).getSubId();
                if (subId2 == null) {
                    Set set = (Set) transactionScope.sample(demoMobileConnectionsRepositoryKairos.activeMobileSubscriptions);
                    if (set.size() == 1) {
                        subId2 = (Integer) CollectionsKt___CollectionsKt.first(set);
                    } else {
                        BluetoothUtils$$ExternalSyntheticOutline0.m("processDisabledMobileState: Unable to infer subscription to disable. Specify subId using '-e slot <subId>'. Known subIds: [", CollectionsKt___CollectionsKt.joinToString$default(set, ",", null, null, null, 62), "]", TAG);
                        subId2 = null;
                    }
                }
                if (subId2 != null) {
                    int iIntValue2 = subId2.intValue();
                    DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda212 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda21(1);
                    demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda212.f$0 = iIntValue2;
                    VarHandle.storeStoreFence();
                    return demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda212;
                }
            }
        }
        return null;
    }

    public DemoMobileConnectionsRepositoryKairos(DemoModeMobileConnectionDataSourceKairos demoModeMobileConnectionDataSourceKairos, DemoModeWifiDataSourceKairos demoModeWifiDataSourceKairos, Context context, TableLogBufferFactory tableLogBufferFactory) {
        this.wifiDataSource = demoModeWifiDataSourceKairos;
        this.logFactory = tableLogBufferFactory;
        Events mobileEvents = demoModeMobileConnectionDataSourceKairos.getMobileEvents();
        int i = 0;
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(i);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Events eventsMapNotNull = EventsKt.mapNotNull(mobileEvents, demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0);
        this.mobileEventsWithSubId = eventsMapNotNull;
        this.mobileEventsBySubId = GroupByKt.groupByKey(EventsKt.map(eventsMapNotNull, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(8)), null);
        Events eventsFilterNotNull = FilterKt.filterNotNull(EventsKt.mapCheap(getWifiEvents(), DemoMobileConnectionsRepositoryKairos$special$$inlined$filterIsInstance$1.INSTANCE));
        this.carrierMergedEvents = eventsFilterNotNull;
        this.wifiEventsBySubId = GroupByKt.groupBy(eventsFilterNotNull, null, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(9));
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6(i);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6.f$0 = this;
        VarHandle.storeStoreFence();
        this.lastSeenSubId = buildState(demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6);
        int i2 = 2;
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda62 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6(i2);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda62.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda62);
        this.activeCarrierMergedSubscription = stateBuildState;
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8();
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8.f$0 = demoModeMobileConnectionDataSourceKairos;
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8.f$1 = this;
        VarHandle.storeStoreFence();
        State stateBuildState2 = buildState(demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda8);
        this.activeMobileSubscriptions = stateBuildState2;
        State stateCombine = CombineKt.combine(stateBuildState2, stateBuildState, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2(i2));
        this.subscriptionIds = stateCombine;
        int i3 = 1;
        State map = StateKt.map(stateCombine, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(i3));
        this.subscriptionsById = map;
        this.subscriptions = StateKt.map(map, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(i2));
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda63 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda6(i3);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda63.f$0 = this;
        VarHandle.storeStoreFence();
        Incremental incrementalBuildIncremental = buildIncremental(demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda63);
        this.reposBySubId = incrementalBuildIncremental;
        this.activeMobileDataSubscriptionId = StateKt.map(getSubscriptions(), new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda1(i));
        this.activeMobileDataRepository = CombineKt.combine(getActiveMobileDataSubscriptionId(), incrementalBuildIncremental, new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda2(i));
        this.activeSubChangedInGroupEvent = EventsKt.getEmptyEvents();
        this.defaultDataSubRatConfig = StateKt.stateOf(MobileMappings.Config.readConfig(context));
        this.defaultMobileIconGroup = StateKt.stateOf(TelephonyIcons.THREE_G);
        Boolean bool = Boolean.FALSE;
        this.isDeviceEmergencyCallCapable = StateKt.stateOf(bool);
        this.isAnySimSecure = StateKt.stateOf(bool);
        this.defaultMobileIconMapping = StateKt.stateOf(TelephonyIcons.ICON_NAME_TO_ICON);
        State defaultMobileIconMapping = getDefaultMobileIconMapping();
        DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda02 = new DemoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda0(3);
        demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mobileMappingsReverseLookup = StateKt.map(defaultMobileIconMapping, demoMobileConnectionsRepositoryKairos$$ExternalSyntheticLambda02);
        this.defaultDataSubId = StateKt.stateOf(null);
        Boolean bool2 = Boolean.TRUE;
        this.mobileIsDefault = StateKt.stateOf(bool2);
        this.mobileCellularSubId = StateKt.stateOf(-1);
        this.hasCarrierMergedConnection = StateKt.stateOf(bool);
        this.defaultConnectionIsValidated = StateKt.stateOf(bool2);
        this.isInEcmMode = StateKt.stateOf(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Events getWifiEvents() {
        return this.wifiDataSource.getWifiEvents();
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
        return this.reposBySubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepositoryKairos
    public State getSubscriptions() {
        return this.subscriptions;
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
