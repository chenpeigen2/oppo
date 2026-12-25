package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.log.table.TableLogBufferFactory;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoModeWifiDataSource;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DemoMobileConnectionsRepository implements MobileConnectionsRepository {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_CARRIER_NAME = "demo carrier";
    private static final String TAG = "DemoMobileConnectionsRepo";
    private final MutableStateFlow _subscriptions;
    private final StateFlow activeMobileDataRepository;
    private final StateFlow activeMobileDataSubscriptionId;
    private final Flow activeSubChangedInGroupEvent;
    private Integer carrierMergedSubId;
    private final StateFlow defaultConnectionIsValidated;
    private final MutableStateFlow defaultDataSubId;
    private final MutableStateFlow defaultDataSubRatConfig;
    private final Flow defaultMobileIconGroup;
    private final MutableStateFlow defaultMobileIconMapping;
    private final MutableStateFlow hasCarrierMergedConnection;
    private final Flow isAnySimSecure;
    private final StateFlow isDeviceEmergencyCallCapable;
    private final TableLogBufferFactory logFactory;
    private final MutableStateFlow mobileCellularSubId;
    private final DemoModeMobileConnectionDataSource mobileDataSource;
    private Job mobileDemoCommandJob;
    private final StateFlow mobileIsDefault;
    private final StateFlow mobileMappingsReverseLookup;
    private final CoroutineScope scope;
    private final StateFlow subscriptions;
    private final DemoModeWifiDataSource wifiDataSource;
    private Job wifiDemoCommandJob;
    private Map<Integer, CacheContainer> connectionRepoCache = new LinkedHashMap();
    private final Map<Integer, SubscriptionModel> subscriptionInfoCache = new LinkedHashMap();
    private final MutableSharedFlow demoModeFinishedEvent = SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository$startProcessingCommands$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository$startProcessingCommands$1$1, reason: invalid class name and collision with other inner class name */
        public final class C05051 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ DemoMobileConnectionsRepository this$0;

            public /* synthetic */ C05051(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        DemoMobileConnectionsRepository.access$processMobileEvent(this.this$0, (FakeNetworkEventModel) obj);
                        break;
                    default:
                        DemoMobileConnectionsRepository.access$processWifiEvent(this.this$0, (FakeWifiEventModel) obj);
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DemoMobileConnectionsRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowFilterNotNull = FlowKt.filterNotNull(DemoMobileConnectionsRepository.this.mobileDataSource.getMobileEvents());
                DemoMobileConnectionsRepository demoMobileConnectionsRepository = DemoMobileConnectionsRepository.this;
                C05051 c05051 = new C05051(0);
                c05051.this$0 = demoMobileConnectionsRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowFilterNotNull.collect(c05051, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository$startProcessingCommands$2, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DemoMobileConnectionsRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowFilterNotNull = FlowKt.filterNotNull(DemoMobileConnectionsRepository.this.wifiDataSource.getWifiEvents());
                DemoMobileConnectionsRepository demoMobileConnectionsRepository = DemoMobileConnectionsRepository.this;
                AnonymousClass1.C05051 c05051 = new AnonymousClass1.C05051(i2);
                c05051.this$0 = demoMobileConnectionsRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowFilterNotNull.collect(c05051, this) == coroutine_suspended) {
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

    public DemoMobileConnectionsRepository(DemoModeMobileConnectionDataSource demoModeMobileConnectionDataSource, DemoModeWifiDataSource demoModeWifiDataSource, CoroutineScope coroutineScope, Context context, TableLogBufferFactory tableLogBufferFactory) {
        this.mobileDataSource = demoModeMobileConnectionDataSource;
        this.wifiDataSource = demoModeWifiDataSource;
        this.scope = coroutineScope;
        this.logFactory = tableLogBufferFactory;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(CollectionsKt__CollectionsKt.emptyList());
        this._subscriptions = MutableStateFlow;
        Flow flowOnEach = FlowKt.onEach(MutableStateFlow, new DemoMobileConnectionsRepository$subscriptions$1(this, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.subscriptions = FlowKt.stateIn(flowOnEach, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), MutableStateFlow.getValue());
        Flow flowMapLatest = FlowKt.mapLatest(getSubscriptions(), new DemoMobileConnectionsRepository$activeMobileDataSubscriptionId$1(2, null));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        SubscriptionModel subscriptionModel = (SubscriptionModel) CollectionsKt___CollectionsKt.firstOrNull((List) getSubscriptions().getValue());
        this.activeMobileDataSubscriptionId = FlowKt.stateIn(flowMapLatest, coroutineScope, sharingStartedWhileSubscribed$default, Integer.valueOf(subscriptionModel != null ? subscriptionModel.getSubscriptionId() : -1));
        StateFlow activeMobileDataSubscriptionId = getActiveMobileDataSubscriptionId();
        DemoMobileConnectionsRepository$special$$inlined$map$1 demoMobileConnectionsRepository$special$$inlined$map$1 = new DemoMobileConnectionsRepository$special$$inlined$map$1();
        demoMobileConnectionsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = activeMobileDataSubscriptionId;
        demoMobileConnectionsRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeMobileDataRepository = FlowKt.stateIn(demoMobileConnectionsRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), getRepoForSubId(((Number) getActiveMobileDataSubscriptionId().getValue()).intValue()));
        this.activeSubChangedInGroupEvent = FlowKt.flowOf((Object[]) new Unit[0]);
        this.defaultDataSubRatConfig = StateFlowKt.MutableStateFlow(MobileMappings.Config.readConfig(context));
        this.defaultMobileIconGroup = FlowKt.flowOf(TelephonyIcons.THREE_G);
        Boolean bool = Boolean.FALSE;
        this.isDeviceEmergencyCallCapable = StateFlowKt.MutableStateFlow(bool);
        this.isAnySimSecure = FlowKt.flowOf(Boolean.valueOf(getIsAnySimSecure()));
        this.defaultMobileIconMapping = StateFlowKt.MutableStateFlow(TelephonyIcons.ICON_NAME_TO_ICON);
        this.mobileMappingsReverseLookup = FlowKt.stateIn(FlowKt.mapLatest(getDefaultMobileIconMapping(), new DemoMobileConnectionsRepository$mobileMappingsReverseLookup$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), reverse$1((Map) getDefaultMobileIconMapping().getValue()));
        this.defaultDataSubId = StateFlowKt.MutableStateFlow(null);
        Boolean bool2 = Boolean.TRUE;
        this.mobileIsDefault = StateFlowKt.MutableStateFlow(bool2);
        this.mobileCellularSubId = StateFlowKt.MutableStateFlow(-1);
        this.hasCarrierMergedConnection = StateFlowKt.MutableStateFlow(bool);
        this.defaultConnectionIsValidated = StateFlowKt.MutableStateFlow(bool2);
    }

    public static final void access$dropUnusedReposFromCache(DemoMobileConnectionsRepository demoMobileConnectionsRepository, List list) {
        demoMobileConnectionsRepository.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((SubscriptionModel) it.next()).getSubscriptionId()));
        }
        Map<Integer, CacheContainer> map = demoMobileConnectionsRepository.connectionRepoCache;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, CacheContainer> entry : map.entrySet()) {
            if (arrayList.contains(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        demoMobileConnectionsRepository.connectionRepoCache = MapsKt__MapsKt.toMutableMap(linkedHashMap);
    }

    public static final void access$processMobileEvent(DemoMobileConnectionsRepository demoMobileConnectionsRepository, FakeNetworkEventModel fakeNetworkEventModel) {
        int subscriptionId;
        if (fakeNetworkEventModel instanceof FakeNetworkEventModel.Mobile) {
            demoMobileConnectionsRepository.processEnabledMobileState((FakeNetworkEventModel.Mobile) fakeNetworkEventModel);
            return;
        }
        demoMobileConnectionsRepository.getClass();
        if (!(fakeNetworkEventModel instanceof FakeNetworkEventModel.MobileDisabled)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        Integer subId = ((FakeNetworkEventModel.MobileDisabled) fakeNetworkEventModel).getSubId();
        if (((List) demoMobileConnectionsRepository._subscriptions.getValue()).isEmpty()) {
            return;
        }
        if (subId != null) {
            subscriptionId = subId.intValue();
        } else {
            int size = ((List) demoMobileConnectionsRepository._subscriptions.getValue()).size();
            MutableStateFlow mutableStateFlow = demoMobileConnectionsRepository._subscriptions;
            if (size > 1) {
                BluetoothUtils$$ExternalSyntheticOutline0.m("processDisabledMobileState: Unable to infer subscription to disable. Specify subId using '-e slot <subId>'Known subIds: [", CollectionsKt___CollectionsKt.joinToString$default((Iterable) mutableStateFlow.getValue(), ",", null, null, new DemoMobileConnectionsRepository$$ExternalSyntheticLambda0(), 30), "]", TAG);
                return;
            }
            subscriptionId = ((SubscriptionModel) ((List) mutableStateFlow.getValue()).get(0)).getSubscriptionId();
        }
        demoMobileConnectionsRepository.removeSubscription(subscriptionId);
    }

    public static final void access$processWifiEvent(DemoMobileConnectionsRepository demoMobileConnectionsRepository, FakeWifiEventModel fakeWifiEventModel) {
        if (fakeWifiEventModel instanceof FakeWifiEventModel.WifiDisabled) {
            demoMobileConnectionsRepository.disableCarrierMerged();
            return;
        }
        if (fakeWifiEventModel instanceof FakeWifiEventModel.Wifi) {
            demoMobileConnectionsRepository.disableCarrierMerged();
            return;
        }
        if (!(fakeWifiEventModel instanceof FakeWifiEventModel.CarrierMerged)) {
            demoMobileConnectionsRepository.getClass();
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        FakeWifiEventModel.CarrierMerged carrierMerged = (FakeWifiEventModel.CarrierMerged) fakeWifiEventModel;
        Integer num = demoMobileConnectionsRepository.carrierMergedSubId;
        int subscriptionId = carrierMerged.getSubscriptionId();
        if (num == null || num.intValue() != subscriptionId) {
            demoMobileConnectionsRepository.disableCarrierMerged();
        }
        int subscriptionId2 = carrierMerged.getSubscriptionId();
        demoMobileConnectionsRepository.maybeCreateSubscription(subscriptionId2);
        demoMobileConnectionsRepository.carrierMergedSubId = Integer.valueOf(subscriptionId2);
        demoMobileConnectionsRepository.getDefaultDataSubId().setValue(Integer.valueOf(subscriptionId2));
        demoMobileConnectionsRepository.getRepoForSubId(subscriptionId2).processCarrierMergedEvent(carrierMerged);
    }

    public static Map reverse$1(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(entry.getValue(), entry.getKey());
        }
        return linkedHashMap;
    }

    public final void disableCarrierMerged() {
        Integer num = this.carrierMergedSubId;
        if (num != null) {
            int iIntValue = num.intValue();
            CacheContainer cacheContainer = this.connectionRepoCache.get(this.carrierMergedSubId);
            FakeNetworkEventModel.Mobile lastMobileState = cacheContainer != null ? cacheContainer.getLastMobileState() : null;
            if (lastMobileState != null) {
                processEnabledMobileState(lastMobileState);
            } else {
                removeSubscription(iIntValue);
            }
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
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
    public Flow getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    public final MutableSharedFlow getDemoModeFinishedEvent() {
        return this.demoModeFinishedEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public boolean getIsAnySimSecure() {
        return false;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public DemoMobileConnectionRepository getRepoForSubId(int i) {
        CacheContainer cacheContainer = this.connectionRepoCache.get(Integer.valueOf(i));
        DemoMobileConnectionRepository repo = cacheContainer != null ? cacheContainer.getRepo() : null;
        if (repo != null) {
            return repo;
        }
        CacheContainer cacheContainer2 = new CacheContainer(new DemoMobileConnectionRepository(i, this.logFactory.getOrCreate("DemoMobileConnectionLog[" + i + "]", 100), this.scope), null);
        this.connectionRepoCache.put(Integer.valueOf(i), cacheContainer2);
        return cacheContainer2.getRepo();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Flow isAnySimSecure() {
        return this.isAnySimSecure;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public Object isInEcmMode(Continuation continuation) {
        return Boxing.boxBoolean(false);
    }

    public final void maybeCreateSubscription(int i) {
        if (this.subscriptionInfoCache.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.subscriptionInfoCache.put(Integer.valueOf(i), new SubscriptionModel(i, false, false, null, DEFAULT_CARRIER_NAME, -1, i, 12));
        this._subscriptions.setValue(CollectionsKt___CollectionsKt.toList(this.subscriptionInfoCache.values()));
    }

    public final void processEnabledMobileState(FakeNetworkEventModel.Mobile mobile) {
        Integer subId = mobile.getSubId();
        int iIntValue = subId != null ? subId.intValue() : 1;
        maybeCreateSubscription(iIntValue);
        DemoMobileConnectionRepository repoForSubId = getRepoForSubId(iIntValue);
        CacheContainer cacheContainer = this.connectionRepoCache.get(Integer.valueOf(iIntValue));
        if (cacheContainer != null) {
            cacheContainer.setLastMobileState(mobile);
        }
        getDefaultDataSubId().setValue(Integer.valueOf(iIntValue));
        getMobileCellularSubId().setValue(getActiveMobileDataSubscriptionId().getValue());
        String str = (String) ((Map) this.mobileMappingsReverseLookup.getValue()).get(mobile.getDataType());
        if (str == null) {
            str = "dis";
        }
        repoForSubId.processDemoMobileEvent(mobile, new ResolvedNetworkType.DefaultNetworkType(str));
    }

    public final void removeSubscription(int i) {
        List list = (List) this._subscriptions.getValue();
        this.subscriptionInfoCache.remove(Integer.valueOf(i));
        MutableStateFlow mutableStateFlow = this._subscriptions;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SubscriptionModel) obj).getSubscriptionId() != i) {
                arrayList.add(obj);
            }
        }
        mutableStateFlow.setValue(arrayList);
    }

    public final void startProcessingCommands() {
        this.mobileDemoCommandJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
        this.wifiDemoCommandJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(null), 7);
    }

    public final void stopProcessingCommands() {
        Job job = this.mobileDemoCommandJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        Job job2 = this.wifiDemoCommandJob;
        if (job2 != null) {
            Job.Key key2 = Job.Key;
            job2.cancel(null);
        }
        this._subscriptions.setValue(CollectionsKt__CollectionsKt.emptyList());
        this.connectionRepoCache.clear();
        this.subscriptionInfoCache.clear();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public MutableStateFlow getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public MutableStateFlow getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public MutableStateFlow getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public MutableStateFlow getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public MutableStateFlow getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }
}
