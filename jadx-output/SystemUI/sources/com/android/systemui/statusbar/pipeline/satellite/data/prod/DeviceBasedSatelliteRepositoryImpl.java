package com.android.systemui.statusbar.pipeline.satellite.data.prod;

import android.content.res.Resources;
import android.telephony.TelephonyManager;
import android.telephony.satellite.SatelliteManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.statusbar.pipeline.satellite.data.RealDeviceBasedSatelliteRepository;
import com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport;
import com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class DeviceBasedSatelliteRepositoryImpl implements RealDeviceBasedSatelliteRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "DeviceBasedSatelliteRepo";
    private final CoroutineDispatcher bgDispatcher;
    private final StateFlow connectionState;
    public final boolean isOpportunisticSatelliteIconEnabled;
    private final StateFlow isSatelliteAllowedForCurrentLocation;
    private final StateFlow isSatelliteProvisioned;
    private final LogBuffer logBuffer;
    private final StateFlow radioPowerState;
    private final Flow satelliteIsSupportedCallback;
    private final SatelliteManager satelliteManager;
    private final MutableStateFlow satelliteSupport;
    private final CoroutineScope scope;
    private final StateFlow signalStrength;
    private final SystemClock systemClock;
    private final Flow telephonyProcessCrashedEvent;
    private final LogBuffer verboseLogBuffer;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$1$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ DeviceBasedSatelliteRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = deviceBasedSatelliteRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = this.this$0;
                    SatelliteManager satelliteManager = deviceBasedSatelliteRepositoryImpl.satelliteManager;
                    this.label = 1;
                    if (DeviceBasedSatelliteRepositoryImpl.access$listenForChangesToSatelliteSupport(satelliteManager, deviceBasedSatelliteRepositoryImpl, this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DeviceBasedSatelliteRepositoryImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow satelliteSupport = DeviceBasedSatelliteRepositoryImpl.this.getSatelliteSupport();
                DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl = DeviceBasedSatelliteRepositoryImpl.this;
                SatelliteManager satelliteManager = deviceBasedSatelliteRepositoryImpl.satelliteManager;
                this.L$0 = satelliteSupport;
                this.label = 1;
                Object objAccess$checkSatelliteSupportAfterMinUptime = DeviceBasedSatelliteRepositoryImpl.access$checkSatelliteSupportAfterMinUptime(deviceBasedSatelliteRepositoryImpl, satelliteManager, this);
                if (objAccess$checkSatelliteSupportAfterMinUptime == coroutine_suspended) {
                    return coroutine_suspended;
                }
                mutableStateFlow = satelliteSupport;
                obj = objAccess$checkSatelliteSupportAfterMinUptime;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutableStateFlow = (MutableStateFlow) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            mutableStateFlow.setValue(obj);
            Companion companion = DeviceBasedSatelliteRepositoryImpl.Companion;
            LogBuffer logBuffer = DeviceBasedSatelliteRepositoryImpl.this.logBuffer;
            DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl2 = DeviceBasedSatelliteRepositoryImpl.this;
            DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 deviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0 = new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(2);
            companion.getClass();
            LogLevel logLevel = LogLevel.INFO;
            LogBuffer.Companion.getClass();
            if (!LogBuffer.isLogBufferDisabled) {
                LogMessage logMessageObtain = logBuffer.obtain(DeviceBasedSatelliteRepositoryImpl.TAG, logLevel, deviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0, null);
                logMessageObtain.setStr1(deviceBasedSatelliteRepositoryImpl2.getSatelliteSupport().getValue().toString());
                logBuffer.commit(logMessageObtain);
            }
            CoroutineTracingKt.launchTraced$default(DeviceBasedSatelliteRepositoryImpl.this.scope, null, DeviceBasedSatelliteRepositoryImpl.this.bgDispatcher, null, new AnonymousClass3(DeviceBasedSatelliteRepositoryImpl.this, null), 5);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final void access$e(Companion companion, LogBuffer logBuffer, String str, Throwable th) {
            companion.getClass();
            logBuffer.log(DeviceBasedSatelliteRepositoryImpl.TAG, LogLevel.ERROR, str, th);
        }

        public static void i$default(Companion companion, LogBuffer logBuffer, Function1 function1) {
            companion.getClass();
            LogLevel logLevel = LogLevel.INFO;
            LogBuffer.Companion.getClass();
            if (LogBuffer.isLogBufferDisabled) {
                return;
            }
            logBuffer.commit(logBuffer.obtain(DeviceBasedSatelliteRepositoryImpl.TAG, logLevel, function1, null));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$isSatelliteAllowedForCurrentLocation$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C16591 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return DeviceBasedSatelliteRepositoryImpl.access$isSatelliteAvailableFlow((DeviceBasedSatelliteRepositoryImpl) this.receiver, (SatelliteManager) obj);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl$isSatelliteProvisioned$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C16601 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return DeviceBasedSatelliteRepositoryImpl.access$satelliteProvisioned((DeviceBasedSatelliteRepositoryImpl) this.receiver, (SatelliteManager) obj);
        }
    }

    public DeviceBasedSatelliteRepositoryImpl(Optional<SatelliteManager> optional, TelephonyManager telephonyManager, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, LogBuffer logBuffer, LogBuffer logBuffer2, SystemClock systemClock, Resources resources) {
        CoroutineScope coroutineScope2;
        this.bgDispatcher = coroutineDispatcher;
        this.scope = coroutineScope;
        this.logBuffer = logBuffer;
        this.verboseLogBuffer = logBuffer2;
        this.systemClock = systemClock;
        this.isOpportunisticSatelliteIconEnabled = resources.getBoolean(R.bool.config_showOpportunisticSatelliteIcon);
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(SatelliteSupport.Unknown.INSTANCE);
        this.satelliteSupport = MutableStateFlow;
        Flow flowFlowOn = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$radioPowerState$1(telephonyManager, this, null)), coroutineDispatcher);
        SharingStarted.Companion companion = SharingStarted.Companion;
        StateFlow stateFlowStateIn = FlowKt.stateIn(flowFlowOn, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), 2);
        this.radioPowerState = stateFlowStateIn;
        Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(stateFlowStateIn);
        DeviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1 deviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1 = new DeviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1();
        deviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(deviceBasedSatelliteRepositoryImpl$special$$inlined$mapNotNull$1, new DeviceBasedSatelliteRepositoryImpl$telephonyProcessCrashedEvent$2(2, null));
        this.telephonyProcessCrashedEvent = flowOnStart;
        SatelliteManager satelliteManagerOrElse = optional.orElse(null);
        this.satelliteManager = satelliteManagerOrElse;
        if (satelliteManagerOrElse != null) {
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, coroutineDispatcher, null, new AnonymousClass1(null), 5);
            coroutineScope2 = coroutineScope;
        } else {
            coroutineScope2 = coroutineScope;
            Companion.i$default(Companion, logBuffer, new DeviceBasedSatelliteRepositoryImpl$$ExternalSyntheticLambda0(0));
            MutableStateFlow.setValue(SatelliteSupport.NotSupported.INSTANCE);
        }
        SatelliteSupport.Companion companion2 = SatelliteSupport.Companion;
        C16591 c16591 = new C16591(1, this, DeviceBasedSatelliteRepositoryImpl.class, "isSatelliteAvailableFlow", "isSatelliteAvailableFlow(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0);
        Boolean bool = Boolean.FALSE;
        this.isSatelliteAllowedForCurrentLocation = FlowKt.stateIn(companion2.whenSupported(MutableStateFlow, c16591, FlowKt.flowOf(bool), flowOnStart), coroutineScope2, companion.getLazily(), bool);
        this.satelliteIsSupportedCallback = satelliteManagerOrElse == null ? FlowKt.flowOf(bool) : FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$satelliteIsSupportedCallback$1(this, null));
        this.isSatelliteProvisioned = FlowKt.stateIn(companion2.whenSupported(MutableStateFlow, new C16601(1, this, DeviceBasedSatelliteRepositoryImpl.class, "satelliteProvisioned", "satelliteProvisioned(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0), FlowKt.flowOf(bool), flowOnStart), coroutineScope2, companion.getEagerly(), bool);
        DeviceBasedSatelliteRepositoryImpl$connectionState$1 deviceBasedSatelliteRepositoryImpl$connectionState$1 = new DeviceBasedSatelliteRepositoryImpl$connectionState$1(1, this, DeviceBasedSatelliteRepositoryImpl.class, "connectionStateFlow", "connectionStateFlow(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0);
        SatelliteConnectionState satelliteConnectionState = SatelliteConnectionState.Off;
        this.connectionState = FlowKt.stateIn(companion2.whenSupported(MutableStateFlow, deviceBasedSatelliteRepositoryImpl$connectionState$1, FlowKt.flowOf(satelliteConnectionState), flowOnStart), coroutineScope2, companion.getEagerly(), satelliteConnectionState);
        this.signalStrength = FlowKt.stateIn(companion2.whenSupported(MutableStateFlow, new DeviceBasedSatelliteRepositoryImpl$signalStrength$1(1, this, DeviceBasedSatelliteRepositoryImpl.class, "signalStrengthFlow", "signalStrengthFlow(Landroid/telephony/satellite/SatelliteManager;)Lkotlinx/coroutines/flow/Flow;", 0), FlowKt.flowOf(0), flowOnStart), coroutineScope2, companion.getEagerly(), 0);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(2:12|13)(2:14|15))(1:16))(8:17|(4:19|(1:21)|22|(1:41)(1:25))|27|39|28|32|(1:34)|(1:42)(2:37|38))|26|27|39|28|32|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c2, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c3, code lost:
    
        com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl.Companion.access$e(com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl.Companion, r10.logBuffer, "Exception when checking for satellite support. Assuming it is not supported for this device.", r11);
        r12.resumeWith(kotlin.Result.m10817constructorimpl(com.android.systemui.statusbar.pipeline.satellite.data.prod.SatelliteSupport.NotSupported.INSTANCE));
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$checkSatelliteSupportAfterMinUptime(com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl r10, android.telephony.satellite.SatelliteManager r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl.access$checkSatelliteSupportAfterMinUptime(com.android.systemui.statusbar.pipeline.satellite.data.prod.DeviceBasedSatelliteRepositoryImpl, android.telephony.satellite.SatelliteManager, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static final Flow access$connectionStateFlow(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, SatelliteManager satelliteManager) {
        deviceBasedSatelliteRepositoryImpl.getClass();
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$connectionStateFlow$1(satelliteManager, deviceBasedSatelliteRepositoryImpl, null)), deviceBasedSatelliteRepositoryImpl.bgDispatcher);
    }

    public static final Flow access$isSatelliteAvailableFlow(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, SatelliteManager satelliteManager) {
        deviceBasedSatelliteRepositoryImpl.getClass();
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$isSatelliteAvailableFlow$1(satelliteManager, deviceBasedSatelliteRepositoryImpl, null)), deviceBasedSatelliteRepositoryImpl.bgDispatcher);
    }

    public static final Object access$listenForChangesToSatelliteSupport(SatelliteManager satelliteManager, DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, Continuation continuation) {
        Object objCollectLatest;
        Flow flow = deviceBasedSatelliteRepositoryImpl.telephonyProcessCrashedEvent;
        return (flow == null || (objCollectLatest = FlowKt.collectLatest(flow, new DeviceBasedSatelliteRepositoryImpl$listenForChangesToSatelliteSupport$2(satelliteManager, deviceBasedSatelliteRepositoryImpl, null), continuation)) != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? Unit.INSTANCE : objCollectLatest;
    }

    public static final Flow access$satelliteProvisioned(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, SatelliteManager satelliteManager) {
        deviceBasedSatelliteRepositoryImpl.getClass();
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$satelliteProvisioned$1(satelliteManager, deviceBasedSatelliteRepositoryImpl, null)), deviceBasedSatelliteRepositoryImpl.bgDispatcher);
    }

    public static final Flow access$signalStrengthFlow(DeviceBasedSatelliteRepositoryImpl deviceBasedSatelliteRepositoryImpl, SatelliteManager satelliteManager) {
        deviceBasedSatelliteRepositoryImpl.getClass();
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new DeviceBasedSatelliteRepositoryImpl$signalStrengthFlow$1(satelliteManager, deviceBasedSatelliteRepositoryImpl, null)), deviceBasedSatelliteRepositoryImpl.bgDispatcher);
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.RealDeviceBasedSatelliteRepository, com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow getConnectionState() {
        return this.connectionState;
    }

    public final MutableStateFlow getSatelliteSupport() {
        return this.satelliteSupport;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.RealDeviceBasedSatelliteRepository, com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow getSignalStrength() {
        return this.signalStrength;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public final boolean isOpportunisticSatelliteIconEnabled() {
        return this.isOpportunisticSatelliteIconEnabled;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.RealDeviceBasedSatelliteRepository, com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow isSatelliteAllowedForCurrentLocation() {
        return this.isSatelliteAllowedForCurrentLocation;
    }

    @Override // com.android.systemui.statusbar.pipeline.satellite.data.RealDeviceBasedSatelliteRepository, com.android.systemui.statusbar.pipeline.satellite.data.DeviceBasedSatelliteRepository
    public StateFlow isSatelliteProvisioned() {
        return this.isSatelliteProvisioned;
    }
}
