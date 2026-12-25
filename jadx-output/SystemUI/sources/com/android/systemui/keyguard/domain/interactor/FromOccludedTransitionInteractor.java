package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.shared.model.CommunalTransitionKeys;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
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
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FromOccludedTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    public static final String TAG = "FromOccludedTransitionInteractor";
    public static final long TO_ALTERNATE_BOUNCER_DURATION;
    public static final long TO_AOD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final CoroutineScope scope;
    private final KeyguardTransitionRepository transitionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getTO_ALTERNATE_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6003getTO_ALTERNATE_BOUNCER_DURATIONUwyO8pc() {
            return FromOccludedTransitionInteractor.TO_ALTERNATE_BOUNCER_DURATION;
        }

        /* renamed from: getTO_AOD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6004getTO_AOD_DURATIONUwyO8pc() {
            return FromOccludedTransitionInteractor.TO_AOD_DURATION;
        }

        /* renamed from: getTO_DOZING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6005getTO_DOZING_DURATIONUwyO8pc() {
            return FromOccludedTransitionInteractor.TO_DOZING_DURATION;
        }

        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6006getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return FromOccludedTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6007getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromOccludedTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_PRIMARY_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m6008getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc() {
            return FromOccludedTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[KeyguardState.values().length];
            try {
                KeyguardState.Companion companion = KeyguardState.Companion;
                iArr[4] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                KeyguardState.Companion companion2 = KeyguardState.Companion;
                iArr[7] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                KeyguardState.Companion companion3 = KeyguardState.Companion;
                iArr[6] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromOccludedTransitionInteractor$dismissFromOccluded$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromOccludedTransitionInteractor.this.new AnonymousClass1(continuation);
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
                FromOccludedTransitionInteractor fromOccludedTransitionInteractor = FromOccludedTransitionInteractor.this;
                KeyguardState keyguardState = KeyguardState.GONE;
                this.label = 1;
                if (TransitionInteractor.startTransitionTo$default(fromOccludedTransitionInteractor, keyguardState, null, null, "Dismiss from occluded", this, 6) == coroutine_suspended) {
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
        long duration = DurationKt.toDuration(500, durationUnit);
        DEFAULT_DURATION = duration;
        TO_ALTERNATE_BOUNCER_DURATION = duration;
        TO_PRIMARY_BOUNCER_DURATION = duration;
        TO_AOD_DURATION = duration;
        TO_DOZING_DURATION = duration;
        TO_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(250, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(933, durationUnit);
    }

    public FromOccludedTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, CommunalInteractor communalInteractor, CommunalSceneInteractor communalSceneInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor) {
        super(KeyguardState.OCCLUDED, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
    }

    public static final Object access$startTransitionToLockscreenOrHub(FromOccludedTransitionInteractor fromOccludedTransitionInteractor, boolean z, boolean z2, Continuation continuation) {
        fromOccludedTransitionInteractor.getClass();
        if (z || z2) {
            CommunalSceneInteractor.changeScene$default(fromOccludedTransitionInteractor.communalSceneInteractor, CommunalScenes.Communal, "occluded to hub", CommunalTransitionKeys.INSTANCE.getSimpleFade(), null, 8);
            return Unit.INSTANCE;
        }
        Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(fromOccludedTransitionInteractor, KeyguardState.LOCKSCREEN, null, null, null, continuation, 14);
        return objStartTransitionTo$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartTransitionTo$default : Unit.INSTANCE;
    }

    public final void dismissFromOccluded() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(WhenMappings.$EnumSwitchMapping$0[keyguardState.ordinal()] == 1 ? Interpolators.FAST_OUT_SLOW_IN : Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(iOrdinal != 4 ? iOrdinal != 6 ? iOrdinal != 7 ? DEFAULT_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION : TO_ALTERNATE_BOUNCER_DURATION));
        return valueAnimator;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public InternalKeyguardTransitionInteractor getInternalTransitionInteractor() {
        return this.internalTransitionInteractor;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public KeyguardTransitionRepository getTransitionRepository() {
        return this.transitionRepository;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromOccludedTransitionInteractor$listenForOccludedToLockscreenOrHub$2(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromOccludedTransitionInteractor$listenForOccludedToDreaming$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromOccludedTransitionInteractor$listenForOccludedToAsleep$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromOccludedTransitionInteractor$listenForOccludedToGone$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromOccludedTransitionInteractor$listenForOccludedToAlternateBouncer$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromOccludedTransitionInteractor$listenForOccludedToPrimaryBouncer$1(this, null), 7);
    }
}
