package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import android.app.DreamManager;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.coui.appcompat.lockview.COUINumericKeyboard;
import dagger.Lazy;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class FromDozingTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    public static final String TAG = "FromDozingTransitionInteractor";
    public static final long TO_DREAMING_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_OCCLUDED_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final DreamManager dreamManager;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final KeyguardEnabledInteractor keyguardEnabledInteractor;
    private final KeyguardStateController keyguardStateController;
    private final Lazy kgdTransitionInteractorEx;
    private final CoroutineScope scope;
    private final KeyguardTransitionRepository transitionRepository;
    private final KeyguardWakeDirectlyToGoneInteractor wakeToGoneInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final boolean getDEBUG() {
            Companion companion = FromDozingTransitionInteractor.Companion;
            return false;
        }

        /* renamed from: getTO_DREAMING_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5973getTO_DREAMING_DURATIONUwyO8pc() {
            return FromDozingTransitionInteractor.TO_DREAMING_DURATION;
        }

        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5974getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return FromDozingTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        }

        /* renamed from: getTO_GONE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5975getTO_GONE_DURATIONUwyO8pc() {
            return FromDozingTransitionInteractor.TO_GONE_DURATION;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5976getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromDozingTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_OCCLUDED_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5977getTO_OCCLUDED_DURATIONUwyO8pc() {
            return FromDozingTransitionInteractor.TO_OCCLUDED_DURATION;
        }

        /* renamed from: getTO_PRIMARY_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5978getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc() {
            return FromDozingTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        DEFAULT_DURATION = duration;
        TO_DREAMING_DURATION = DurationKt.toDuration(300, durationUnit);
        TO_GLANCEABLE_HUB_DURATION = duration;
        TO_GONE_DURATION = duration;
        TO_LOCKSCREEN_DURATION = duration;
        TO_OCCLUDED_DURATION = DurationKt.toDuration(COUINumericKeyboard.FONT_VARIATION_DEFAULT, durationUnit);
        TO_PRIMARY_BOUNCER_DURATION = duration;
    }

    public FromDozingTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, PowerInteractor powerInteractor, CommunalInteractor communalInteractor, CommunalSettingsInteractor communalSettingsInteractor, CommunalSceneInteractor communalSceneInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor, KeyguardWakeDirectlyToGoneInteractor keyguardWakeDirectlyToGoneInteractor, DreamManager dreamManager, Lazy lazy, KeyguardStateController keyguardStateController) {
        super(KeyguardState.DOZING, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.keyguardEnabledInteractor = keyguardEnabledInteractor;
        this.wakeToGoneInteractor = keyguardWakeDirectlyToGoneInteractor;
        this.dreamManager = dreamManager;
        this.kgdTransitionInteractorEx = lazy;
        this.keyguardStateController = keyguardStateController;
    }

    public static final boolean access$canDismissLockscreen(FromDozingTransitionInteractor fromDozingTransitionInteractor) {
        return !((Boolean) fromDozingTransitionInteractor.getKeyguardInteractor().isKeyguardShowing().getValue()).booleanValue() && ((Boolean) fromDozingTransitionInteractor.getKeyguardInteractor().isKeyguardDismissible().getValue()).booleanValue();
    }

    public static final boolean access$shouldTransitionToCommunal(FromDozingTransitionInteractor fromDozingTransitionInteractor, boolean z) {
        return !fromDozingTransitionInteractor.communalSettingsInteractor.isV2FlagEnabled() && z && fromDozingTransitionInteractor.dreamManager.canStartDreaming(false);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(iOrdinal != 2 ? iOrdinal != 10 ? iOrdinal != 5 ? iOrdinal != 6 ? iOrdinal != 7 ? iOrdinal != 8 ? DEFAULT_DURATION : TO_GONE_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION : TO_PRIMARY_BOUNCER_DURATION : TO_OCCLUDED_DURATION : TO_DREAMING_DURATION));
        return valueAnimator;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public InternalKeyguardTransitionInteractor getInternalTransitionInteractor() {
        return this.internalTransitionInteractor;
    }

    public final KeyguardEnabledInteractor getKeyguardEnabledInteractor() {
        return this.keyguardEnabledInteractor;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public KeyguardTransitionRepository getTransitionRepository() {
        return this.transitionRepository;
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDozingTransitionInteractor$listenForDozingToAny$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDozingTransitionInteractor$listenForDozingToGoneViaBiometrics$1(this, null), 7);
        listenForTransitionToCamera(this.scope, getKeyguardInteractor());
    }
}
