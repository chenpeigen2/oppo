package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.AirplaneModeRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxy;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class MobileConnectionsRepositoryImpl implements MobileConnectionsRepository, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String LOGGING_PREFIX = "Repo";
    private final StateFlow activeMobileDataRepository;
    private final StateFlow activeMobileDataSubscriptionId;

    @SuppressLint({"MissingPermission"})
    private final Flow activeSubChangedInGroupEvent;
    private final CoroutineDispatcher bgDispatcher;
    private final Flow carrierConfigChangedEvent;
    private final StateFlow carrierMergedSubId;
    private final Context context;
    private final StateFlow defaultConnectionIsValidated;
    private final StateFlow defaultDataSubId;
    private final StateFlow defaultDataSubRatConfig;
    private final Flow defaultMobileIconGroup;
    private final Flow defaultMobileIconMapping;
    private final NetworkNameModel.Default defaultNetworkName;
    private final DumpManager dumpManager;
    private final FullMobileConnectionRepository.Factory fullMobileRepoFactory;
    private final StateFlow hasCarrierMergedConnection;
    private final Flow isAnySimSecure;
    private final StateFlow isDeviceEmergencyCallCapable;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final MobileInputLogger logger;
    private final CoroutineDispatcher mainDispatcher;
    private final StateFlow mobileCellularSubId;
    private final StateFlow mobileIsDefault;
    private final Flow mobileSubscriptionsChangeEvent;
    private final String networkNameSeparator;
    private final CoroutineScope scope;
    private final Flow serviceStateChangedEvent;
    private ConcurrentHashMap<Integer, WeakReference<FullMobileConnectionRepository>> subIdRepositoryCache = new ConcurrentHashMap<>();
    private final SubscriptionManager subscriptionManager;
    private final SubscriptionManagerProxy subscriptionManagerProxy;
    private final StateFlow subscriptions;
    private final TableLogBuffer tableLogger;
    private final TelephonyManager telephonyManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isAnySimSecure$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = MobileConnectionsRepositoryImpl.this.new AnonymousClass1(continuation);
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
                MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl = MobileConnectionsRepositoryImpl.this;
                MobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1 mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1 = new MobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1();
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1.this$0 = mobileConnectionsRepositoryImpl;
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                mobileConnectionsRepositoryImpl.keyguardUpdateMonitor.registerCallback(mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(false));
                MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl2 = MobileConnectionsRepositoryImpl.this;
                MobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0(0);
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionsRepositoryImpl2;
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0.f$1 = mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isDeviceEmergencyCallCapable$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16561 extends SuspendLambda implements Function2 {
        int label;

        public C16561(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileConnectionsRepositoryImpl.this.new C16561(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16561) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            if (!MobileConnectionsRepositoryImpl.this.context.getPackageManager().hasSystemFeature("android.hardware.telephony.radio.access")) {
                return Boxing.boxBoolean(false);
            }
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, MobileConnectionsRepositoryImpl.this.telephonyManager.getActiveModemCount());
            MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl = MobileConnectionsRepositoryImpl.this;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(mobileConnectionsRepositoryImpl.telephonyManager.getServiceStateForSlot(((IntIterator) it).nextInt()));
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj2 = arrayList.get(i);
                    i++;
                    ServiceState serviceState = (ServiceState) obj2;
                    if (serviceState != null && serviceState.isEmergencyOnly()) {
                        z = true;
                        break;
                    }
                }
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes7.dex */
    final class C16571 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C16571(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileConnectionsRepositoryImpl.this.isInEcmMode(this);
        }
    }

    public MobileConnectionsRepositoryImpl(ConnectivityRepository connectivityRepository, SubscriptionManager subscriptionManager, SubscriptionManagerProxy subscriptionManagerProxy, TelephonyManager telephonyManager, MobileInputLogger mobileInputLogger, TableLogBuffer tableLogBuffer, MobileMappingsProxy mobileMappingsProxy, BroadcastDispatcher broadcastDispatcher, Context context, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher2, AirplaneModeRepository airplaneModeRepository, WifiRepository wifiRepository, FullMobileConnectionRepository.Factory factory, KeyguardUpdateMonitor keyguardUpdateMonitor, DumpManager dumpManager) {
        this.subscriptionManager = subscriptionManager;
        this.subscriptionManagerProxy = subscriptionManagerProxy;
        this.telephonyManager = telephonyManager;
        this.logger = mobileInputLogger;
        this.tableLogger = tableLogBuffer;
        this.context = context;
        this.bgDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher2;
        this.fullMobileRepoFactory = factory;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.dumpManager = dumpManager;
        this.defaultNetworkName = new NetworkNameModel.Default(context.getString(R.string.mobile_provisioning_apn));
        this.networkNameSeparator = context.getString(com.android.systemui.R.string.status_bar_network_name_separator);
        dumpManager.registerNormalDumpable("MobileConnectionsRepository", this);
        Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(wifiRepository.getWifiNetwork(), connectivityRepository.getDefaultConnections(), airplaneModeRepository.isAirplaneMode(), new MobileConnectionsRepositoryImpl$carrierMergedSubId$1(4, null))), tableLogBuffer, LOGGING_PREFIX, "carrierMergedSubId", (Integer) null);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowLogDiffsForTable, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.carrierMergedSubId = stateFlowStateIn;
        Flow flowFlowOn = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryImpl$mobileSubscriptionsChangeEvent$1(this, null)), coroutineDispatcher);
        this.mobileSubscriptionsChangeEvent = flowFlowOn;
        final int i = 0;
        Flow flowOnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.SERVICE_STATE"), (UserHandle) null, 0, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Intent intent = (Intent) obj;
                switch (i) {
                    case 0:
                        intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                        return Unit.INSTANCE;
                    default:
                        int intExtra = intent.getIntExtra("subscription", -1);
                        if (intExtra == -1) {
                            return null;
                        }
                        return Integer.valueOf(intExtra);
                }
            }
        }, 14), new MobileConnectionsRepositoryImpl$serviceStateChangedEvent$2(2, null));
        this.serviceStateChangedEvent = flowOnStart;
        Flow flowLogDiffsForTable2 = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.mapLatest(flowOnStart, new C16561(null)), coroutineDispatcher)), tableLogBuffer, LOGGING_PREFIX, "deviceEmergencyOnly", false);
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isDeviceEmergencyCallCapable = FlowKt.stateIn(flowLogDiffsForTable2, coroutineScope, eagerly, bool);
        this.subscriptions = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.onEach(FlowKt.mapLatest(FlowKt.merge(flowFlowOn, stateFlowStateIn), new MobileConnectionsRepositoryImpl$subscriptions$1(this, null)), new MobileConnectionsRepositoryImpl$subscriptions$2(this, null))), tableLogBuffer, LOGGING_PREFIX, "subscriptions", CollectionsKt__CollectionsKt.emptyList()), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), CollectionsKt__CollectionsKt.emptyList());
        this.activeMobileDataSubscriptionId = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryImpl$activeMobileDataSubscriptionId$1(this, null)), coroutineDispatcher)), tableLogBuffer, LOGGING_PREFIX, "activeSubId", (Integer) null), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        StateFlow activeMobileDataSubscriptionId = getActiveMobileDataSubscriptionId();
        MobileConnectionsRepositoryImpl$special$$inlined$map$1 mobileConnectionsRepositoryImpl$special$$inlined$map$1 = new MobileConnectionsRepositoryImpl$special$$inlined$map$1(0);
        mobileConnectionsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = activeMobileDataSubscriptionId;
        mobileConnectionsRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeMobileDataRepository = FlowKt.stateIn(mobileConnectionsRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        final int i2 = 1;
        this.defaultDataSubId = FlowKt.stateIn(FlowKt.onStart(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED"), (UserHandle) null, 0, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Intent intent = (Intent) obj;
                switch (i2) {
                    case 0:
                        intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                        return Unit.INSTANCE;
                    default:
                        int intExtra = intent.getIntExtra("subscription", -1);
                        if (intExtra == -1) {
                            return null;
                        }
                        return Integer.valueOf(intExtra);
                }
            }
        }, 14)), tableLogBuffer, LOGGING_PREFIX, "defaultSubId", (Integer) null), new MobileConnectionsRepositoryImpl$defaultDataSubId$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        Flow flowOnEach = FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.telephony.action.CARRIER_CONFIG_CHANGED"), (UserHandle) null, 0, (String) null, 14), new MobileConnectionsRepositoryImpl$carrierConfigChangedEvent$1(this, null));
        this.carrierConfigChangedEvent = flowOnEach;
        this.defaultDataSubRatConfig = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.mapLatest(FlowKt.onStart(FlowKt.merge(getDefaultDataSubId(), flowOnEach), new MobileConnectionsRepositoryImpl$defaultDataSubRatConfig$1(2, null)), new MobileConnectionsRepositoryImpl$defaultDataSubRatConfig$2(this, null))), new MobileConnectionsRepositoryImpl$defaultDataSubRatConfig$3(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        StateFlow defaultDataSubRatConfig = getDefaultDataSubRatConfig();
        MobileConnectionsRepositoryImpl$special$$inlined$map$2 mobileConnectionsRepositoryImpl$special$$inlined$map$2 = new MobileConnectionsRepositoryImpl$special$$inlined$map$2(4);
        mobileConnectionsRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = defaultDataSubRatConfig;
        VarHandle.storeStoreFence();
        this.defaultMobileIconMapping = FlowKt.onEach(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$2), new MobileConnectionsRepositoryImpl$defaultMobileIconMapping$2(this, null));
        StateFlow defaultDataSubRatConfig2 = getDefaultDataSubRatConfig();
        MobileConnectionsRepositoryImpl$special$$inlined$map$1 mobileConnectionsRepositoryImpl$special$$inlined$map$12 = new MobileConnectionsRepositoryImpl$special$$inlined$map$1(i2);
        mobileConnectionsRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = defaultDataSubRatConfig2;
        mobileConnectionsRepositoryImpl$special$$inlined$map$12.this$0 = mobileMappingsProxy;
        VarHandle.storeStoreFence();
        this.defaultMobileIconGroup = FlowKt.onEach(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$12), new MobileConnectionsRepositoryImpl$defaultMobileIconGroup$2(this, null));
        this.isAnySimSecure = FlowKt.distinctUntilChanged(DiffableExtensionsKt.logDiffsForTable(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), coroutineDispatcher2), tableLogBuffer, LOGGING_PREFIX, "isAnySimSecure", false));
        StateFlow defaultConnections = connectivityRepository.getDefaultConnections();
        MobileConnectionsRepositoryImpl$special$$inlined$map$2 mobileConnectionsRepositoryImpl$special$$inlined$map$22 = new MobileConnectionsRepositoryImpl$special$$inlined$map$2(0);
        mobileConnectionsRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = defaultConnections;
        VarHandle.storeStoreFence();
        this.mobileIsDefault = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$22), tableLogBuffer, LOGGING_PREFIX, "mobileIsDefault", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        StateFlow defaultConnections2 = connectivityRepository.getDefaultConnections();
        MobileConnectionsRepositoryImpl$special$$inlined$map$2 mobileConnectionsRepositoryImpl$special$$inlined$map$23 = new MobileConnectionsRepositoryImpl$special$$inlined$map$2(i2);
        mobileConnectionsRepositoryImpl$special$$inlined$map$23.$this_unsafeTransform$inlined = defaultConnections2;
        VarHandle.storeStoreFence();
        this.mobileCellularSubId = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$23), tableLogBuffer, LOGGING_PREFIX, "mobileCellularSubId", -1), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), -1);
        MobileConnectionsRepositoryImpl$special$$inlined$map$2 mobileConnectionsRepositoryImpl$special$$inlined$map$24 = new MobileConnectionsRepositoryImpl$special$$inlined$map$2(2);
        mobileConnectionsRepositoryImpl$special$$inlined$map$24.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.hasCarrierMergedConnection = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$24), tableLogBuffer, LOGGING_PREFIX, "hasCarrierMergedConnection", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        StateFlow defaultConnections3 = connectivityRepository.getDefaultConnections();
        MobileConnectionsRepositoryImpl$special$$inlined$map$2 mobileConnectionsRepositoryImpl$special$$inlined$map$25 = new MobileConnectionsRepositoryImpl$special$$inlined$map$2(3);
        mobileConnectionsRepositoryImpl$special$$inlined$map$25.$this_unsafeTransform$inlined = defaultConnections3;
        VarHandle.storeStoreFence();
        this.defaultConnectionIsValidated = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$25), tableLogBuffer, "", "defaultConnectionIsValidated", false), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(getActiveMobileDataSubscriptionId());
        MobileConnectionsRepositoryImpl$special$$inlined$map$1 mobileConnectionsRepositoryImpl$special$$inlined$map$13 = new MobileConnectionsRepositoryImpl$special$$inlined$map$1(2);
        mobileConnectionsRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = flowPairwise;
        mobileConnectionsRepositoryImpl$special$$inlined$map$13.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeSubChangedInGroupEvent = FlowKt.flowOn(mobileConnectionsRepositoryImpl$special$$inlined$map$13, coroutineDispatcher);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$fetchSubscriptionsList(com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.bgDispatcher
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$2 r2 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$2
            r2.<init>(r5, r3)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.access$fetchSubscriptionsList(com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final void access$updateRepos(MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl) {
        for (Map.Entry<Integer, WeakReference<FullMobileConnectionRepository>> entry : mobileConnectionsRepositoryImpl.subIdRepositoryCache.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            FullMobileConnectionRepository fullMobileConnectionRepository = entry.getValue().get();
            if (fullMobileConnectionRepository != null) {
                Integer num = (Integer) mobileConnectionsRepositoryImpl.carrierMergedSubId.getValue();
                fullMobileConnectionRepository.setIsCarrierMerged(num != null && iIntValue == num.intValue());
            }
        }
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, " ");
        indentingPrintWriter.println("Connection cache:");
        indentingPrintWriter.increaseIndent();
        Iterator<T> it = this.subIdRepositoryCache.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getClass();
            indentingPrintWriter.println(((Integer) entry.getKey()) + IssueRecordingState.TAG_TITLE_DELIMITER + ((WeakReference) entry.getValue()).get());
        }
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println("Connections (" + this.subIdRepositoryCache.size() + " total):");
        indentingPrintWriter.increaseIndent();
        Iterator<T> it2 = this.subIdRepositoryCache.values().iterator();
        while (it2.hasNext()) {
            FullMobileConnectionRepository fullMobileConnectionRepository = (FullMobileConnectionRepository) ((WeakReference) it2.next()).get();
            if (fullMobileConnectionRepository != null) {
                fullMobileConnectionRepository.dump(indentingPrintWriter);
            }
        }
        indentingPrintWriter.decreaseIndent();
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

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public boolean getIsAnySimSecure() {
        return this.keyguardUpdateMonitor.isSimPinSecure();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getMobileCellularSubId() {
        return this.mobileCellularSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    public final synchronized FullMobileConnectionRepository getOrCreateRepoForSubId(int i) {
        FullMobileConnectionRepository fullMobileConnectionRepositoryBuild;
        synchronized (this.subIdRepositoryCache) {
            try {
                WeakReference<FullMobileConnectionRepository> weakReference = this.subIdRepositoryCache.get(Integer.valueOf(i));
                if (weakReference == null || (fullMobileConnectionRepositoryBuild = weakReference.get()) == null) {
                    FullMobileConnectionRepository.Factory factory = this.fullMobileRepoFactory;
                    Integer num = (Integer) this.carrierMergedSubId.getValue();
                    boolean z = num != null && i == num.intValue();
                    StateFlow subscriptions = getSubscriptions();
                    MobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1 mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1 = new MobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1();
                    mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1.$this_unsafeTransform$inlined = subscriptions;
                    mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1.$subId$inlined = i;
                    VarHandle.storeStoreFence();
                    fullMobileConnectionRepositoryBuild = factory.build(i, z, mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1, this.defaultNetworkName, this.networkNameSeparator);
                    this.subIdRepositoryCache.put(Integer.valueOf(i), new WeakReference<>(fullMobileConnectionRepositoryBuild));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fullMobileConnectionRepositoryBuild;
    }

    public final ConcurrentHashMap<Integer, WeakReference<FullMobileConnectionRepository>> getSubIdRepoCache() {
        return this.subIdRepositoryCache;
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

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00bf, code lost:
    
        if (((java.lang.Boolean) r13).booleanValue() == false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00b6 -> B:29:0x00b9). Please report as a decompilation issue!!! */
    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object isInEcmMode(kotlin.coroutines.Continuation r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.C16571
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.C16571) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3f
            int r2 = r0.I$1
            int r5 = r0.I$0
            java.lang.Object r6 = r0.L$4
            com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r6 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r6
            java.lang.Object r6 = r0.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r8 = r0.L$0
            java.util.List r8 = (java.util.List) r8
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lb9
        L3f:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
            r12 = 0
            return r12
        L46:
            kotlin.ResultKt.throwOnFailure(r13)
            android.telephony.TelephonyManager r13 = r12.telephonyManager
            boolean r13 = r13.getEmergencyCallbackMode()
            if (r13 == 0) goto L56
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r12
        L56:
            kotlinx.coroutines.flow.StateFlow r13 = r12.getSubscriptions()
            java.lang.Object r13 = r13.getValue()
            java.util.List r13 = (java.util.List) r13
            r2 = r13
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            boolean r5 = r2 instanceof java.util.Collection
            if (r5 == 0) goto L72
            r5 = r2
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L72
        L70:
            r3 = r4
            goto Lc1
        L72:
            java.util.Iterator r5 = r2.iterator()
            r8 = r13
            r7 = r2
            r2 = r4
            r6 = r5
            r5 = r2
        L7b:
            boolean r13 = r6.hasNext()
            if (r13 == 0) goto L70
            java.lang.Object r13 = r6.next()
            r9 = r13
            com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r9 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r9
            int r10 = r9.getSubscriptionId()
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepository r10 = r12.getOrCreateRepoForSubId(r10)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r11
            r0.L$2 = r6
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$3 = r13
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$4 = r13
            r0.I$0 = r5
            r0.I$1 = r2
            r0.I$2 = r4
            r0.label = r3
            java.lang.Object r13 = r10.isInEcmMode(r0)
            if (r13 != r1) goto Lb9
            return r1
        Lb9:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L7b
        Lc1:
            java.lang.Boolean r12 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.isInEcmMode(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public StateFlow getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public FullMobileConnectionRepository getRepoForSubId(int i) {
        return getOrCreateRepoForSubId(i);
    }
}
