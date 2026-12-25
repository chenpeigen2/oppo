package com.android.systemui.lowlight;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.dreams.domain.interactor.DreamSettingsInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lowlight.domain.interactor.AmbientLowLightMonitorInteractor;
import com.android.systemui.lowlight.domain.interactor.LowLightInteractor;
import com.android.systemui.lowlight.domain.interactor.LowLightSettingsInteractor;
import com.android.systemui.lowlight.shared.model.LowLightActionEntry;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import com.android.systemui.lowlight.shared.model.LowLightDisplayBehaviorKt;
import com.android.systemui.lowlight.shared.model.ScreenState;
import com.android.systemui.lowlight.shell.LowLightBehaviorShellCommand;
import com.android.systemui.lowlight.shell.LowLightShellCommand;
import com.android.systemui.lowlightclock.LowLightLogger;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.user.domain.interactor.UserLockedInteractor;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightBehaviorCoreStartable implements CoreStartable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "LowLightBehaviorCoreStartable";
    private final Flow activeLowLightAction;
    private final Flow anyDoze;
    private final DreamSettingsInteractor dreamSettingsInteractor;
    private final Flow forcedLowLightAction;
    private final Flow isDeviceIdleAndNotDozing;
    private final Flow isLowLight;
    private final Flow isLowLightFromSensor;
    private final Flow isPluggedIn;
    private final Flow isScreenOn;
    private final LowLightLogger logger;
    private final LowLightBehaviorShellCommand lowLightBehaviorShellCommand;
    private final LowLightInteractor lowLightInteractor;
    private final LowLightSettingsInteractor lowLightSettingsInteractor;
    private final LowLightShellCommand lowLightShellCommand;
    private final CoroutineScope scope;
    private final UiEventLogger uiEventLogger;
    private final UserLockedInteractor userLockedInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getDREAM_STATE_DEBOUNCE_DURATION_MS$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.lowlight.LowLightBehaviorCoreStartable$start$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.lowlight.LowLightBehaviorCoreStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        final class C03161 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LowLightBehaviorCoreStartable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03161(LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = lowLightBehaviorCoreStartable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03161 c03161 = new C03161(this.this$0, continuation);
                c03161.L$0 = obj;
                return c03161;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03161) create((LowLightActionEntry) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                LowLightActionEntry lowLightActionEntry = (LowLightActionEntry) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                if (lowLightActionEntry == null) {
                    return FlowKt.flowOf((Object) null);
                }
                Flow flowAccess$shouldTrackLowLight = LowLightBehaviorCoreStartable.access$shouldTrackLowLight(this.this$0, lowLightActionEntry.getBehavior());
                LowLightBehaviorCoreStartable$special$$inlined$map$1 lowLightBehaviorCoreStartable$special$$inlined$map$1 = new LowLightBehaviorCoreStartable$special$$inlined$map$1(1);
                lowLightBehaviorCoreStartable$special$$inlined$map$1.$this_unsafeTransform$inlined = flowAccess$shouldTrackLowLight;
                lowLightBehaviorCoreStartable$special$$inlined$map$1.this$0 = lowLightActionEntry;
                VarHandle.storeStoreFence();
                return lowLightBehaviorCoreStartable$special$$inlined$map$1;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.lowlight.LowLightBehaviorCoreStartable$start$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((ExclusiveActivatable) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ExclusiveActivatable exclusiveActivatable = (ExclusiveActivatable) this.L$0;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (exclusiveActivatable == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(exclusiveActivatable);
                    this.label = 1;
                    if (exclusiveActivatable.activate(this) == coroutine_suspended) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return LowLightBehaviorCoreStartable.this.new AnonymousClass1(continuation);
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
                Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(LowLightBehaviorCoreStartable.this.activeLowLightAction, new C03161(LowLightBehaviorCoreStartable.this, null));
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowFlatMapLatestConflated, anonymousClass2, this) == coroutine_suspended) {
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

    public LowLightBehaviorCoreStartable(DreamSettingsInteractor dreamSettingsInteractor, DisplayStateInteractor displayStateInteractor, LowLightInteractor lowLightInteractor, LowLightSettingsInteractor lowLightSettingsInteractor, LowLightLogger lowLightLogger, CoroutineScope coroutineScope, UserLockedInteractor userLockedInteractor, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, AmbientLowLightMonitorInteractor ambientLowLightMonitorInteractor, UiEventLogger uiEventLogger, LowLightBehaviorShellCommand lowLightBehaviorShellCommand, LowLightShellCommand lowLightShellCommand, BatteryInteractor batteryInteractor) {
        this.dreamSettingsInteractor = dreamSettingsInteractor;
        this.lowLightInteractor = lowLightInteractor;
        this.lowLightSettingsInteractor = lowLightSettingsInteractor;
        this.logger = lowLightLogger;
        this.scope = coroutineScope;
        this.userLockedInteractor = userLockedInteractor;
        this.uiEventLogger = uiEventLogger;
        this.lowLightBehaviorShellCommand = lowLightBehaviorShellCommand;
        this.lowLightShellCommand = lowLightShellCommand;
        this.isScreenOn = FlowKt.distinctUntilChanged(BooleanFlowOperators.not(displayStateInteractor.isDefaultDisplayOff()));
        this.isPluggedIn = FlowKt.distinctUntilChanged(batteryInteractor.isPluggedIn());
        Flow flowFlatMapLatestConflated = LatestConflatedKt.flatMapLatestConflated(ambientLowLightMonitorInteractor.getCurrentMonitor(), new LowLightBehaviorCoreStartable$isLowLightFromSensor$1(this, null));
        this.isLowLightFromSensor = flowFlatMapLatestConflated;
        this.isLowLight = FlowKt.combine(lowLightShellCommand.getForcedLowLight(), flowFlatMapLatestConflated, new LowLightBehaviorCoreStartable$isLowLight$1(3, null));
        Flow forcedBehavior = lowLightBehaviorShellCommand.getForcedBehavior();
        int i = 0;
        LowLightBehaviorCoreStartable$special$$inlined$map$1 lowLightBehaviorCoreStartable$special$$inlined$map$1 = new LowLightBehaviorCoreStartable$special$$inlined$map$1(i);
        lowLightBehaviorCoreStartable$special$$inlined$map$1.$this_unsafeTransform$inlined = forcedBehavior;
        lowLightBehaviorCoreStartable$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.forcedLowLightAction = lowLightBehaviorCoreStartable$special$$inlined$map$1;
        this.activeLowLightAction = FlowKt.distinctUntilChanged(FlowKt.combine(lowLightBehaviorCoreStartable$special$$inlined$map$1, lowLightInteractor.getActiveLowLightActionEntry(), new LowLightBehaviorCoreStartable$activeLowLightAction$1(3, null)));
        StateFlow dozeTransitionModel = keyguardInteractor.getDozeTransitionModel();
        LowLightBehaviorCoreStartable$special$$inlined$map$2 lowLightBehaviorCoreStartable$special$$inlined$map$2 = new LowLightBehaviorCoreStartable$special$$inlined$map$2(i);
        lowLightBehaviorCoreStartable$special$$inlined$map$2.$this_unsafeTransform$inlined = dozeTransitionModel;
        VarHandle.storeStoreFence();
        this.anyDoze = lowLightBehaviorCoreStartable$special$$inlined$map$2;
        Flow flowNot = BooleanFlowOperators.not(lowLightBehaviorCoreStartable$special$$inlined$map$2);
        StateFlow stateFlowIsDreaming = keyguardInteractor.isDreaming();
        Duration.Companion companion = Duration.Companion;
        this.isDeviceIdleAndNotDozing = BooleanFlowOperators.allOf(flowNot, BooleanFlowOperators.anyOf(FlowKt.m11149debounceHG0u8IE(stateFlowIsDreaming, DurationKt.toDuration(100, DurationUnit.MILLISECONDS)), keyguardInteractor.isKeyguardShowing(), powerInteractor.isAsleep()));
    }

    public static final Flow access$shouldTrackLowLight(LowLightBehaviorCoreStartable lowLightBehaviorCoreStartable, LowLightDisplayBehavior lowLightDisplayBehavior) {
        return FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(BooleanFlowOperators.allOf(lowLightBehaviorCoreStartable.dreamSettingsInteractor.getDreamingEnabled(), lowLightBehaviorCoreStartable.isPluggedIn, BooleanFlowOperators.anyOf(BooleanFlowOperators.allOf(lowLightBehaviorCoreStartable.isScreenOn, lowLightBehaviorCoreStartable.isDeviceIdleAndNotDozing), BooleanFlowOperators.allOf(BooleanFlowOperators.not(lowLightBehaviorCoreStartable.isScreenOn), FlowKt.flowOf(Boolean.valueOf(LowLightDisplayBehaviorKt.allowedInScreenState(lowLightDisplayBehavior, ScreenState.OFF)))))), new LowLightBehaviorCoreStartable$shouldTrackLowLight$1(lowLightBehaviorCoreStartable, null)));
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.lowLightShellCommand.setEnabled(true);
        this.lowLightBehaviorShellCommand.setEnabled(true);
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass1(null), 3);
    }
}
