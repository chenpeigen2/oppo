package com.oplus.systemui.statusbar.pipeline.mobile.data;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.OplusOSTelephonyManager;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.data.repository.DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.settings.SystemSettings;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplus.systemui.statusbar.observer.DualSimStateObserver;
import com.oplus.systemui.statusbar.phone.policy.OplusPolicyObserver;
import com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionRepositoryImpl;
import com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl;
import com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusMobileConnectionsRepositoryImpl implements OplusMobileConnectionsRepository, Dumpable {
    private static final String ACTION_SERVICE_STATE = "android.intent.action.SERVICE_STATE";
    public static final Companion Companion = new Companion();
    private static final String KEY_DATA_CHANNEL_CONTROL_CFG = "force_data_channel_control";
    private static final String OPLUS_SIM_VSIM_TYPE = "OPLUS_SIM_VSIM_TYPE";
    private static final String TAG = "OplusMobileConnectionsRepository";
    private final MutableStateFlow _activeSimCount;
    private final StateFlow activeSimCount;
    private final CoroutineDispatcher bgDispatcher;
    private final Context context;
    private final StateFlow is5GNewCall;
    private final StateFlow isCMCCDataPlan;
    private final StateFlow isDualPsSim;
    private final StateFlow isSatelliteForbid;
    private final MobileInputLogger logger;
    private final MobileConnectionsRepository mobileConnectionsRepo;
    private final TableLogBuffer mobileSummaryLog;
    private final OplusMobileConnectionRepositoryImpl.Factory oplusMobileConnectionRepositoryFactory;
    private final StateFlow priorityCardEffectiveSubId;
    private final StateFlow priorityCardSlotId;
    private final StateFlow simState;
    private final String slotMobile;
    private final TelephonyManager telephonyManager;
    private ConcurrentHashMap<Integer, OplusMobileConnectionRepository> subIdRepositoryCache = new ConcurrentHashMap<>();
    private final ArrayList<String> blockListIcons = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        public final class C09431 implements FlowCollector {
            public /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$1$1$1, reason: invalid class name and collision with other inner class name */
            public final class C09441 implements Predicate {
                public /* synthetic */ List $modelList;
                public /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean z;
                    Integer num = (Integer) ((Map.Entry) obj).getKey();
                    OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = this.this$0;
                    int iIntValue = num.intValue();
                    List list = this.$modelList;
                    oplusMobileConnectionsRepositoryImpl.getClass();
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        if (((SubscriptionModel) it.next()).getSubscriptionId() == iIntValue) {
                            z = true;
                            break;
                        }
                    }
                    return !z;
                }
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                List list = (List) obj;
                OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = this.this$0;
                Set setEntrySet = oplusMobileConnectionsRepositoryImpl.subIdRepositoryCache.entrySet();
                C09441 c09441 = new C09441();
                c09441.this$0 = oplusMobileConnectionsRepositoryImpl;
                c09441.$modelList = list;
                VarHandle.storeStoreFence();
                setEntrySet.removeIf(c09441);
                int activeSimCount = oplusMobileConnectionsRepositoryImpl.readActiveSimCount();
                oplusMobileConnectionsRepositoryImpl._activeSimCount.setValue(Boxing.boxInt(activeSimCount));
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    Log.d("SystemUi--Statusbar", "OplusMobileConnectionsRepository-->".concat("filter " + list + ", activeSimCount=" + activeSimCount + ", " + oplusMobileConnectionsRepositoryImpl.subIdRepositoryCache));
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusMobileConnectionsRepositoryImpl.this.new AnonymousClass1(continuation);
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
                StateFlow subscriptions = OplusMobileConnectionsRepositoryImpl.this.mobileConnectionsRepo.getSubscriptions();
                OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = OplusMobileConnectionsRepositoryImpl.this;
                C09431 c09431 = new C09431();
                c09431.this$0 = oplusMobileConnectionsRepositoryImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (subscriptions.collect(c09431, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$getRepoForSubId$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C22811 implements Function {
        public /* synthetic */ int $subId;
        public /* synthetic */ Flow $subscriptionModel;
        public /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return OplusMobileConnectionsRepositoryImpl.access$createRepositoryForSubId(this.this$0, this.$subId, this.$subscriptionModel);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$is5GNewCall$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C22821 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C22821(Continuation continuation) {
            super(2, continuation);
        }

        public static final boolean invokeSuspend$isNewCall(OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl) {
            boolean z = Settings.System.getIntForUser(oplusMobileConnectionsRepositoryImpl.context.getContentResolver(), OplusMobileConnectionsRepositoryImpl.KEY_DATA_CHANNEL_CONTROL_CFG, 0, -2) == 1;
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusMobileConnectionsRepositoryImpl.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("int5GNewCall: ", z), null, 8);
            return z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C22821 c22821 = OplusMobileConnectionsRepositoryImpl.this.new C22821(continuation);
            c22821.L$0 = obj;
            return c22821;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22821) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final Handler handler = new Handler(Looper.getMainLooper());
                final OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = OplusMobileConnectionsRepositoryImpl.this;
                ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$is5GNewCall$1$newCallObserver$1
                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z, Uri uri) {
                        onChange(z);
                        producerScope.mo11133trySendJP2dKIU(Boolean.valueOf(OplusMobileConnectionsRepositoryImpl.C22821.invokeSuspend$isNewCall(oplusMobileConnectionsRepositoryImpl)));
                    }
                };
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusMobileConnectionsRepositoryImpl.TAG, "isNewCallObserver registerObserver", null, 8);
                ObserverDispatcher.getInstance().registerObserver(Settings.System.getUriFor(OplusMobileConnectionsRepositoryImpl.KEY_DATA_CHANNEL_CONTROL_CFG), contentObserver, -1);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(invokeSuspend$isNewCall(OplusMobileConnectionsRepositoryImpl.this)));
                OplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0 oplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0 = new OplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0(0);
                oplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0.f$0 = contentObserver;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(contentObserver);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, oplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$isDualPsSim$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C22831 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C22831(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C22831 c22831 = OplusMobileConnectionsRepositoryImpl.this.new C22831(continuation);
            c22831.L$0 = obj;
            return c22831;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22831) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1 oplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1 = new OplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1();
                oplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                DualSimStateObserver.Companion companion = DualSimStateObserver.Companion;
                companion.getInstance().register(OplusMobileConnectionsRepositoryImpl.this.context, false);
                companion.getInstance().addListener(oplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1);
                LogUtil.i$default(LogUtil.TAG_STATUSBAR, OplusMobileConnectionsRepositoryImpl.TAG, KeyguardLogger$$ExternalSyntheticOutline0.m(" init:", companion.getInstance().isDualSimOpen()), null, 8);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(companion.getInstance().isDualSimOpen()));
                OplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0 oplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0 = new OplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0(i2);
                oplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0.f$0 = oplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(oplusMobileConnectionsRepositoryImpl$isDualPsSim$1$listener$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, oplusMobileConnectionsRepositoryImpl$is5GNewCall$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C22841 extends SuspendLambda implements Function2 {
        final /* synthetic */ OplusPolicyObserver $oplusPolicyObserver;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ OplusMobileConnectionsRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C22841(OplusPolicyObserver oplusPolicyObserver, OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$oplusPolicyObserver = oplusPolicyObserver;
            this.this$0 = oplusMobileConnectionsRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C22841 c22841 = new C22841(this.$oplusPolicyObserver, this.this$0, continuation);
            c22841.L$0 = obj;
            return c22841;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22841) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl = this.this$0;
                OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1 oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1 = new OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1();
                oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1.this$0 = oplusMobileConnectionsRepositoryImpl;
                oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                this.$oplusPolicyObserver.addCallback(oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1);
                producerScope.mo11133trySendJP2dKIU(Boxing.boxBoolean(this.$oplusPolicyObserver.getBlockList().contains(this.this$0.slotMobile)));
                OplusPolicyObserver oplusPolicyObserver = this.$oplusPolicyObserver;
                OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0 oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0 = new OplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0(0);
                oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0.f$0 = oplusPolicyObserver;
                oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0.f$1 = oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$callback$1);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, oplusMobileConnectionsRepositoryImpl$isSatelliteForbid$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public OplusMobileConnectionsRepositoryImpl(Context context, CoroutineScope coroutineScope, BroadcastDispatcher broadcastDispatcher, CoroutineDispatcher coroutineDispatcher, OplusMobileConnectionRepositoryImpl.Factory factory, MobileConnectionsRepository mobileConnectionsRepository, TelephonyManager telephonyManager, OplusPolicyObserver oplusPolicyObserver, MobileInputLogger mobileInputLogger, TableLogBuffer tableLogBuffer, SystemSettings systemSettings, SelectedUserInteractor selectedUserInteractor, DumpManager dumpManager) {
        StateFlow stateFlowStateIn;
        this.context = context;
        this.bgDispatcher = coroutineDispatcher;
        this.oplusMobileConnectionRepositoryFactory = factory;
        this.mobileConnectionsRepo = mobileConnectionsRepository;
        this.telephonyManager = telephonyManager;
        this.logger = mobileInputLogger;
        this.mobileSummaryLog = tableLogBuffer;
        this.slotMobile = context.getString(17042152);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Integer.valueOf(readActiveSimCount()));
        this._activeSimCount = MutableStateFlow;
        this.activeSimCount = MutableStateFlow;
        dumpManager.registerDumpable(this);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(null), 3);
        factory.initImsListener();
        Flow flowM11148catch = FlowKt.m11148catch(FlowConflatedKt.conflatedCallbackFlow(new OplusMobileConnectionsRepositoryImpl$simState$1(this, broadcastDispatcher, null)), new OplusMobileConnectionsRepositoryImpl$simState$2(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.simState = FlowKt.stateIn(flowM11148catch, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), SimStateModel.Companion.create(resolveSlotCount()));
        FeatureOption.INSTANCE.getClass();
        if (FeatureOption.isDualSimConcurrently()) {
            stateFlowStateIn = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new C22831(null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(DualSimStateObserver.Companion.getInstance().isDualSimOpen()));
        } else {
            LogUtil.i$default(LogUtil.TAG_STATUSBAR, TAG, "isDualSimConcurrently not support", null, 8);
            stateFlowStateIn = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        }
        this.isDualPsSim = stateFlowStateIn;
        this.priorityCardSlotId = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new OplusMobileConnectionsRepositoryImpl$priorityCardSlotId$1(this, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        this.priorityCardEffectiveSubId = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.combine(getPriorityCardSlotId(), getActiveSimCount(), mobileConnectionsRepository.getSubscriptions(), new OplusMobileConnectionsRepositoryImpl$priorityCardEffectiveSubId$1(this, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new C22841(oplusPolicyObserver, this, null)));
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isSatelliteForbid = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        this.is5GNewCall = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowConflatedKt.conflatedCallbackFlow(new C22821(null))), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.isCMCCDataPlan = FlowKt.stateIn(FlowKt.transformLatest(selectedUserInteractor.getSelectedUser(), new OplusMobileConnectionsRepositoryImpl$special$$inlined$flatMapLatest$1(null, systemSettings)), systemSettings.getSettingsScope(), SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    public static final OplusMobileConnectionRepositoryImpl access$createRepositoryForSubId(OplusMobileConnectionsRepositoryImpl oplusMobileConnectionsRepositoryImpl, int i, Flow flow) {
        return oplusMobileConnectionsRepositoryImpl.oplusMobileConnectionRepositoryFactory.build(i, flow);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("simState(slotCount=" + ((SimStateModel) getSimState().getValue()).getSlotCount() + "): " + getSimState().getValue());
        Object value = getPriorityCardSlotId().getValue();
        StringBuilder sb = new StringBuilder("priorityCardSlotId: ");
        sb.append(value);
        printWriter.println(sb.toString());
        printWriter.println("activeSimCount: " + getActiveSimCount().getValue());
        DeviceEntryFaceAuthRepositoryImpl$$ExternalSyntheticOutline0.m("priorityCardEffectiveSubId: ", getPriorityCardEffectiveSubId().getValue(), printWriter);
        printWriter.println("subIdRepositoryCache: " + this.subIdRepositoryCache);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow getActiveSimCount() {
        return this.activeSimCount;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow getPriorityCardEffectiveSubId() {
        return this.priorityCardEffectiveSubId;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow getPriorityCardSlotId() {
        return this.priorityCardSlotId;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public OplusMobileConnectionRepository getRepoForSubId(int i, Flow flow) {
        ConcurrentHashMap<Integer, OplusMobileConnectionRepository> concurrentHashMap = this.subIdRepositoryCache;
        Integer numValueOf = Integer.valueOf(i);
        C22811 c22811 = new C22811();
        c22811.this$0 = this;
        c22811.$subId = i;
        c22811.$subscriptionModel = flow;
        VarHandle.storeStoreFence();
        return concurrentHashMap.computeIfAbsent(numValueOf, c22811);
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow getSimState() {
        return this.simState;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow is5GNewCall() {
        return this.is5GNewCall;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow isCMCCDataPlan() {
        return this.isCMCCDataPlan;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow isDualPsSim() {
        return this.isDualPsSim;
    }

    @Override // com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepository
    public StateFlow isSatelliteForbid() {
        return this.isSatelliteForbid;
    }

    public final int readActiveSimCount() {
        return SubscriptionManager.from(this.context).getActiveSubscriptionInfoCount();
    }

    public final int resolveSlotCount() {
        int simCount = this.telephonyManager.getSimCount();
        if (simCount < 2) {
            return 2;
        }
        return simCount;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateSimState(com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            if (r6 < 0) goto L18
            if (r6 < 0) goto Le
            int r2 = r5.getSlotCount()
            if (r6 >= r2) goto L11
            r2 = r0
            goto L12
        Le:
            r5.getClass()
        L11:
            r2 = r1
        L12:
            if (r2 == 0) goto L18
            r4.updateSlotInsertedAndForbidden(r5, r6)
            return
        L18:
            int r6 = r5.getSlotCount()
        L1c:
            if (r1 >= r6) goto L3e
            r4.updateSlotInsertedAndForbidden(r5, r1)
            android.telephony.TelephonyManager r2 = r4.telephonyManager
            int r2 = r2.getSimState(r1)
            r3 = 5
            if (r2 == r3) goto L2f
            r3 = 10
            if (r2 == r3) goto L2f
            goto L3b
        L2f:
            boolean[] r2 = r5.getSimLoaded()
            r2[r1] = r0
            boolean[] r2 = r5.getSimStateIMSI()
            r2[r1] = r0
        L3b:
            int r1 = r1 + 1
            goto L1c
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.statusbar.pipeline.mobile.data.OplusMobileConnectionsRepositoryImpl.updateSimState(com.oplus.systemui.statusbar.pipeline.mobile.data.model.SimStateModel, int):void");
    }

    public final void updateSlotInsertedAndForbidden(SimStateModel simStateModel, int i) {
        boolean z;
        simStateModel.getSimInserted()[i] = OplusOSTelephonyManager.getDefault(this.context).hasIccCardGemini(i);
        boolean[] simForbidden = simStateModel.getSimForbidden();
        try {
            z = !OplusOSTelephonyManager.getDefault(this.context).oplusIsQcomSubActive(i);
        } catch (Exception e) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_STATUSBAR, "NetworkServiceProxy", "Exception = " + e.getMessage());
            }
            z = false;
        }
        simForbidden[i] = z;
    }
}
