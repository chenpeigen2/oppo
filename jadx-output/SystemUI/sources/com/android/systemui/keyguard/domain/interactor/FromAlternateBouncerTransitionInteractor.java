package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.wm.shell.shared.animation.Interpolators;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FromAlternateBouncerTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final String TAG = "FromAlternateBouncerTransitionInteractor";
    public static final long TO_AOD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    public static final long TRANSITION_DURATION_MS;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final PrimaryBouncerInteractor primaryBouncerInteractor;
    private final CoroutineScope scope;
    private final Flow surfaceBehindVisibility;
    private final KeyguardTransitionRepository transitionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getTO_AOD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5960getTO_AOD_DURATIONUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TO_AOD_DURATION;
        }

        /* renamed from: getTO_DOZING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5961getTO_DOZING_DURATIONUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TO_DOZING_DURATION;
        }

        /* renamed from: getTO_DREAMING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5962getTO_DREAMING_DURATIONUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TO_DREAMING_DURATION;
        }

        /* renamed from: getTO_GONE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5963getTO_GONE_DURATIONUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TO_GONE_DURATION;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5964getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_OCCLUDED_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5965getTO_OCCLUDED_DURATIONUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TO_OCCLUDED_DURATION;
        }

        /* renamed from: getTO_PRIMARY_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5966getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        }

        /* renamed from: getTRANSITION_DURATION_MS-UwyO8pc, reason: not valid java name */
        public final long m5967getTRANSITION_DURATION_MSUwyO8pc() {
            return FromAlternateBouncerTransitionInteractor.TRANSITION_DURATION_MS;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromAlternateBouncerTransitionInteractor$dismissAlternateBouncer$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromAlternateBouncerTransitionInteractor.this.new AnonymousClass1(continuation);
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
                FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor = FromAlternateBouncerTransitionInteractor.this;
                KeyguardState keyguardState = KeyguardState.GONE;
                this.label = 1;
                if (TransitionInteractor.startTransitionTo$default(fromAlternateBouncerTransitionInteractor, keyguardState, null, null, null, this, 14) == coroutine_suspended) {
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
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(300, durationUnit);
        TRANSITION_DURATION_MS = duration;
        TO_AOD_DURATION = duration;
        TO_DOZING_DURATION = duration;
        TO_GONE_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(300, durationUnit);
        TO_OCCLUDED_DURATION = duration;
        TO_PRIMARY_BOUNCER_DURATION = duration;
        TO_DREAMING_DURATION = duration;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FromAlternateBouncerTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, PrimaryBouncerInteractor primaryBouncerInteractor) {
        KeyguardState keyguardState = KeyguardState.ALTERNATE_BOUNCER;
        super(keyguardState, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        Edge.Companion companion = Edge.Companion;
        Flow flowTransition = keyguardTransitionInteractor.transition(companion.create(keyguardState, Scenes.Gone), companion.create(keyguardState, KeyguardState.GONE));
        FromAlternateBouncerTransitionInteractor$special$$inlined$map$1 fromAlternateBouncerTransitionInteractor$special$$inlined$map$1 = new FromAlternateBouncerTransitionInteractor$special$$inlined$map$1(0);
        fromAlternateBouncerTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.surfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.onStart(fromAlternateBouncerTransitionInteractor$special$$inlined$map$1, new FromAlternateBouncerTransitionInteractor$surfaceBehindVisibility$2(2, null)));
    }

    public final void dismissAlternateBouncer() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(iOrdinal != 1 ? iOrdinal != 3 ? iOrdinal != 8 ? iOrdinal != 10 ? iOrdinal != 5 ? iOrdinal != 6 ? TRANSITION_DURATION_MS : TO_LOCKSCREEN_DURATION : TO_PRIMARY_BOUNCER_DURATION : TO_OCCLUDED_DURATION : TO_GONE_DURATION : TO_AOD_DURATION : TO_DOZING_DURATION));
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
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToGone$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToLockscreenHubAodOrDozing$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromAlternateBouncerTransitionInteractor$listenForAlternateBouncerToPrimaryBouncer$1(this, null), 7);
        listenForTransitionToCamera(this.scope, getKeyguardInteractor());
    }
}
