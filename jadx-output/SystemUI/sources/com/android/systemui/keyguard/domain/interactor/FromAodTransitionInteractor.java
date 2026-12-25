package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.deviceentry.data.repository.DeviceEntryRepository;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FromAodTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    private static final String TAG = "FromAodTransitionInteractor";
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final DeviceEntryRepository deviceEntryRepository;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final CoroutineScope scope;
    private final KeyguardTransitionRepository transitionRepository;
    private final KeyguardWakeDirectlyToGoneInteractor wakeToGoneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5968getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return FromAodTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        }

        /* renamed from: getTO_GONE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5969getTO_GONE_DURATIONUwyO8pc() {
            return FromAodTransitionInteractor.TO_GONE_DURATION;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5970getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromAodTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_OCCLUDED_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5971getTO_OCCLUDED_DURATIONUwyO8pc() {
            return FromAodTransitionInteractor.TO_OCCLUDED_DURATION;
        }

        /* renamed from: getTO_PRIMARY_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5972getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc() {
            return FromAodTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        DEFAULT_DURATION = duration;
        TO_GONE_DURATION = duration;
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(500, durationUnit);
        TO_OCCLUDED_DURATION = DurationKt.toDuration(COUINumericKeyboard.FONT_VARIATION_DEFAULT, durationUnit);
        TO_PRIMARY_BOUNCER_DURATION = duration;
        TO_GLANCEABLE_HUB_DURATION = duration;
    }

    public FromAodTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, DeviceEntryRepository deviceEntryRepository, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor) {
        super(KeyguardState.AOD, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.deviceEntryRepository = deviceEntryRepository;
        this.wakeToGoneInteractor = keyguardWakeDirectlyToGoneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(iOrdinal != 5 ? iOrdinal != 6 ? iOrdinal != 8 ? iOrdinal != 10 ? DEFAULT_DURATION : TO_OCCLUDED_DURATION : TO_GONE_DURATION : TO_LOCKSCREEN_DURATION : TO_PRIMARY_BOUNCER_DURATION));
        return valueAnimator;
    }

    public final DeviceEntryRepository getDeviceEntryRepository() {
        return this.deviceEntryRepository;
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
        CoroutineTracingKt.launchTraced$default(this.scope, "FromAodTransitionInteractor#listenForAodToAwake", null, null, new FromAodTransitionInteractor$listenForAodToAwake$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromAodTransitionInteractor#listenForAodToOccluded", null, null, new FromAodTransitionInteractor$listenForAodToOccluded$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "FromAodTransitionInteractor#listenForAodToPrimaryBouncer", null, null, new FromAodTransitionInteractor$listenForAodToPrimaryBouncer$1(this, null), 6);
        listenForTransitionToCamera(this.scope, getKeyguardInteractor());
    }
}
