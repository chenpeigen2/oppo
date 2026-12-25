package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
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
public final class FromGoneTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    public static final long IS_DREAMING_DEBOUNCE_DURATION;
    private static final String TAG = "FromGoneTransitionInteractor";
    public static final long TO_AOD_DURATION;
    public static final long TO_DOZING_DURATION;
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor;
    private final CoroutineScope scope;
    private final KeyguardTransitionRepository transitionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getTO_AOD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5989getTO_AOD_DURATIONUwyO8pc() {
            return FromGoneTransitionInteractor.TO_AOD_DURATION;
        }

        /* renamed from: getTO_DOZING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5990getTO_DOZING_DURATIONUwyO8pc() {
            return FromGoneTransitionInteractor.TO_DOZING_DURATION;
        }

        /* renamed from: getTO_DREAMING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5991getTO_DREAMING_DURATIONUwyO8pc() {
            return FromGoneTransitionInteractor.TO_DREAMING_DURATION;
        }

        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5992getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return FromGoneTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5993getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromGoneTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_OCCLUDED_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5994getTO_OCCLUDED_DURATIONUwyO8pc() {
            return FromGoneTransitionInteractor.TO_OCCLUDED_DURATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromGoneTransitionInteractor$showKeyguard$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromGoneTransitionInteractor.this.new AnonymousClass1(continuation);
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
                FromGoneTransitionInteractor fromGoneTransitionInteractor = FromGoneTransitionInteractor.this;
                KeyguardState keyguardState = KeyguardState.LOCKSCREEN;
                this.label = 1;
                if (TransitionInteractor.startTransitionTo$default(fromGoneTransitionInteractor, keyguardState, null, null, "showKeyguard()", this, 6) == coroutine_suspended) {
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
        TO_AOD_DURATION = DurationKt.toDuration(1300, durationUnit);
        TO_DOZING_DURATION = DurationKt.toDuration(933, durationUnit);
        TO_DREAMING_DURATION = DurationKt.toDuration(933, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(300, durationUnit);
        TO_GLANCEABLE_HUB_DURATION = duration;
        TO_OCCLUDED_DURATION = DurationKt.toDuration(100, durationUnit);
        IS_DREAMING_DEBOUNCE_DURATION = DurationKt.toDuration(100, durationUnit);
    }

    public FromGoneTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, CommunalSceneInteractor communalSceneInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, KeyguardShowWhileAwakeInteractor keyguardShowWhileAwakeInteractor) {
        super(KeyguardState.GONE, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalSceneInteractor = communalSceneInteractor;
        this.keyguardShowWhileAwakeInteractor = keyguardShowWhileAwakeInteractor;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 6 ? iOrdinal != 7 ? iOrdinal != 10 ? DEFAULT_DURATION : TO_OCCLUDED_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION : TO_AOD_DURATION : TO_DREAMING_DURATION : TO_DOZING_DURATION));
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

    public final void showKeyguard() {
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#showKeyguard", null, null, new AnonymousClass1(null), 6);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToAodOrDozing", null, null, new FromGoneTransitionInteractor$listenForGoneToAodOrDozing$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToDreaming", null, null, new FromGoneTransitionInteractor$listenForGoneToDreaming$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToLockscreenOrHubOrOccluded", null, null, new FromGoneTransitionInteractor$listenForGoneToLockscreenOrHubOrOccluded$2(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromGoneTransitionInteractor#listenForGoneToOccluded", null, null, new FromGoneTransitionInteractor$listenForGoneToOccluded$1(this, null), 6);
    }
}
