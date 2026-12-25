package com.android.systemui.power.data.repository;

import _COROUTINE.CoroutineDebuggingKt$$ExternalSyntheticOutline0;
import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.keyguard.UserActivityNotifier;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.coroutine.ChannelExt;
import com.android.systemui.power.data.model.PowerButtonLaunchEvent;
import com.android.systemui.power.data.repository.PowerRepositoryImpl;
import com.android.systemui.power.shared.model.DozeScreenStateModel;
import com.android.systemui.power.shared.model.ScreenPowerState;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.power.shared.model.WakefulnessState;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PowerRepositoryImpl implements PowerRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PowerRepository";
    private static final IntentFilter intentFilter;
    private final MutableStateFlow _screenPowerState;
    private final Lazy _wakefulness$delegate;
    private final Lazy _wakefulnessEvents$delegate;
    private final Context applicationContext;
    private final CoroutineScope applicationScope;
    private final CoroutineScope backgroundScope;
    private final MutableStateFlow dozeScreenState = StateFlowKt.MutableStateFlow(DozeScreenStateModel.UNKNOWN);
    private final StateFlow isInteractive;
    private final PowerManager manager;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow powerButtonLaunchEvents;
    private final StateFlow screenPowerState;
    private final SystemClock systemClock;
    private final UserActivityNotifier userActivityNotifier;
    private final StateFlow wakefulness;
    private final Lazy wakefulnessEvents$delegate;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.power.data.repository.PowerRepositoryImpl$isInteractive$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ BroadcastDispatcher $dispatcher;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ PowerRepositoryImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(BroadcastDispatcher broadcastDispatcher, PowerRepositoryImpl powerRepositoryImpl, Continuation continuation) {
            super(2, continuation);
            this.$dispatcher = broadcastDispatcher;
            this.this$0 = powerRepositoryImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$dispatcher, this.this$0, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r5v0, types: [android.content.BroadcastReceiver, com.android.systemui.power.data.repository.PowerRepositoryImpl$isInteractive$3$receiver$1, java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final PowerRepositoryImpl powerRepositoryImpl = this.this$0;
                ?? r5 = new BroadcastReceiver() { // from class: com.android.systemui.power.data.repository.PowerRepositoryImpl$isInteractive$3$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public final void onReceive(Context context, Intent intent) {
                        ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boolean.valueOf(powerRepositoryImpl.manager.isInteractive()), "PowerRepository", "updated state");
                    }
                };
                BroadcastDispatcher.registerReceiver$default(this.$dispatcher, r5, PowerRepositoryImpl.intentFilter, null, null, 0, 60);
                ChannelExt.INSTANCE.trySendWithFailureLogging(producerScope, Boolean.valueOf(this.this$0.manager.isInteractive()), PowerRepositoryImpl.TAG, "updated state");
                BroadcastDispatcher broadcastDispatcher = this.$dispatcher;
                PowerRepositoryImpl$isInteractive$3$$ExternalSyntheticLambda0 powerRepositoryImpl$isInteractive$3$$ExternalSyntheticLambda0 = new PowerRepositoryImpl$isInteractive$3$$ExternalSyntheticLambda0();
                powerRepositoryImpl$isInteractive$3$$ExternalSyntheticLambda0.f$0 = broadcastDispatcher;
                powerRepositoryImpl$isInteractive$3$$ExternalSyntheticLambda0.f$1 = r5;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(r5);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, powerRepositoryImpl$isInteractive$3$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    static {
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.intent.action.SCREEN_ON");
        intentFilter2.addAction("android.intent.action.SCREEN_OFF");
        intentFilter = intentFilter2;
    }

    public PowerRepositoryImpl(PowerManager powerManager, Context context, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, SystemClock systemClock, BroadcastDispatcher broadcastDispatcher, UserActivityNotifier userActivityNotifier) {
        this.manager = powerManager;
        this.applicationContext = context;
        this.applicationScope = coroutineScope;
        this.backgroundScope = coroutineScope2;
        this.systemClock = systemClock;
        this.userActivityNotifier = userActivityNotifier;
        this.isInteractive = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass3(broadcastDispatcher, this, null)), coroutineScope, SharingStarted.Companion.getEagerly(), Boolean.FALSE);
        final int i = 0;
        this._wakefulnessEvents$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.power.data.repository.PowerRepositoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i) {
                    case 0:
                        PowerRepositoryImpl.Companion companion = PowerRepositoryImpl.Companion;
                        MutableSharedFlow mutableSharedFlowTraceAs = FlowExtKt.traceAs(SharedFlowKt.MutableSharedFlow(1, 3, BufferOverflow.DROP_OLDEST), "wakefulness");
                        mutableSharedFlowTraceAs.tryEmit(new WakefulnessModel());
                        return mutableSharedFlowTraceAs;
                    default:
                        PowerRepositoryImpl.Companion companion2 = PowerRepositoryImpl.Companion;
                        return FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(new WakefulnessModel()), "wakefulness");
                }
            }
        });
        PowerRepositoryImpl$$ExternalSyntheticLambda1 powerRepositoryImpl$$ExternalSyntheticLambda1 = new PowerRepositoryImpl$$ExternalSyntheticLambda1();
        powerRepositoryImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessEvents$delegate = LazyKt__LazyJVMKt.lazy(powerRepositoryImpl$$ExternalSyntheticLambda1);
        final int i2 = 1;
        this._wakefulness$delegate = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.android.systemui.power.data.repository.PowerRepositoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        PowerRepositoryImpl.Companion companion = PowerRepositoryImpl.Companion;
                        MutableSharedFlow mutableSharedFlowTraceAs = FlowExtKt.traceAs(SharedFlowKt.MutableSharedFlow(1, 3, BufferOverflow.DROP_OLDEST), "wakefulness");
                        mutableSharedFlowTraceAs.tryEmit(new WakefulnessModel());
                        return mutableSharedFlowTraceAs;
                    default:
                        PowerRepositoryImpl.Companion companion2 = PowerRepositoryImpl.Companion;
                        return FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(new WakefulnessModel()), "wakefulness");
                }
            }
        });
        this.wakefulness = FlowKt.asStateFlow(get_wakefulness());
        this.powerButtonLaunchEvents = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_OLDEST, 2);
        MutableStateFlow mutableStateFlowTraceAs = FlowExtKt.traceAs(StateFlowKt.MutableStateFlow(ScreenPowerState.SCREEN_OFF), "screenPowerState");
        this._screenPowerState = mutableStateFlowTraceAs;
        this.screenPowerState = FlowKt.asStateFlow(mutableStateFlowTraceAs);
    }

    private final MutableStateFlow get_wakefulness() {
        return (MutableStateFlow) this._wakefulness$delegate.getValue();
    }

    private final MutableSharedFlow get_wakefulnessEvents() {
        return (MutableSharedFlow) this._wakefulnessEvents$delegate.getValue();
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public MutableStateFlow getDozeScreenState() {
        return this.dozeScreenState;
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public StateFlow getScreenPowerState() {
        return this.screenPowerState;
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public StateFlow getWakefulness() {
        return this.wakefulness;
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public SharedFlow getWakefulnessEvents() {
        return (SharedFlow) this.wakefulnessEvents$delegate.getValue();
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public StateFlow isInteractive() {
        return this.isInteractive;
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public void onPowerButtonLaunchEvent(PowerButtonLaunchEvent powerButtonLaunchEvent) {
        getPowerButtonLaunchEvents().tryEmit(powerButtonLaunchEvent);
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public void setScreenPowerState(ScreenPowerState screenPowerState) {
        this._screenPowerState.setValue(screenPowerState);
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public void updateWakefulness(WakefulnessState wakefulnessState, WakeSleepReason wakeSleepReason, WakeSleepReason wakeSleepReason2, boolean z, boolean z2) {
        get_wakefulness().setValue(new WakefulnessModel(wakefulnessState, wakeSleepReason, wakeSleepReason2, z, z2));
    }

    public final void userTouch() {
        UserActivityNotifier userActivityNotifier = this.userActivityNotifier;
        ((SystemClockImpl) this.systemClock).getClass();
        userActivityNotifier.notifyUserActivity(2, android.os.SystemClock.uptimeMillis());
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public void wakeUp(String str, int i) {
        PowerManager powerManager = this.manager;
        ((SystemClockImpl) this.systemClock).getClass();
        powerManager.wakeUp(android.os.SystemClock.uptimeMillis(), i, CoroutineDebuggingKt$$ExternalSyntheticOutline0.m(this.applicationContext.getPackageName(), UserA11yQsShortcutsRepository.SETTING_SEPARATOR, str));
    }

    @Override // com.android.systemui.power.data.repository.PowerRepository
    public MutableSharedFlow getPowerButtonLaunchEvents() {
        return this.powerButtonLaunchEvents;
    }
}
