package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakeSleepReason;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.wm.shell.transition.Transitions;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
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
public final class FromLockscreenTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    private static final String TAG = "FromLockscreenTransitionInteractor";
    public static final long TO_AOD_DURATION;
    public static final long TO_AOD_FOLD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public static final long TO_OFF_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    private final CoroutineScope applicationScope;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final CoroutineScope scope;
    private final ShadeRepository shadeRepository;
    private final Flow surfaceBehindVisibility;
    private final SwipeToDismissInteractor swipeToDismissInteractor;
    private final KeyguardTransitionRepository transitionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getTO_AOD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5995getTO_AOD_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_AOD_DURATION;
        }

        /* renamed from: getTO_AOD_FOLD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5996getTO_AOD_FOLD_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_AOD_FOLD_DURATION;
        }

        /* renamed from: getTO_DOZING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5997getTO_DOZING_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_DOZING_DURATION;
        }

        /* renamed from: getTO_DREAMING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5998getTO_DREAMING_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_DREAMING_DURATION;
        }

        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5999getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        }

        /* renamed from: getTO_GONE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6000getTO_GONE_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_GONE_DURATION;
        }

        /* renamed from: getTO_OCCLUDED_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6001getTO_OCCLUDED_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_OCCLUDED_DURATION;
        }

        /* renamed from: getTO_PRIMARY_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6002getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc() {
            return FromLockscreenTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromLockscreenTransitionInteractor$dismissKeyguard$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromLockscreenTransitionInteractor.this.new AnonymousClass1(continuation);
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
                FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor = FromLockscreenTransitionInteractor.this;
                KeyguardState keyguardState = KeyguardState.GONE;
                this.label = 1;
                if (TransitionInteractor.startTransitionTo$default(fromLockscreenTransitionInteractor, keyguardState, null, null, "#dismissKeyguard()", this, 6) == coroutine_suspended) {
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
        long duration = DurationKt.toDuration(400, durationUnit);
        DEFAULT_DURATION = duration;
        TO_OFF_DURATION = DurationKt.toDuration(0, durationUnit);
        TO_DOZING_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_DREAMING_DURATION = DurationKt.toDuration(933, durationUnit);
        TO_OCCLUDED_DURATION = DurationKt.toDuration(COUINumericKeyboard.FONT_VARIATION_DEFAULT, durationUnit);
        TO_AOD_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_AOD_FOLD_DURATION = DurationKt.toDuration(Transitions.TRANSIT_DESKTOP_MODE_TYPES, durationUnit);
        TO_PRIMARY_BOUNCER_DURATION = duration;
        TO_GONE_DURATION = DurationKt.toDuration(633, durationUnit);
        TO_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FromLockscreenTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, ShadeRepository shadeRepository, PowerInteractor powerInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, SwipeToDismissInteractor swipeToDismissInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor) {
        KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
        super(keyguardState, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.applicationScope = coroutineScope2;
        this.shadeRepository = shadeRepository;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.swipeToDismissInteractor = swipeToDismissInteractor;
        Edge.Companion companion = Edge.Companion;
        Flow flowTransition = keyguardTransitionInteractor.transition(companion.create(keyguardState, Scenes.Gone), companion.create(keyguardState, KeyguardState.GONE));
        FromLockscreenTransitionInteractor$special$$inlined$map$1 fromLockscreenTransitionInteractor$special$$inlined$map$1 = new FromLockscreenTransitionInteractor$special$$inlined$map$1(0);
        fromLockscreenTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        this.surfaceBehindVisibility = FlowKt.distinctUntilChanged(FlowKt.onStart(fromLockscreenTransitionInteractor$special$$inlined$map$1, new FromLockscreenTransitionInteractor$surfaceBehindVisibility$2(2, null)));
    }

    public final void dismissKeyguard() {
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#dismissKeyguard", null, null, new AnonymousClass1(null), 6);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        long jM11094plusLRDsOJo;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        if (iOrdinal == 0) {
            jM11094plusLRDsOJo = TO_OFF_DURATION;
        } else if (iOrdinal == 1) {
            jM11094plusLRDsOJo = TO_DOZING_DURATION;
        } else if (iOrdinal != 2) {
            jM11094plusLRDsOJo = iOrdinal != 3 ? iOrdinal != 7 ? iOrdinal != 10 ? DEFAULT_DURATION : TO_OCCLUDED_DURATION : TO_GLANCEABLE_HUB_DURATION : ((WakefulnessModel) getPowerInteractor().getDetailedWakefulness().getValue()).getLastSleepReason() == WakeSleepReason.FOLD ? TO_AOD_FOLD_DURATION : TO_AOD_DURATION;
        } else {
            Duration.Companion companion = Duration.Companion;
            jM11094plusLRDsOJo = Duration.m11094plusLRDsOJo(TO_DREAMING_DURATION, DurationKt.toDuration(100, DurationUnit.MILLISECONDS));
        }
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(jM11094plusLRDsOJo));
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
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToGone", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToGone$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForUnlockToGone", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToGoneFallback$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToOccludedOrDreaming", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToOccludedOrDreaming$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToOccludedOrDreamingFailSafe", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToOccludedOrDreaming$2(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToAodOrDozing", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToAodOrDozing$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToPrimaryBouncer", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncer$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToDreaming", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToDreaming$1(this, SetsKt__SetsKt.setOf((Object[]) new KeyguardState[]{KeyguardState.AOD, KeyguardState.DOZING}), null), 6);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        CoroutineTracingKt.launchTraced$default(this.applicationScope, "FromLockscreenTransitionInteractor#listenForLockscreenToPrimaryBouncerDragging", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$1(this, ref$ObjectRef, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToPrimaryBouncerDragging$2(this, ref$ObjectRef, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromLockscreenTransitionInteractor#listenForLockscreenToAlternateBouncer", null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToAlternateBouncer$1(this, null), 6);
        listenForTransitionToCamera(this.scope, getKeyguardInteractor());
        if (this.communalSettingsInteractor.isV2FlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromLockscreenTransitionInteractor$listenForLockscreenToGlanceableHubV2$1(this, null), 7);
        }
    }
}
