package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.wm.shell.shared.animation.Interpolators;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FromPrimaryBouncerTransitionInteractor extends TransitionInteractor {
    public static final long BOUNCER_SHOWING_DEBOUNCE;
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    private static final String TAG = "FromPrimaryBouncerTransitionInteractor";
    public static final long TO_AOD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_GONE_SHORT_DURATION;
    public static final float TO_GONE_SURFACE_BEHIND_VISIBLE_THRESHOLD;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final KeyguardSecurityModel keyguardSecurityModel;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final CoroutineScope scope;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Flow surfaceBehindVisibility;
    private final KeyguardTransitionRepository transitionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final long getBOUNCER_SHOWING_DEBOUNCE() {
            return FromPrimaryBouncerTransitionInteractor.BOUNCER_SHOWING_DEBOUNCE;
        }

        /* renamed from: getTO_AOD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6009getTO_AOD_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_AOD_DURATION;
        }

        /* renamed from: getTO_DOZING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6010getTO_DOZING_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_DOZING_DURATION;
        }

        /* renamed from: getTO_DREAMING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6011getTO_DREAMING_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_DREAMING_DURATION;
        }

        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6012getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        }

        /* renamed from: getTO_GONE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6013getTO_GONE_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_GONE_DURATION;
        }

        /* renamed from: getTO_GONE_SHORT_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6014getTO_GONE_SHORT_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_GONE_SHORT_DURATION;
        }

        public final float getTO_GONE_SURFACE_BEHIND_VISIBLE_THRESHOLD() {
            return FromPrimaryBouncerTransitionInteractor.TO_GONE_SURFACE_BEHIND_VISIBLE_THRESHOLD;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6015getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_OCCLUDED_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6016getTO_OCCLUDED_DURATIONUwyO8pc() {
            return FromPrimaryBouncerTransitionInteractor.TO_OCCLUDED_DURATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$dismissFromPrimaryBouncer$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromPrimaryBouncerTransitionInteractor.this.new AnonymousClass1(continuation);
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
                FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor = FromPrimaryBouncerTransitionInteractor.this;
                KeyguardState keyguardState = KeyguardState.GONE;
                this.label = 1;
                if (TransitionInteractor.startTransitionTo$default(fromPrimaryBouncerTransitionInteractor, keyguardState, null, null, "Dismiss from primary bouncer", this, 6) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromPrimaryBouncerTransitionInteractor$listenForSleepTransition$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass3 implements FlowCollector {
        public /* synthetic */ Function1 $modeOnCanceledFromStartedStep;
        public /* synthetic */ FromPrimaryBouncerTransitionInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ((Boolean) obj).getClass();
            Function1 function1 = this.$modeOnCanceledFromStartedStep;
            FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor = this.this$0;
            TransitionModeOnCanceled transitionModeOnCanceled = (TransitionModeOnCanceled) function1.invoke(fromPrimaryBouncerTransitionInteractor.getTransitionInteractor().getStartedKeyguardTransitionStep().getValue());
            if (((WakefulnessModel) fromPrimaryBouncerTransitionInteractor.getPowerInteractor().getDetailedWakefulness().getValue()).isAsleep()) {
                Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(fromPrimaryBouncerTransitionInteractor, (KeyguardState) fromPrimaryBouncerTransitionInteractor.getKeyguardInteractor().getAsleepKeyguardState().getValue(), null, transitionModeOnCanceled, "Sleep transition triggered", continuation, 2);
                return objStartTransitionTo$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartTransitionTo$default : Unit.INSTANCE;
            }
            Log.i(FromPrimaryBouncerTransitionInteractor.TAG, "Skipping sleep transition: device already awake");
            return Unit.INSTANCE;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(300, durationUnit);
        DEFAULT_DURATION = duration;
        TO_AOD_DURATION = duration;
        TO_DOZING_DURATION = duration;
        TO_GONE_DURATION = DurationKt.toDuration(200, durationUnit);
        TO_GONE_SHORT_DURATION = DurationKt.toDuration(200, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(450, durationUnit);
        TO_OCCLUDED_DURATION = DurationKt.toDuration(COUINumericKeyboard.FONT_VARIATION_DEFAULT, durationUnit);
        TO_GLANCEABLE_HUB_DURATION = duration;
        TO_GONE_SURFACE_BEHIND_VISIBLE_THRESHOLD = 0.1f;
        TO_DREAMING_DURATION = duration;
        BOUNCER_SHOWING_DEBOUNCE = 20L;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FromPrimaryBouncerTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, KeyguardSecurityModel keyguardSecurityModel, SelectedUserInteractor selectedUserInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        super(keyguardState, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.keyguardSecurityModel = keyguardSecurityModel;
        this.selectedUserInteractor = selectedUserInteractor;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        Edge.Companion companion = Edge.Companion;
        Flow flowTransition = keyguardTransitionInteractor.transition(companion.getINVALID(), companion.create(keyguardState, KeyguardState.GONE));
        FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 = new FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1(0);
        fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.surfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.onStart(fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1, new FromPrimaryBouncerTransitionInteractor$surfaceBehindVisibility$2(2, null)));
    }

    public static final void access$closeHubImmediatelyIfNeeded(FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor) {
        if (((Boolean) fromPrimaryBouncerTransitionInteractor.communalSceneInteractor.isIdleOnCommunal().getValue()).booleanValue() && !((Boolean) fromPrimaryBouncerTransitionInteractor.communalSceneInteractor.isLaunchingWidget().getValue()).booleanValue() && fromPrimaryBouncerTransitionInteractor.communalSceneInteractor.getEditModeState().getValue() == null) {
            CommunalSceneInteractor.snapToScene$default(fromPrimaryBouncerTransitionInteractor.communalSceneInteractor, CommunalScenes.Blank, TAG, 0L, null, 12);
        }
    }

    public final void dismissFromPrimaryBouncer() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 10 ? iOrdinal != 6 ? iOrdinal != 7 ? iOrdinal != 8 ? DEFAULT_DURATION : TO_GONE_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION : TO_OCCLUDED_DURATION : TO_AOD_DURATION : TO_DOZING_DURATION));
        return valueAnimator;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public InternalKeyguardTransitionInteractor getInternalTransitionInteractor() {
        return this.internalTransitionInteractor;
    }

    public final Flow getSurfaceBehindVisibility() {
        return this.surfaceBehindVisibility;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public KeyguardTransitionRepository getTransitionRepository() {
        return this.transitionRepository;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public Object listenForSleepTransition(Function1 function1, Continuation continuation) {
        Flow flowIsAsleep = getPowerInteractor().isAsleep();
        FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1 = new FromPrimaryBouncerTransitionInteractor$special$$inlined$map$1(2);
        fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowIsAsleep;
        VarHandle.storeStoreFence();
        Flow flowFilterRelevantKeyguardState = filterRelevantKeyguardState(fromPrimaryBouncerTransitionInteractor$special$$inlined$map$1);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$modeOnCanceledFromStartedStep = function1;
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowFilterRelevantKeyguardState.collect(anonymousClass3, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForBouncerToDreaming$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToGone$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToAsleep$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerNotShowing$1(this, null), 7);
        listenForTransitionToCamera(this.scope, getKeyguardInteractor());
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromPrimaryBouncerTransitionInteractor$listenForPrimaryBouncerToOccludedFallback$1(this, null), 7);
    }
}
