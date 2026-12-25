package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FromGlanceableHubTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    public static final String TAG = "FromGlanceableHubTransitionInteractor";
    public static final long TO_AOD_DURATION;
    public static final long TO_BOUNCER_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final CoroutineScope scope;
    private final KeyguardTransitionRepository transitionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getDEFAULT_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5984getDEFAULT_DURATIONUwyO8pc() {
            return FromGlanceableHubTransitionInteractor.DEFAULT_DURATION;
        }

        /* renamed from: getTO_AOD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5985getTO_AOD_DURATIONUwyO8pc() {
            return FromGlanceableHubTransitionInteractor.TO_AOD_DURATION;
        }

        /* renamed from: getTO_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5986getTO_BOUNCER_DURATIONUwyO8pc() {
            return FromGlanceableHubTransitionInteractor.TO_BOUNCER_DURATION;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5987getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromGlanceableHubTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_OCCLUDED_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5988getTO_OCCLUDED_DURATIONUwyO8pc() {
            return FromGlanceableHubTransitionInteractor.TO_OCCLUDED_DURATION;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        DEFAULT_DURATION = DurationKt.toDuration(400, durationUnit);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
        TO_BOUNCER_DURATION = DurationKt.toDuration(400, durationUnit);
        TO_OCCLUDED_DURATION = DurationKt.toDuration(450, durationUnit);
        TO_AOD_DURATION = DurationKt.toDuration(500, durationUnit);
    }

    public FromGlanceableHubTransitionInteractor(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, CommunalSettingsInteractor communalSettingsInteractor, KeyguardInteractor keyguardInteractor, CommunalSceneInteractor communalSceneInteractor, KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor) {
        super(KeyguardState.GLANCEABLE_HUB, keyguardTransitionInteractor, coroutineDispatcher, coroutineDispatcher2, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.scope = coroutineScope;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        long j = TO_BOUNCER_DURATION;
        if (iOrdinal != 4 && iOrdinal != 5) {
            j = iOrdinal != 6 ? iOrdinal != 10 ? DEFAULT_DURATION : TO_OCCLUDED_DURATION : TO_LOCKSCREEN_DURATION;
        }
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(j));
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
        if (this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToAodOrDozing$1(this, null), 7);
            CoroutineTracingKt.launchTraced$default(this.scope, "FromGlanceableHubTransitionInteractor#listenForHubToPrimaryBouncer", null, null, new FromGlanceableHubTransitionInteractor$listenForHubToPrimaryBouncer$1(this, null), 6);
            CoroutineTracingKt.launchTraced$default(this.scope, "FromGlanceableHubTransitionInteractor#listenForHubToAlternateBouncer", null, null, new FromGlanceableHubTransitionInteractor$listenForHubToAlternateBouncer$1(this, null), 6);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToOccluded$2(this, null), 7);
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToGone$1(this, null), 7);
            if (this.communalSettingsInteractor.isV2FlagEnabled()) {
                CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromGlanceableHubTransitionInteractor$listenForHubToDreaming$1(this, null), 7);
            }
        }
    }
}
