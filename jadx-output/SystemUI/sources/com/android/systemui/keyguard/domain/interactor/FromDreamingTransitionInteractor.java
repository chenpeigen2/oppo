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
public final class FromDreamingTransitionInteractor extends TransitionInteractor {
    public static final Companion Companion = new Companion();
    public static final long DEFAULT_DURATION;
    public static final String TAG = "FromDreamingTransitionInteractor";
    public static final long TO_AOD_DURATION;
    public static final long TO_GLANCEABLE_HUB_DURATION;
    public static final long TO_GONE_DURATION;
    public static final long TO_LOCKSCREEN_DURATION;
    public static final long TO_PRIMARY_BOUNCER_DURATION;
    private final CommunalInteractor communalInteractor;
    private final CommunalSceneInteractor communalSceneInteractor;
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final DreamManager dreamManager;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final CoroutineScope scope;
    private final KeyguardTransitionRepository transitionRepository;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        /* renamed from: getTO_AOD_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5979getTO_AOD_DURATIONUwyO8pc() {
            return FromDreamingTransitionInteractor.TO_AOD_DURATION;
        }

        /* renamed from: getTO_GLANCEABLE_HUB_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5980getTO_GLANCEABLE_HUB_DURATIONUwyO8pc() {
            return FromDreamingTransitionInteractor.TO_GLANCEABLE_HUB_DURATION;
        }

        /* renamed from: getTO_GONE_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5981getTO_GONE_DURATIONUwyO8pc() {
            return FromDreamingTransitionInteractor.TO_GONE_DURATION;
        }

        /* renamed from: getTO_LOCKSCREEN_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5982getTO_LOCKSCREEN_DURATIONUwyO8pc() {
            return FromDreamingTransitionInteractor.TO_LOCKSCREEN_DURATION;
        }

        /* renamed from: getTO_PRIMARY_BOUNCER_DURATION-UwyO8pc, reason: not valid java name */
        public final long m5983getTO_PRIMARY_BOUNCER_DURATIONUwyO8pc() {
            return FromDreamingTransitionInteractor.TO_PRIMARY_BOUNCER_DURATION;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor$dismissFromDreaming$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromDreamingTransitionInteractor.this.new AnonymousClass1(continuation);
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
                FromDreamingTransitionInteractor fromDreamingTransitionInteractor = FromDreamingTransitionInteractor.this;
                KeyguardState keyguardState = KeyguardState.GONE;
                this.label = 1;
                if (TransitionInteractor.startTransitionTo$default(fromDreamingTransitionInteractor, keyguardState, null, null, "Dismiss from dreaming", this, 6) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor$startTransitionFromDream$1, reason: invalid class name and case insensitive filesystem */
    final class C13961 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $openHub;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13961(boolean z, Continuation continuation) {
            super(2, continuation);
            this.$openHub = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FromDreamingTransitionInteractor.this.new C13961(this.$openHub, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13961) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
        
            if (r13 == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a2, code lost:
        
            if (r13 == r0) goto L28;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r12.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1a
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r13)
                goto La5
            L14:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r12)
                return r2
            L1a:
                kotlin.ResultKt.throwOnFailure(r13)
                goto L91
            L1f:
                kotlin.ResultKt.throwOnFailure(r13)
                com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor r13 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.this
                com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r13 = r13.getTransitionInteractor()
                kotlinx.coroutines.flow.StateFlow r13 = r13.getStartedKeyguardTransitionStep()
                java.lang.Object r13 = r13.getValue()
                com.android.systemui.keyguard.shared.model.TransitionStep r13 = (com.android.systemui.keyguard.shared.model.TransitionStep) r13
                com.android.systemui.keyguard.shared.model.KeyguardState r13 = r13.getTo()
                com.android.systemui.keyguard.shared.model.KeyguardState r1 = com.android.systemui.keyguard.shared.model.KeyguardState.DREAMING
                if (r13 != r1) goto La7
                com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor r13 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.this
                com.android.systemui.power.domain.interactor.PowerInteractor r13 = r13.getPowerInteractor()
                kotlinx.coroutines.flow.StateFlow r13 = r13.getDetailedWakefulness()
                java.lang.Object r13 = r13.getValue()
                com.android.systemui.power.shared.model.WakefulnessModel r13 = (com.android.systemui.power.shared.model.WakefulnessModel) r13
                boolean r13 = r13.isAwake()
                if (r13 == 0) goto La7
                boolean r13 = r12.$openHub
                com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor r1 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.this
                if (r13 == 0) goto L78
                com.android.systemui.communal.domain.interactor.CommunalSceneInteractor r5 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.access$getCommunalSceneInteractor$p(r1)
                com.android.compose.animation.scene.SceneKey r6 = com.android.systemui.communal.shared.model.CommunalScenes.Communal
                com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor r12 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.this
                com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor r12 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.access$getCommunalSettingsInteractor$p(r12)
                boolean r12 = r12.isV2FlagEnabled()
                if (r12 == 0) goto L6e
                com.android.systemui.communal.shared.model.CommunalTransitionKeys r12 = com.android.systemui.communal.shared.model.CommunalTransitionKeys.INSTANCE
                com.android.compose.animation.scene.TransitionKey r2 = r12.getFromOccluded()
            L6e:
                r8 = r2
                r9 = 0
                r10 = 8
                java.lang.String r7 = "FromDreamingTransitionInteractor"
                com.android.systemui.communal.domain.interactor.CommunalSceneInteractor.changeScene$default(r5, r6, r7, r8, r9, r10)
                goto La7
            L78:
                boolean r13 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.access$isDismissible(r1)
                com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor r5 = com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.this
                if (r13 == 0) goto L94
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
                r12.label = r4
                r7 = 0
                r8 = 0
                java.lang.String r9 = "Dream has ended and device is dismissible"
                r11 = 6
                r10 = r12
                java.lang.Object r13 = com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto L91
                goto La4
            L91:
                java.util.UUID r13 = (java.util.UUID) r13
                goto La7
            L94:
                r10 = r12
                com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.LOCKSCREEN
                r10.label = r3
                r7 = 0
                r8 = 0
                java.lang.String r9 = "Dream has ended and device is awake"
                r11 = 6
                java.lang.Object r13 = com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r5, r6, r7, r8, r9, r10, r11)
                if (r13 != r0) goto La5
            La4:
                return r0
            La5:
                java.util.UUID r13 = (java.util.UUID) r13
            La7:
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.FromDreamingTransitionInteractor.C13961.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        Duration.Companion companion = Duration.Companion;
        DurationUnit durationUnit = DurationUnit.MILLISECONDS;
        long duration = DurationKt.toDuration(500, durationUnit);
        DEFAULT_DURATION = duration;
        TO_GLANCEABLE_HUB_DURATION = DurationKt.toDuration(1, DurationUnit.SECONDS);
        TO_LOCKSCREEN_DURATION = DurationKt.toDuration(1167, durationUnit);
        TO_AOD_DURATION = DurationKt.toDuration(300, durationUnit);
        TO_GONE_DURATION = duration;
        TO_PRIMARY_BOUNCER_DURATION = duration;
    }

