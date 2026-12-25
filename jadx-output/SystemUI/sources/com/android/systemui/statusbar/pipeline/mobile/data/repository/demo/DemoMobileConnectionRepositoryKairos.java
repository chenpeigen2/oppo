package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.TransactionScope;
import com.android.systemui.kairos.util.Either;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.util.lifecycle.kairos.KairosBuilder;
import com.android.systemui.util.lifecycle.kairos.KairosBuilderKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DemoMobileConnectionRepositoryKairos implements MobileConnectionRepositoryKairos, KairosBuilder {
    private static final String CARRIER_MERGED_NAME = "Carrier Merged Network";
    public static final Companion Companion = new Companion();
    private static final String DEMO_CARRIER_NAME = "Demo Carrier";
    private final State allowNetworkSliceIndicator;
    private final State carrierId;
    private final State carrierName;
    private final State carrierNetworkChangeActive;
    private final State cdmaLevel;
    private final State cdmaRoaming;
    private final State dataActivityDirection;
    private final State dataConnectionState;
    private final State dataEnabled;
    private final State defaultNumberOfLevels;
    private final State hasPrioritizedNetworkCapabilities;
    private final State inflateSignalStrength;
    private final State isAllowedDuringAirplaneMode;
    private final State isEmergencyOnly;
    private final State isGsm;
    private final State isInEcmMode;
    private final State isInService;
    private final State isNonTerrestrial;
    private final State isRoaming;
    private final State lastEvent;
    private final State lastMobileEvent;
    private final State mobileMappingsReverseLookup;
    private final State networkName;
    private final State numberOfLevels;
    private final State operatorAlphaShort;
    private final State primaryLevel;
    private final State resolvedNetworkType;
    private final State satelliteLevel;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;
    public final /* synthetic */ KairosBuilder $$delegate_0 = KairosBuilderKt.kairosBuilder();
    private final FakeNetworkEventModel.Mobile initialState = new FakeNetworkEventModel.Mobile(null, null, Integer.valueOf(getSubId()), null, false, null, false, false, DEMO_CARRIER_NAME, false, false);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public static State $r8$lambda$66LiL6_1Yld_dxx2YCQMKCnsXCU(Events events, DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos, BuildScope buildScope) {
        FakeNetworkEventModel.Mobile mobile = demoMobileConnectionRepositoryKairos.initialState;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(4);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return buildScope.holdState(events, mobile, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31));
    }

    public static State $r8$lambda$8ktFHYdjeaECfB1q94TwOog6DKU(Events events, Events events2, Events events3, DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos, BuildScope buildScope) {
        Events eventsMapCheap = EventsKt.mapCheap(events, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(15));
        Events eventsMapCheap2 = EventsKt.mapCheap(events2, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(16));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43(0);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        Events eventsMergeLeft = MergeKt.mergeLeft(eventsMapCheap, eventsMapCheap2, EventsKt.mapCheap(events3, demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43));
        Either.First firstM5868boximpl = Either.First.m5868boximpl(Either.First.m5869constructorimpl(demoMobileConnectionRepositoryKairos.initialState));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(8);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        return buildScope.holdState(eventsMergeLeft, firstM5868boximpl, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31));
    }

    public static State $r8$lambda$Ydus8nOL3HP7c4sKLncCK46JdJE(DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos, BuildScope buildScope) {
        State map = StateKt.map(demoMobileConnectionRepositoryKairos.lastEvent, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(13));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(1);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScope, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31), map, demoMobileConnectionRepositoryKairos.getTableLogBuffer(), "", "inflate");
        return map;
    }

    public static ResolvedNetworkType $r8$lambda$ZBSfmbCMj0pyC5Z4MeB66qGl9x4(DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos, TransactionScope transactionScope, Either either) {
        SignalIcon$MobileIconGroup dataType;
        FakeNetworkEventModel.Mobile mobile = (FakeNetworkEventModel.Mobile) (either instanceof Either.First ? ((Either.First) either).value : null);
        if (mobile == null || (dataType = mobile.getDataType()) == null) {
            return ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE;
        }
        String str = (String) ((Map) transactionScope.sample(demoMobileConnectionRepositoryKairos.mobileMappingsReverseLookup)).get(dataType);
        if (str == null) {
            str = "dis";
        }
        return new ResolvedNetworkType.DefaultNetworkType(str);
    }

    /* renamed from: $r8$lambda$bzJPo9d1-pjJSs5vrldbjdbEQwo, reason: not valid java name */
    public static State m6796$r8$lambda$bzJPo9d1pjJSs5vrldbjdbEQwo(DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos, BuildScope buildScope) {
        State state = demoMobileConnectionRepositoryKairos.lastEvent;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43(1);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        State stateMapTransactionally = buildScope.mapTransactionally(state, demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda43);
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(9);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        DiffableExtensionsKairosKt.logDiffsForTable(buildScope, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31), stateMapTransactionally, demoMobileConnectionRepositoryKairos.getTableLogBuffer(), "");
        return stateMapTransactionally;
    }

    public static State $r8$lambda$mIEmmfts9p4D5Jav7bbXdwtBuWA(DemoMobileConnectionRepositoryKairos demoMobileConnectionRepositoryKairos, BuildScope buildScope) {
        State map = StateKt.map(demoMobileConnectionRepositoryKairos.lastEvent, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(17));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31(10);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31.f$0 = demoMobileConnectionRepositoryKairos;
        VarHandle.storeStoreFence();
        DiffableExtensionsKairosKt.logIntDiffsForTable(buildScope, TaggingKt.nameTag(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda31), map, demoMobileConnectionRepositoryKairos.getTableLogBuffer(), "", "defaultNumberOfLevels");
        return map;
    }

    public DemoMobileConnectionRepositoryKairos(int i, TableLogBuffer tableLogBuffer, Events events, Events events2, Events events3, State state) {
        this.subId = i;
        this.tableLogBuffer = tableLogBuffer;
        this.mobileMappingsReverseLookup = state;
        int i2 = 0;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(i2);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0.f$0 = events;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.lastMobileEvent = buildState(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0);
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11();
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11.f$0 = events;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11.f$1 = events3;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11.f$2 = events2;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11.f$3 = this;
        VarHandle.storeStoreFence();
        State stateBuildState = buildState(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda11);
        this.lastEvent = stateBuildState;
        int i3 = 8;
        State map = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i3));
        int i4 = 3;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i4);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1.f$0 = map;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1);
        this.carrierId = map;
        int i5 = 2;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15(i5);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15.f$0 = this;
        VarHandle.storeStoreFence();
        this.inflateSignalStrength = buildState(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15);
        Boolean bool = Boolean.TRUE;
        this.allowNetworkSliceIndicator = StateKt.stateOf(bool);
        Boolean bool2 = Boolean.FALSE;
        this.isEmergencyOnly = StateKt.stateOf(bool2);
        int i6 = 9;
        State map2 = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i6));
        int i7 = 4;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda12 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i7);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda12.f$0 = map2;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda12.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda12);
        this.isRoaming = map2;
        State map3 = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(10));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda13 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(5);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda13.f$0 = map3;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda13.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda13);
        this.operatorAlphaShort = map3;
        State map4 = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(11));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda14 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i2);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda14.f$0 = map4;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda14.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda14);
        this.isInService = map4;
        int i8 = 1;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda0(i8);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02.f$0 = events;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02.f$1 = this;
        VarHandle.storeStoreFence();
        this.isNonTerrestrial = buildState(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda02);
        this.isGsm = StateKt.stateOf(bool2);
        State map5 = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i2));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda16 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(6);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda16.f$0 = map5;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda16.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda16);
        this.cdmaLevel = map5;
        State map6 = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(18));
        int i9 = 7;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda17 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i9);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda17.f$0 = map6;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda17.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda17);
        this.primaryLevel = map6;
        State stateStateOf = StateKt.stateOf(0);
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda18 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i3);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda18.f$0 = stateStateOf;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda18.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda18);
        this.satelliteLevel = stateStateOf;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8();
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8.f$0 = events;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8.f$1 = events3;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8.f$2 = this;
        VarHandle.storeStoreFence();
        State stateBuildState2 = buildState(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda8);
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda19 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i6);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda19.f$0 = stateBuildState2;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda19.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda19);
        this.dataConnectionState = stateBuildState2;
        State map7 = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i8));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda110 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i8);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda110.f$0 = map7;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda110.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda110);
        this.dataActivityDirection = map7;
        State map8 = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i5));
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda111 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda1(i5);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda111.f$0 = map8;
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda111.f$1 = this;
        VarHandle.storeStoreFence();
        onActivated(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda111);
        this.carrierNetworkChangeActive = map8;
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda152 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15(i2);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda152.f$0 = this;
        VarHandle.storeStoreFence();
        this.resolvedNetworkType = buildState(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda152);
        DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15 demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda153 = new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda15(i8);
        demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda153.f$0 = this;
        VarHandle.storeStoreFence();
        State stateBuildState3 = buildState(demoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda153);
        this.defaultNumberOfLevels = stateBuildState3;
        this.numberOfLevels = MobileConnectionRepository.Companion.createNumberOfLevelsState(getInflateSignalStrength(), stateBuildState3);
        this.dataEnabled = StateKt.stateOf(bool);
        this.cdmaRoaming = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i4));
        this.networkName = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i7));
        this.carrierName = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(5));
        this.isAllowedDuringAirplaneMode = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(6));
        this.hasPrioritizedNetworkCapabilities = StateKt.map(stateBuildState, new DemoMobileConnectionRepositoryKairos$$ExternalSyntheticLambda3(i9));
        this.isInEcmMode = StateKt.stateOf(bool2);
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCdmaLevel() {
        return this.cdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getCdmaRoaming() {
        return this.cdmaRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataActivityDirection() {
        return this.dataActivityDirection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataConnectionState() {
        return this.dataConnectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getDataEnabled() {
        return this.dataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getNumberOfLevels() {
        return this.numberOfLevels;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getOperatorAlphaShort() {
        return this.operatorAlphaShort;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getPrimaryLevel() {
        return this.primaryLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getResolvedNetworkType() {
        return this.resolvedNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State getSatelliteLevel() {
        return this.satelliteLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isGsm() {
        return this.isGsm;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isInEcmMode() {
        return this.isInEcmMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public State isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.util.lifecycle.kairos.KairosBuilder
    public void onActivated(Function1 function1) {
        this.$$delegate_0.onActivated(function1);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepositoryKairos
    public void setDataEnabled(boolean z) {
    }
}
