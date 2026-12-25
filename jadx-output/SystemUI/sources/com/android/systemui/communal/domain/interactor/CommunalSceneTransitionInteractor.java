package com.android.systemui.communal.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.data.repository.CommunalSceneTransitionRepository;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CommunalSceneTransitionInteractor implements CoreStartable, CommunalSceneInteractor.OnSceneAboutToChangeListener {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "CommunalSceneTransitionInteractor";
    private final CoroutineScope applicationScope;
    private UUID currentTransitionId;
    private final InternalKeyguardTransitionInteractor internalTransitionInteractor;
    private final Logger logger;
    private final CoroutineDispatcher mainImmediateDispatcher;
    private final StateFlow nextKeyguardState;
    private final Flow nextKeyguardStateInternal;
    private Job progressJob;
    private final CommunalSceneTransitionRepository repository;
    private final CommunalSceneInteractor sceneInteractor;
    private final CommunalSettingsInteractor settingsInteractor;
    private final KeyguardTransitionInteractor transitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$collectProgress$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $isReversed;
        final /* synthetic */ ObservableTransitionState.Transition $transition;
        int label;
        final /* synthetic */ CommunalSceneTransitionInteractor this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$collectProgress$1$1, reason: invalid class name and collision with other inner class name */
        public final class C01591 implements FlowCollector {
            public /* synthetic */ boolean $isReversed;
            public /* synthetic */ CommunalSceneTransitionInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                float fFloatValue = ((Number) obj).floatValue();
                if (this.$isReversed) {
                    fFloatValue = 1.0f - fFloatValue;
                }
                Object objAccess$updateProgress = CommunalSceneTransitionInteractor.access$updateProgress(this.this$0, fFloatValue, continuation);
                return objAccess$updateProgress == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAccess$updateProgress : Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ObservableTransitionState.Transition transition, boolean z, CommunalSceneTransitionInteractor communalSceneTransitionInteractor, Continuation continuation) {
            super(2, continuation);
            this.$transition = transition;
            this.$isReversed = z;
            this.this$0 = communalSceneTransitionInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$transition, this.$isReversed, this.this$0, continuation);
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
                Flow progress = this.$transition.getProgress();
                boolean z = this.$isReversed;
                CommunalSceneTransitionInteractor communalSceneTransitionInteractor = this.this$0;
                C01591 c01591 = new C01591();
                c01591.$isReversed = z;
                c01591.this$0 = communalSceneTransitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (progress.collect(c01591, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12761 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C12761(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunalSceneTransitionInteractor.this.finishCurrentTransition(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12771 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C12771(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunalSceneTransitionInteractor.this.finishReversedTransitionTo(null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C12781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C12781(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunalSceneTransitionInteractor.this.startTransition(null, null, this);
        }
    }

    public CommunalSceneTransitionInteractor(KeyguardTransitionInteractor keyguardTransitionInteractor, InternalKeyguardTransitionInteractor internalKeyguardTransitionInteractor, CommunalSettingsInteractor communalSettingsInteractor, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CommunalSceneInteractor communalSceneInteractor, CommunalSceneTransitionRepository communalSceneTransitionRepository, PowerInteractor powerInteractor, KeyguardInteractor keyguardInteractor, LogBuffer logBuffer) {
        this.transitionInteractor = keyguardTransitionInteractor;
        this.internalTransitionInteractor = internalKeyguardTransitionInteractor;
        this.settingsInteractor = communalSettingsInteractor;
        this.applicationScope = coroutineScope;
        this.mainImmediateDispatcher = coroutineDispatcher;
        this.sceneInteractor = communalSceneInteractor;
        this.repository = communalSceneTransitionRepository;
        this.logger = new Logger(logBuffer, TAG);
        Flow flowFilterNotNull = FlowKt.filterNotNull(FlowKt.combine(powerInteractor.isAsleep(), keyguardInteractor.isDreamingWithOverlay(), keyguardInteractor.isKeyguardOccluded(), FlowKt.onStart(keyguardInteractor.isKeyguardGoingAway(), new CommunalSceneTransitionInteractor$nextKeyguardStateInternal$1(2, null)), keyguardInteractor.isKeyguardShowing(), new CommunalSceneTransitionInteractor$nextKeyguardStateInternal$2(keyguardInteractor, null)));
        this.nextKeyguardStateInternal = flowFilterNotNull;
        this.nextKeyguardState = FlowKt.stateIn(FlowKt.combine(communalSceneTransitionRepository.getNextLockscreenTargetState(), FlowKt.onStart(flowFilterNotNull, new CommunalSceneTransitionInteractor$nextKeyguardState$1(2, null)), new CommunalSceneTransitionInteractor$nextKeyguardState$2(3, null)), coroutineScope, SharingStarted.Companion.getEagerly(), KeyguardState.LOCKSCREEN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ac, code lost:
    
        if (r8.finishCurrentTransition("transition finished", r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ee, code lost:
    
        if (r8.transitionKtfTo(r11, "snap to a new state without transition", r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0116, code lost:
    
        if (r8.finishCurrentTransition("previous transition is reversed", r0) == r1) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$handleIdle(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor r8, com.android.compose.animation.scene.ObservableTransitionState r9, com.android.compose.animation.scene.ObservableTransitionState.Idle r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.access$handleIdle(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor, com.android.compose.animation.scene.ObservableTransitionState, com.android.compose.animation.scene.ObservableTransitionState$Idle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00fd, code lost:
    
        if (r12.startReversedTransitionToState(r2, "reverse to the next keyguard state", r0) == r1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0133, code lost:
    
        if (r12.startReversedTransitionToState(r2, "reverse to hub", r0) == r1) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0176 A[PHI: r13 r14
  0x0176: PHI (r13v20 com.android.compose.animation.scene.ObservableTransitionState) = 
  (r13v0 com.android.compose.animation.scene.ObservableTransitionState)
  (r13v0 com.android.compose.animation.scene.ObservableTransitionState)
  (r13v32 com.android.compose.animation.scene.ObservableTransitionState)
 binds: [B:47:0x014f, B:49:0x0172, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]
  0x0176: PHI (r14v7 com.android.compose.animation.scene.ObservableTransitionState$Transition) = 
  (r14v0 com.android.compose.animation.scene.ObservableTransitionState$Transition)
  (r14v0 com.android.compose.animation.scene.ObservableTransitionState$Transition)
  (r14v9 com.android.compose.animation.scene.ObservableTransitionState$Transition)
 binds: [B:47:0x014f, B:49:0x0172, B:15:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$handleTransition(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor r12, com.android.compose.animation.scene.ObservableTransitionState r13, com.android.compose.animation.scene.ObservableTransitionState.Transition r14, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.access$handleTransition(com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor, com.android.compose.animation.scene.ObservableTransitionState, com.android.compose.animation.scene.ObservableTransitionState$Transition, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object access$updateProgress(CommunalSceneTransitionInteractor communalSceneTransitionInteractor, float f, Continuation continuation) {
        Object objUpdateTransition;
        UUID uuid = communalSceneTransitionInteractor.currentTransitionId;
        return (uuid != null && (objUpdateTransition = communalSceneTransitionInteractor.internalTransitionInteractor.updateTransition(uuid, RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f), TransitionState.RUNNING, continuation)) == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objUpdateTransition : Unit.INSTANCE;
    }

    private final KeyguardState getCurrentToState() {
        return this.internalTransitionInteractor.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo();
    }

    public final void collectProgress(ObservableTransitionState.Transition transition, boolean z) {
        Job job = this.progressJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.progressJob = CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneTransitionInteractor#collectProgress", this.mainImmediateDispatcher, null, new AnonymousClass1(transition, z, this, null), 4);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishCurrentTransition(java.lang.String r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C12761
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C12761) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishCurrentTransition$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r9 = r0.L$0
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L77
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.UUID r10 = r8.currentTransitionId
            if (r10 != 0) goto L3e
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L3e:
            com.android.systemui.log.core.Logger r10 = r8.logger
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0 r2 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0
            r2.<init>(r4)
            com.android.systemui.log.core.LogLevel r5 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.log.core.MessageBuffer r6 = r10.getBuffer()
            java.lang.String r7 = r10.getTag()
            com.android.systemui.log.core.LogMessage r2 = r6.obtain(r7, r5, r2, r3)
            r2.setStr1(r9)
            com.android.systemui.log.core.MessageBuffer r10 = r10.getBuffer()
            r10.commit(r2)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r10 = r8.internalTransitionInteractor
            java.util.UUID r2 = r8.currentTransitionId
            r2.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r3 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r9
            r0.label = r4
            r9 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r9 = r10.updateTransition(r2, r9, r3, r0)
            if (r9 != r1) goto L77
            return r1
        L77:
            r8.resetTransitionData()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.finishCurrentTransition(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a9, code lost:
    
        if (r14.updateTransition(r2, 1.0f, r4, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object finishReversedTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState r12, java.lang.String r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C12771
            if (r0 == 0) goto L13
            r0 = r14
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C12771) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$finishReversedTransitionTo$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L52
            if (r2 == r4) goto L40
            if (r2 != r3) goto L39
            java.lang.Object r12 = r0.L$2
            com.android.systemui.keyguard.shared.model.TransitionInfo r12 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r12
            java.lang.Object r12 = r0.L$1
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r12 = r0.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r12 = (com.android.systemui.keyguard.shared.model.KeyguardState) r12
            kotlin.ResultKt.throwOnFailure(r14)
            goto Lac
        L39:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L40:
            java.lang.Object r12 = r0.L$2
            com.android.systemui.keyguard.shared.model.TransitionInfo r12 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r12
            java.lang.Object r13 = r0.L$1
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r2 = r0.L$0
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = (com.android.systemui.keyguard.shared.model.KeyguardState) r2
            kotlin.ResultKt.throwOnFailure(r14)
            r5 = r12
            r12 = r2
            goto L86
        L52:
            kotlin.ResultKt.throwOnFailure(r14)
            com.android.systemui.keyguard.shared.model.TransitionInfo r5 = new com.android.systemui.keyguard.shared.model.TransitionInfo
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r14 = r11.internalTransitionInteractor
            com.android.systemui.keyguard.shared.model.TransitionInfo r14 = r14.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.keyguard.shared.model.KeyguardState r7 = r14.getTo()
            r9 = 0
            com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r10 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.REVERSE
            java.lang.String r6 = "CommunalSceneTransitionInteractor"
            r8 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$1 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r12
            r0.label = r4
            java.lang.Object r12 = r11.startTransition(r5, r13, r0)
            if (r12 != r1) goto L85
            goto Lab
        L85:
            r12 = r8
        L86:
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r14 = r11.internalTransitionInteractor
            java.util.UUID r2 = r11.currentTransitionId
            r2.getClass()
            com.android.systemui.keyguard.shared.model.TransitionState r4 = com.android.systemui.keyguard.shared.model.TransitionState.FINISHED
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$0 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$1 = r12
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r12
            r0.label = r3
            r12 = 1065353216(0x3f800000, float:1.0)
            java.lang.Object r12 = r14.updateTransition(r2, r12, r4, r0)
            if (r12 != r1) goto Lac
        Lab:
            return r1
        Lac:
            r11.resetTransitionData()
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.finishReversedTransitionTo(com.android.systemui.keyguard.shared.model.KeyguardState, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final InternalKeyguardTransitionInteractor getInternalTransitionInteractor() {
        return this.internalTransitionInteractor;
    }

    public final KeyguardTransitionInteractor getTransitionInteractor() {
        return this.transitionInteractor;
    }

    @Override // com.android.systemui.communal.domain.interactor.CommunalSceneInteractor.OnSceneAboutToChangeListener
    public void onSceneAboutToChange(SceneKey sceneKey, KeyguardState keyguardState) {
        if (!Intrinsics.areEqual(sceneKey, CommunalScenes.Blank) || keyguardState == null) {
            return;
        }
        this.repository.getNextLockscreenTargetState().setValue(keyguardState);
    }

    public final void resetTransitionData() {
        Job job = this.progressJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.progressJob = null;
        this.currentTransitionId = null;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.settingsInteractor.isCommunalFlagEnabled()) {
            this.sceneInteractor.registerSceneStateProcessor(this);
            CoroutineTracingKt.launchTraced$default(this.applicationScope, "CommunalSceneTransitionInteractor#listenForSceneTransitionProgress", this.mainImmediateDispatcher, null, new CommunalSceneTransitionInteractor$listenForSceneTransitionProgress$1(this, null), 4);
        }
    }

    public final Object startReversedTransitionToState(KeyguardState keyguardState, String str, Continuation continuation) {
        Object objStartTransition = startTransition(new TransitionInfo(TAG, this.internalTransitionInteractor.currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo(), keyguardState, null, TransitionModeOnCanceled.REVERSE), str, (ContinuationImpl) continuation);
        return objStartTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartTransition : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo r9, java.lang.String r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C12781
            if (r0 == 0) goto L13
            r0 = r11
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1 r0 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.C12781) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1 r0 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$startTransition$1
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r8 = r0.L$2
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor r8 = (com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor) r8
            java.lang.Object r9 = r0.L$1
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r9 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r9 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r9
            kotlin.ResultKt.throwOnFailure(r11)
            goto L95
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r3
        L3c:
            kotlin.ResultKt.throwOnFailure(r11)
            java.util.UUID r11 = r8.currentTransitionId
            if (r11 == 0) goto L46
            r8.resetTransitionData()
        L46:
            com.android.systemui.log.core.Logger r11 = r8.logger
            com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0 r2 = new com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor$$ExternalSyntheticLambda0
            r5 = 0
            r2.<init>(r5)
            com.android.systemui.log.core.LogLevel r5 = com.android.systemui.log.core.LogLevel.INFO
            com.android.systemui.log.core.MessageBuffer r6 = r11.getBuffer()
            java.lang.String r7 = r11.getTag()
            com.android.systemui.log.core.LogMessage r2 = r6.obtain(r7, r5, r2, r3)
            com.android.systemui.keyguard.shared.model.KeyguardState r3 = r9.getFrom()
            java.lang.String r3 = r3.name()
            r2.setStr1(r3)
            com.android.systemui.keyguard.shared.model.KeyguardState r3 = r9.getTo()
            java.lang.String r3 = r3.name()
            r2.setStr2(r3)
            r2.setStr3(r10)
            com.android.systemui.log.core.MessageBuffer r11 = r11.getBuffer()
            r11.commit(r2)
            com.android.systemui.keyguard.domain.interactor.InternalKeyguardTransitionInteractor r11 = r8.internalTransitionInteractor
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r2
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$1 = r10
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r11 = r11.startTransition(r9, r0)
            if (r11 != r1) goto L95
            return r1
        L95:
            java.util.UUID r11 = (java.util.UUID) r11
            r8.currentTransitionId = r11
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.domain.interactor.CommunalSceneTransitionInteractor.startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object transitionKtfTo(KeyguardState keyguardState, String str, ContinuationImpl continuationImpl) {
        TransitionStep transitionStep = (TransitionStep) this.transitionInteractor.getTransitionState().getValue();
        if (transitionStep.isFinishedIn(keyguardState)) {
            resetTransitionData();
            return Unit.INSTANCE;
        }
        if (TransitionStep.isTransitioning$default(transitionStep, keyguardState, 1)) {
            Object objFinishCurrentTransition = finishCurrentTransition(str, continuationImpl);
            return objFinishCurrentTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinishCurrentTransition : Unit.INSTANCE;
        }
        Object objFinishReversedTransitionTo = finishReversedTransitionTo(keyguardState, str, continuationImpl);
        return objFinishReversedTransitionTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objFinishReversedTransitionTo : Unit.INSTANCE;
    }
}