    public FromDreamingTransitionInteractor(KeyguardTransitionRepository keyguardTransitionRepository, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, KeyguardInteractor keyguardInteractor, CommunalInteractor communalInteractor, CommunalSceneInteractor communalSceneInteractor, CommunalSettingsInteractor communalSettingsInteractor, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, DreamManager dreamManager) {
        super(KeyguardState.DREAMING, keyguardTransitionInteractor, coroutineDispatcher2, coroutineDispatcher, powerInteractor, keyguardOcclusionInteractor, keyguardInteractor);
        this.transitionRepository = keyguardTransitionRepository;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.scope = coroutineScope;
        this.communalInteractor = communalInteractor;
        this.communalSceneInteractor = communalSceneInteractor;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.dreamManager = dreamManager;
    }

    public static final boolean access$isDismissible(FromDreamingTransitionInteractor fromDreamingTransitionInteractor) {
        return ((Boolean) fromDreamingTransitionInteractor.getKeyguardInteractor().isKeyguardDismissible().getValue()).booleanValue() && !((Boolean) fromDreamingTransitionInteractor.getKeyguardInteractor().isKeyguardShowing().getValue()).booleanValue();
    }

    public final void dismissFromDreaming() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
    }

    @Override // com.android.systemui.keyguard.domain.interactor.TransitionInteractor
    public ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        int iOrdinal = keyguardState.ordinal();
        valueAnimator.setDuration(Duration.m11083getInWholeMillisecondsimpl(iOrdinal != 6 ? iOrdinal != 7 ? DEFAULT_DURATION : TO_GLANCEABLE_HUB_DURATION : TO_LOCKSCREEN_DURATION));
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
        CoroutineTracingKt.launchTraced$default(this.scope, "FromDreamingTransitionInteractor#listenForDreamingToAlternateBouncer", null, null, new FromDreamingTransitionInteractor$listenForDreamingToAlternateBouncer$1(this, null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToOccludedOrGoneOrLockscreen$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToGoneFromBiometricUnlock$1(this, null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToAodOrDozing$1(this, null), 7);
        listenForTransitionToCamera(this.scope, getKeyguardInteractor());
        if (!this.communalSettingsInteractor.isV2FlagEnabled() && this.communalSettingsInteractor.isCommunalFlagEnabled()) {
            CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToGlanceableHubFromPowerButton$1(this, null), 7);
        }
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new FromDreamingTransitionInteractor$listenForDreamingToPrimaryBouncer$1(this, null), 7);
    }

    public final void startTransitionFromDream(boolean z) {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C13961(z, null), 7);
    }
}
