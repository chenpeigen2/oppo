package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.UserHandle;
import android.telephony.OplusOSTelephonyManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.flags.FeatureFlagsClassic;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.CarrierConfigRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CallbackEvent;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxy;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MobileConnectionRepositoryImpl implements MobileConnectionRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "MobileConnectionRepositoryImpl";
    private final StateFlow allowNetworkSliceIndicator;
    private final CoroutineDispatcher bgDispatcher;
    private final StateFlow callbackEvents;
    private final StateFlow carrierId;
    private final StateFlow carrierName;
    private final StateFlow carrierNetworkChangeActive;
    private final StateFlow cdmaLevel;
    private final StateFlow cdmaRoaming;
    private final Context context;
    private final StateFlow dataActivityDirection;
    private final StateFlow dataConnectionState;
    private final StateFlow dataEnabled;
    private final StateFlow displayInfoNetworkType;

    @SuppressLint({"MissingPermission"})
    private final StateFlow hasPrioritizedNetworkCapabilities;
    private final StateFlow inflateSignalStrength;
    private final StateFlow isAllowedDuringAirplaneMode;
    private final StateFlow isEmergencyOnly;
    private final StateFlow isGsm;
    private final StateFlow isInService;
    private final StateFlow isNonTerrestrial;
    private final StateFlow isRoaming;
    private final StateFlow isSoftSimCard;
    private final MobileMappingsProxy mobileMappingsProxy;

    @SuppressLint({"RegisterReceiverViaContext"})
    private final StateFlow networkName;
    public final NetworkRequest networkSliceRequest;
    private final StateFlow numberOfLevels;
    private final StateFlow operatorAlphaShort;
    private final StateFlow primaryLevel;
    private final StateFlow resolvedNetworkType;
    private final StateFlow s5GCellCount;
    private final StateFlow satelliteLevel;
    public final int subId;
    private final TableLogBuffer tableLogBuffer;
    private final TelephonyManager telephonyManager;
    private final Flow telephonyPollingEvent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        private final CoroutineDispatcher bgDispatcher;
        private final BroadcastDispatcher broadcastDispatcher;
        private final CarrierConfigRepository carrierConfigRepository;
        private final ConnectivityManager connectivityManager;
        private final Context context;
        private final FeatureFlagsClassic flags;
        private final MobileInputLogger logger;
        private final MobileMappingsProxy mobileMappingsProxy;
        private final CoroutineScope scope;
        private final TelephonyManager telephonyManager;

        public Factory(Context context, BroadcastDispatcher broadcastDispatcher, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, MobileInputLogger mobileInputLogger, CarrierConfigRepository carrierConfigRepository, MobileMappingsProxy mobileMappingsProxy, FeatureFlagsClassic featureFlagsClassic, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
            this.context = context;
            this.broadcastDispatcher = broadcastDispatcher;
            this.connectivityManager = connectivityManager;
            this.telephonyManager = telephonyManager;
            this.logger = mobileInputLogger;
            this.carrierConfigRepository = carrierConfigRepository;
            this.mobileMappingsProxy = mobileMappingsProxy;
            this.flags = featureFlagsClassic;
            this.bgDispatcher = coroutineDispatcher;
            this.scope = coroutineScope;
        }

        public final MobileConnectionRepository build(int i, TableLogBuffer tableLogBuffer, Flow flow, NetworkNameModel networkNameModel, String str) {
            return new MobileConnectionRepositoryImpl(i, this.context, flow, networkNameModel, str, this.connectivityManager, this.telephonyManager.createForSubscriptionId(i), this.carrierConfigRepository.getOrCreateConfigForSubId(Integer.valueOf(i)), this.broadcastDispatcher, this.mobileMappingsProxy, this.bgDispatcher, this.logger, tableLogBuffer, this.flags, this.scope);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$isInEcmMode$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileConnectionRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(MobileConnectionRepositoryImpl.this.telephonyManager.getEmergencyCallbackMode());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$isInService$2, reason: invalid class name and case insensitive filesystem */
    final class C16542 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C16542 c16542 = new C16542(3, (Continuation) obj3);
            c16542.L$0 = (CallbackEvent.OnServiceStateChanged) obj;
            c16542.L$1 = (SubscriptionModel) obj2;
            return c16542.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CallbackEvent.OnServiceStateChanged onServiceStateChanged = (CallbackEvent.OnServiceStateChanged) this.L$0;
            SubscriptionModel subscriptionModel = (SubscriptionModel) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (subscriptionModel != null) {
                OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().onServiceStateChanged(subscriptionModel.getPhoneId(), onServiceStateChanged.getServiceState());
            }
            return Boxing.boxBoolean(Utils.isInService(onServiceStateChanged.getServiceState()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl$isSoftSimCard$2, reason: invalid class name and case insensitive filesystem */
    final class C16552 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        int label;

        public C16552(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C16552 c16552 = MobileConnectionRepositoryImpl.this.new C16552((Continuation) obj3);
            c16552.L$0 = (SubscriptionModel) obj2;
            return c16552.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SubscriptionModel subscriptionModel = (SubscriptionModel) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            if (subscriptionModel != null) {
                MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl = MobileConnectionRepositoryImpl.this;
                Context context = mobileConnectionRepositoryImpl.context;
                int phoneId = subscriptionModel.getPhoneId();
                if (context != null) {
                    try {
                        if (phoneId == OplusOSTelephonyManager.getDefault(context).oplusGetSoftSimCardSlotId()) {
                            z = true;
                        }
                    } catch (Exception e) {
                        if (LogUtil.getNormalDebug()) {
                            LogUtil.d(LogUtil.TAG_STATUSBAR, "NetworkServiceProxy", "Exception: " + e.getMessage());
                        }
                    }
                }
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                    MobileInputLogger$$ExternalSyntheticOutline0.m(subscriptionModel.getPhoneId(), "MobileConnectionRepositoryImpl-->", "SystemUi--Statusbar", KeyguardLogger$$ExternalSyntheticOutline0.m("subId:", mobileConnectionRepositoryImpl.getSubId(), " isSoftSimCard:", " slotId:", z));
                }
            }
            return Boxing.boxBoolean(z);
        }
    }

    /* renamed from: $r8$lambda$LYJzB_HpDiTGfMQK-K0v4eerXEs, reason: not valid java name */
    public static boolean m6803$r8$lambda$LYJzB_HpDiTGfMQKK0v4eerXEs(MobileConnectionRepositoryImpl mobileConnectionRepositoryImpl, boolean z) {
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
                Log.d("SystemUi--Statusbar", "MobileConnectionRepositoryImpl-->".concat("cdmaRoaming subId:" + mobileConnectionRepositoryImpl.getSubId() + ", isGsm:" + z));
            }
            if (z) {
                return false;
            }
            return OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().isRoamingEx(mobileConnectionRepositoryImpl.telephonyManager, mobileConnectionRepositoryImpl.getSubId());
        } catch (UnsupportedOperationException unused) {
            return false;
        }
    }

    public MobileConnectionRepositoryImpl(int i, Context context, Flow flow, NetworkNameModel networkNameModel, String str, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, SystemUiCarrierConfig systemUiCarrierConfig, BroadcastDispatcher broadcastDispatcher, MobileMappingsProxy mobileMappingsProxy, CoroutineDispatcher coroutineDispatcher, MobileInputLogger mobileInputLogger, TableLogBuffer tableLogBuffer, FeatureFlagsClassic featureFlagsClassic, CoroutineScope coroutineScope) {
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$1;
        int i2 = 0;
        this.subId = i;
        this.context = context;
        this.telephonyManager = telephonyManager;
        this.mobileMappingsProxy = mobileMappingsProxy;
        this.bgDispatcher = coroutineDispatcher;
        this.tableLogBuffer = tableLogBuffer;
        if (telephonyManager.getSubscriptionId() != getSubId()) {
            Path$$ExternalSyntheticBUOutline0.m$1(MutableVectorKt$$ExternalSyntheticOutline0.m("MobileRepo: TelephonyManager should be created with subId(", getSubId(), telephonyManager.getSubscriptionId(), "). Found ", " instead."));
            throw null;
        }
        TelephonyCallbackState telephonyCallbackState = new TelephonyCallbackState();
        Flow flowScan = FlowKt.scan(FlowKt.flowOn(FlowKt.callbackFlow(new MobileConnectionRepositoryImpl$callbackEvents$1$1(this, mobileInputLogger, null)), coroutineDispatcher), telephonyCallbackState, new MobileConnectionRepositoryImpl$callbackEvents$1$2(3, null));
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowScan, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), telephonyCallbackState);
        this.callbackEvents = stateFlowStateIn;
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$13 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(11);
        mobileConnectionRepositoryImpl$special$$inlined$map$13.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$12 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(i2);
        mobileConnectionRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$13;
        VarHandle.storeStoreFence();
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isEmergencyOnly = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$12, coroutineScope, sharingStartedWhileSubscribed$default, bool);
        int i3 = 6;
        int i4 = 5;
        int i5 = 12;
        if (featureFlagsClassic.isEnabled(Flags.INSTANCE.getROAMING_INDICATOR_VIA_DISPLAY_INFO())) {
            MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$132 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(i5);
            mobileConnectionRepositoryImpl$special$$inlined$map$132.$this_unsafeTransform$inlined = stateFlowStateIn;
            VarHandle.storeStoreFence();
            mobileConnectionRepositoryImpl$special$$inlined$map$1 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(i4);
            mobileConnectionRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$132;
            VarHandle.storeStoreFence();
        } else {
            MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$133 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(13);
            mobileConnectionRepositoryImpl$special$$inlined$map$133.$this_unsafeTransform$inlined = stateFlowStateIn;
            VarHandle.storeStoreFence();
            mobileConnectionRepositoryImpl$special$$inlined$map$1 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(i3);
            mobileConnectionRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$133;
            VarHandle.storeStoreFence();
        }
        this.isRoaming = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$134 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(14);
        mobileConnectionRepositoryImpl$special$$inlined$map$134.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$14 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(7);
        mobileConnectionRepositoryImpl$special$$inlined$map$14.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$134;
        VarHandle.storeStoreFence();
        this.operatorAlphaShort = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$14, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), null);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$135 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(15);
        mobileConnectionRepositoryImpl$special$$inlined$map$135.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isInService = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepositoryImpl$special$$inlined$map$135, flow, new C16542(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$136 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(16);
        mobileConnectionRepositoryImpl$special$$inlined$map$136.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$15 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(8);
        mobileConnectionRepositoryImpl$special$$inlined$map$15.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$136;
        VarHandle.storeStoreFence();
        this.isNonTerrestrial = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$15, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$137 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(17);
        mobileConnectionRepositoryImpl$special$$inlined$map$137.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$16 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(9);
        mobileConnectionRepositoryImpl$special$$inlined$map$16.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$137;
        VarHandle.storeStoreFence();
        this.isGsm = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$16, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$138 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(18);
        mobileConnectionRepositoryImpl$special$$inlined$map$138.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$17 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(10);
        mobileConnectionRepositoryImpl$special$$inlined$map$17.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$138;
        VarHandle.storeStoreFence();
        this.cdmaLevel = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$17, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$139 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(19);
        mobileConnectionRepositoryImpl$special$$inlined$map$139.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1310 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(2);
        mobileConnectionRepositoryImpl$special$$inlined$map$1310.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.primaryLevel = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepositoryImpl$special$$inlined$map$139, mobileConnectionRepositoryImpl$special$$inlined$map$1310, flow, new MobileConnectionRepositoryImpl$primaryLevel$3(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1311 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(3);
        mobileConnectionRepositoryImpl$special$$inlined$map$1311.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$18 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(11);
        mobileConnectionRepositoryImpl$special$$inlined$map$18.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$1311;
        VarHandle.storeStoreFence();
        this.satelliteLevel = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$18, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1312 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(4);
        mobileConnectionRepositoryImpl$special$$inlined$map$1312.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$19 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(12);
        mobileConnectionRepositoryImpl$special$$inlined$map$19.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$1312;
        VarHandle.storeStoreFence();
        this.dataConnectionState = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$19, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), DataConnectionState.Disconnected);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1313 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(5);
        mobileConnectionRepositoryImpl$special$$inlined$map$1313.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$110 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(2);
        mobileConnectionRepositoryImpl$special$$inlined$map$110.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$1313;
        VarHandle.storeStoreFence();
        this.dataActivityDirection = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$110, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), new DataActivityModel(false, false));
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1314 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(6);
        mobileConnectionRepositoryImpl$special$$inlined$map$1314.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$111 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(3);
        mobileConnectionRepositoryImpl$special$$inlined$map$111.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$1314;
        VarHandle.storeStoreFence();
        this.carrierNetworkChangeActive = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$111, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        OplusStatusBarDependencyInstance oplusStatusBarDependencyInstance = OplusStatusBarDependencyInstance.INSTANCE;
        StateFlow stateFlow = oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().get5GCellCount(getSubId(), flow);
        this.s5GCellCount = stateFlow;
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1315 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(7);
        mobileConnectionRepositoryImpl$special$$inlined$map$1315.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1316 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(8);
        mobileConnectionRepositoryImpl$special$$inlined$map$1316.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.resolvedNetworkType = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepositoryImpl$special$$inlined$map$1315, mobileConnectionRepositoryImpl$special$$inlined$map$1316, flow, stateFlow, oplusStatusBarDependencyInstance.getOplusStatusBarDependencyEx().getOplusMobileSignalEx().isOplusFeatureChanged(getSubId(), flow), new MobileConnectionRepositoryImpl$resolvedNetworkType$3(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), ResolvedNetworkType.UnknownNetworkType.INSTANCE);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1317 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(9);
        mobileConnectionRepositoryImpl$special$$inlined$map$1317.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.isSoftSimCard = FlowKt.stateIn(FlowKt.flowOn(FlowKt.combine(mobileConnectionRepositoryImpl$special$$inlined$map$1317, flow, new C16552(null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1318 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(10);
        mobileConnectionRepositoryImpl$special$$inlined$map$1318.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.displayInfoNetworkType = FlowKt.stateIn(FlowKt.combine(mobileConnectionRepositoryImpl$special$$inlined$map$1318, flow, new MobileConnectionRepositoryImpl$displayInfoNetworkType$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 0);
        this.inflateSignalStrength = systemUiCarrierConfig.getShouldInflateSignalStrength();
        this.allowNetworkSliceIndicator = systemUiCarrierConfig.getAllowNetworkSliceIndicator();
        this.numberOfLevels = MobileConnectionRepository.Companion.createNumberOfLevelsFlow(coroutineScope, getInflateSignalStrength(), MobileConnectionRepository.Companion.DEFAULT_NUM_LEVELS);
        int i6 = 0;
        MobileConnectionRepositoryImpl$special$$inlined$map$12 mobileConnectionRepositoryImpl$special$$inlined$map$122 = new MobileConnectionRepositoryImpl$special$$inlined$map$12(i6);
        mobileConnectionRepositoryImpl$special$$inlined$map$122.$this_unsafeTransform$inlined = flow;
        mobileConnectionRepositoryImpl$special$$inlined$map$122.$defaultNetworkName$inlined = networkNameModel;
        VarHandle.storeStoreFence();
        this.carrierName = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$122, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), networkNameModel);
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1319 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(i6);
        mobileConnectionRepositoryImpl$special$$inlined$map$1319.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        this.telephonyPollingEvent = mobileConnectionRepositoryImpl$special$$inlined$map$1319;
        Flow flowCombine = FlowKt.combine(mobileConnectionRepositoryImpl$special$$inlined$map$1319, isGsm(), new MobileConnectionRepositoryImpl$cdmaRoaming$1(3, null));
        MobileConnectionRepositoryImpl$$ExternalSyntheticLambda0 mobileConnectionRepositoryImpl$$ExternalSyntheticLambda0 = new MobileConnectionRepositoryImpl$$ExternalSyntheticLambda0();
        mobileConnectionRepositoryImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Flow flowConflate = FlowKt.conflate(flowCombine);
        MobileConnectionRepositoryImpl$special$$inlined$map$12 mobileConnectionRepositoryImpl$special$$inlined$map$123 = new MobileConnectionRepositoryImpl$special$$inlined$map$12(2);
        mobileConnectionRepositoryImpl$special$$inlined$map$123.$this_unsafeTransform$inlined = flowConflate;
        mobileConnectionRepositoryImpl$special$$inlined$map$123.$defaultNetworkName$inlined = mobileConnectionRepositoryImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        this.cdmaRoaming = FlowKt.stateIn(FlowKt.flowOn(mobileConnectionRepositoryImpl$special$$inlined$map$123, coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.telephony.action.SUBSCRIPTION_CARRIER_IDENTITY_CHANGED"), (UserHandle) null, 0, new MobileConnectionRepositoryImpl$$ExternalSyntheticLambda1(), 14);
        int i7 = 1;
        MobileConnectionRepositoryImpl$special$$inlined$map$12 mobileConnectionRepositoryImpl$special$$inlined$map$124 = new MobileConnectionRepositoryImpl$special$$inlined$map$12(i7);
        mobileConnectionRepositoryImpl$special$$inlined$map$124.$this_unsafeTransform$inlined = flowBroadcastFlow$default;
        mobileConnectionRepositoryImpl$special$$inlined$map$124.$defaultNetworkName$inlined = this;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$112 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(4);
        mobileConnectionRepositoryImpl$special$$inlined$map$112.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$124;
        VarHandle.storeStoreFence();
        this.carrierId = FlowKt.stateIn(FlowKt.onStart(mobileConnectionRepositoryImpl$special$$inlined$map$112, new MobileConnectionRepositoryImpl$carrierId$4(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Integer.valueOf(telephonyManager.getSimCarrierId()));
        this.networkName = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionRepositoryImpl$networkName$1(this, mobileInputLogger, str, networkNameModel, null)), coroutineDispatcher), coroutineScope, companion.getEagerly(), networkNameModel);
        boolean zIsDataConnectionAllowed = telephonyManager.isDataConnectionAllowed();
        MobileConnectionRepositoryImpl$special$$inlined$map$13 mobileConnectionRepositoryImpl$special$$inlined$map$1320 = new MobileConnectionRepositoryImpl$special$$inlined$map$13(i7);
        mobileConnectionRepositoryImpl$special$$inlined$map$1320.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        MobileConnectionRepositoryImpl$special$$inlined$map$1 mobileConnectionRepositoryImpl$special$$inlined$map$113 = new MobileConnectionRepositoryImpl$special$$inlined$map$1(i7);
        mobileConnectionRepositoryImpl$special$$inlined$map$113.$this_unsafeTransform$inlined = mobileConnectionRepositoryImpl$special$$inlined$map$1320;
        VarHandle.storeStoreFence();
        this.dataEnabled = FlowKt.stateIn(mobileConnectionRepositoryImpl$special$$inlined$map$113, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Boolean.valueOf(zIsDataConnectionAllowed));
        this.isAllowedDuringAirplaneMode = FlowKt.asStateFlow(StateFlowKt.MutableStateFlow(bool));
        this.networkSliceRequest = new NetworkRequest.Builder().addCapability(34).setSubscriptionIds(SetsKt__SetsJVMKt.setOf(Integer.valueOf(getSubId()))).build();
        this.hasPrioritizedNetworkCapabilities = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionRepositoryImpl$hasPrioritizedNetworkCapabilities$1(connectivityManager, this, mobileInputLogger, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getAllowNetworkSliceIndicator() {
        return this.allowNetworkSliceIndicator;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierId() {
        return this.carrierId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierName() {
        return this.carrierName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCarrierNetworkChangeActive() {
        return this.carrierNetworkChangeActive;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCdmaLevel() {
        return this.cdmaLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getCdmaRoaming() {
        return this.cdmaRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataActivityDirection() {
        return this.dataActivityDirection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataConnectionState() {
        return this.dataConnectionState;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDataEnabled() {
        return this.dataEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getDisplayInfoNetworkType() {
        return this.displayInfoNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getHasPrioritizedNetworkCapabilities() {
        return this.hasPrioritizedNetworkCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getInflateSignalStrength() {
        return this.inflateSignalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getNetworkName() {
        return this.networkName;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getNumberOfLevels() {
        return this.numberOfLevels;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getOperatorAlphaShort() {
        return this.operatorAlphaShort;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getPrimaryLevel() {
        return this.primaryLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getResolvedNetworkType() {
        return this.resolvedNetworkType;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow getSatelliteLevel() {
        return this.satelliteLevel;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public int getSubId() {
        return this.subId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public TableLogBuffer getTableLogBuffer() {
        return this.tableLogBuffer;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isAllowedDuringAirplaneMode() {
        return this.isAllowedDuringAirplaneMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isEmergencyOnly() {
        return this.isEmergencyOnly;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isGsm() {
        return this.isGsm;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public Object isInEcmMode(Continuation continuation) {
        return BuildersKt.withContext(this.bgDispatcher, new AnonymousClass2(null), continuation);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isInService() {
        return this.isInService;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isNonTerrestrial() {
        return this.isNonTerrestrial;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isRoaming() {
        return this.isRoaming;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public StateFlow isSoftSimCard() {
        return this.isSoftSimCard;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository
    public void setDataEnabled(boolean z) {
        this.telephonyManager.setDataEnabledForReason(0, z);
    }
}
