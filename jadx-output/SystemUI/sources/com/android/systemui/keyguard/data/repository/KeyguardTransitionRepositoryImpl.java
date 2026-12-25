package com.android.systemui.keyguard.data.repository;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.os.SystemProperties;
import android.os.Trace;
import android.util.Log;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.keyguard.shared.transition.KeyguardTransitionAnimationCallback;
import java.util.UUID;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardTransitionRepositoryImpl implements KeyguardTransitionRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardTransitionRepository";

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow _transitions;
    public final int animLevel;
    private AnimatorListenerAdapter animatorListener;
    private volatile TransitionInfo currentTransitionInfo;
    public boolean forceDelayForRaceConditionTest;
    private ValueAnimator lastAnimator;
    private TransitionStep lastStep;
    private final CoroutineDispatcher mainDispatcher;
    private final KeyguardTransitionAnimationCallback transitionCallback;
    private final Flow transitions;
    private UUID updateTransitionId;
    private final Mutex withContextMutex;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$forceFinishCurrentTransition$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardTransitionRepositoryImpl.this.forceFinishCurrentTransition(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$forceFinishCurrentTransition$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            Log.d(KeyguardTransitionRepositoryImpl.TAG, "forceFinishCurrentTransition() - emitting FINISHED early.");
            ValueAnimator valueAnimator = KeyguardTransitionRepositoryImpl.this.lastAnimator;
            if (valueAnimator != null) {
                KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl = KeyguardTransitionRepositoryImpl.this;
                valueAnimator.removeAllListeners();
                valueAnimator.cancel();
                keyguardTransitionRepositoryImpl.emitTransition(new TransitionStep(keyguardTransitionRepositoryImpl.getCurrentTransitionInfo(), 1.0f, TransitionState.RUNNING), false);
                AnimatorListenerAdapter animatorListenerAdapter = keyguardTransitionRepositoryImpl.animatorListener;
                if (animatorListenerAdapter != null) {
                    animatorListenerAdapter.onAnimationEnd(valueAnimator);
                }
            }
            KeyguardTransitionRepositoryImpl.this.withContextMutex.unlock(null);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1, reason: invalid class name and case insensitive filesystem */
    final class C13861 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C13861(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardTransitionRepositoryImpl.this.startTransition(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2, reason: invalid class name and case insensitive filesystem */
    final class C13872 extends SuspendLambda implements Function2 {
        final /* synthetic */ TransitionInfo $info;
        float F$0;
        int I$0;
        int I$1;
        int I$2;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13872(TransitionInfo transitionInfo, Continuation continuation) {
            super(2, continuation);
            this.$info = transitionInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C13872 c13872 = KeyguardTransitionRepositoryImpl.this.new C13872(this.$info, continuation);
            c13872.L$0 = obj;
            return c13872;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13872) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0139  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x018c  */
        /* JADX WARN: Type inference failed for: r15v18 */
        /* JADX WARN: Type inference failed for: r15v7 */
        /* JADX WARN: Type inference failed for: r15v8, types: [int] */
        /* JADX WARN: Type inference failed for: r8v13, types: [com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2$2$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 428
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.C13872.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$1, reason: invalid class name and case insensitive filesystem */
    final class C13881 extends ContinuationImpl {
        float F$0;
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        public C13881(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return KeyguardTransitionRepositoryImpl.this.updateTransition(null, 0.0f, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$2, reason: invalid class name and case insensitive filesystem */
    final class C13892 extends SuspendLambda implements Function2 {
        final /* synthetic */ TransitionState $state;
        final /* synthetic */ UUID $transitionId;
        final /* synthetic */ float $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13892(UUID uuid, float f, TransitionState transitionState, Continuation continuation) {
            super(2, continuation);
            this.$transitionId = uuid;
            this.$value = f;
            this.$state = transitionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionRepositoryImpl.this.new C13892(this.$transitionId, this.$value, this.$state, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13892) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl = KeyguardTransitionRepositoryImpl.this;
                UUID uuid = this.$transitionId;
                float f = this.$value;
                TransitionState transitionState = this.$state;
                this.label = 1;
                if (KeyguardTransitionRepositoryImpl.access$updateTransitionInternal(keyguardTransitionRepositoryImpl, uuid, f, transitionState) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            KeyguardTransitionRepositoryImpl.this.withContextMutex.unlock(null);
            return Unit.INSTANCE;
        }
    }

    public KeyguardTransitionRepositoryImpl(CoroutineDispatcher coroutineDispatcher, KeyguardTransitionAnimationCallback keyguardTransitionAnimationCallback) {
        this.mainDispatcher = coroutineDispatcher;
        this.transitionCallback = keyguardTransitionAnimationCallback;
        MutableSharedFlow mutableSharedFlowTraceAs = FlowExtKt.traceAs(SharedFlowKt.MutableSharedFlow(2, 20, BufferOverflow.DROP_OLDEST), "KTR-transitions");
        this._transitions = mutableSharedFlowTraceAs;
        this.transitions = FlowKt.distinctUntilChanged(mutableSharedFlowTraceAs);
        this.lastStep = new TransitionStep((KeyguardState) null, (KeyguardState) null, 0.0f, (TransitionState) null, 31);
        this.withContextMutex = MutexKt.Mutex(false);
        KeyguardState keyguardState = KeyguardState.OFF;
        this.currentTransitionInfo = new TransitionInfo("", keyguardState, null);
        this.animLevel = SystemProperties.getInt("persist.sys.oplus.anim_level", -1);
        emitTransition(new TransitionStep(keyguardState, keyguardState, 1.0f, TransitionState.FINISHED, 16), false);
    }

    public static final void access$syncCurrentTransitionInfoOnStarted(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, TransitionInfo transitionInfo) {
        if (keyguardTransitionRepositoryImpl.getCurrentTransitionInfo().getFrom() == transitionInfo.getFrom() && keyguardTransitionRepositoryImpl.getCurrentTransitionInfo().getTo() == transitionInfo.getTo()) {
            return;
        }
        Log.w(TAG, "syncCurrentTransitionInfoOnStarted old " + keyguardTransitionRepositoryImpl.getCurrentTransitionInfo() + " new " + transitionInfo);
        keyguardTransitionRepositoryImpl.currentTransitionInfo = transitionInfo;
    }

    public static final Unit access$updateTransitionInternal(KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, UUID uuid, float f, TransitionState transitionState) {
        if (!Intrinsics.areEqual(keyguardTransitionRepositoryImpl.updateTransitionId, uuid)) {
            Log.e(TAG, "Attempting to update with old/invalid transitionId: " + uuid);
            return Unit.INSTANCE;
        }
        if (transitionState == TransitionState.FINISHED || transitionState == TransitionState.CANCELED) {
            keyguardTransitionRepositoryImpl.updateTransitionId = null;
        }
        keyguardTransitionRepositoryImpl.emitTransition(TransitionStep.copy$default(keyguardTransitionRepositoryImpl.lastStep, f, transitionState, 19), true);
        return Unit.INSTANCE;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository
    public Object emitInitialStepsFromOff(KeyguardState keyguardState, boolean z, Continuation continuation) {
        if (z) {
            KeyguardState keyguardState2 = KeyguardState.OFF;
            this.currentTransitionInfo = new TransitionInfo("KeyguardTransitionRepository(boot)", keyguardState, null);
            emitTransition(new TransitionStep(keyguardState2, keyguardState, 0.0f, TransitionState.STARTED, "KeyguardTransitionRepository(boot)"), false);
            emitTransition(new TransitionStep(keyguardState2, keyguardState, 1.0f, TransitionState.FINISHED, "KeyguardTransitionRepository(boot)"), false);
            return Unit.INSTANCE;
        }
        KeyguardState.Companion companion = KeyguardState.Companion;
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(Interpolators.LINEAR);
        valueAnimator.setDuration(933L);
        Object objStartTransition = startTransition(new TransitionInfo("KeyguardTransitionRepository(boot)", keyguardState, valueAnimator), continuation);
        return objStartTransition == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartTransition : Unit.INSTANCE;
    }

    public final void emitTransition(TransitionStep transitionStep, boolean z) {
        if (transitionStep.getTransitionState() != TransitionState.RUNNING) {
            String str = z ? " (manual)" : "";
            String str2 = "Transition: " + transitionStep.getFrom() + " -> " + transitionStep.getTo() + str;
            int iHashCode = str2.hashCode();
            int iOrdinal = transitionStep.getTransitionState().ordinal();
            if (iOrdinal == 0) {
                Trace.beginAsyncSection(str2, iHashCode);
            } else if (iOrdinal == 2 || iOrdinal == 3) {
                Trace.endAsyncSection(str2, iHashCode);
            }
            Log.i(TAG, transitionStep.getTransitionState().name() + " transition: " + transitionStep + str);
        }
        this._transitions.tryEmit(transitionStep);
        this.lastStep = transitionStep;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object forceFinishCurrentTransition(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$forceFinishCurrentTransition$1 r0 = (com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$forceFinishCurrentTransition$1 r0 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$forceFinishCurrentTransition$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L4b
            if (r2 == r5) goto L47
            if (r2 != r3) goto L41
            java.lang.Object r6 = r0.L$4
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$3
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$2
            kotlin.jvm.functions.Function2 r6 = (kotlin.jvm.functions.Function2) r6
            java.lang.Object r6 = r0.L$1
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            java.lang.Object r6 = r0.L$0
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L9c
        L41:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r4
        L47:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L63
        L4b:
            kotlin.ResultKt.throwOnFailure(r7)
            android.animation.ValueAnimator r7 = r6.lastAnimator
            if (r7 == 0) goto L9f
            boolean r7 = r7.isRunning()
            if (r7 != r5) goto L9f
            kotlinx.coroutines.sync.Mutex r7 = r6.withContextMutex
            r0.label = r5
            java.lang.Object r7 = r7.lock(r4, r0)
            if (r7 != r1) goto L63
            goto L9b
        L63:
            kotlinx.coroutines.CoroutineDispatcher r7 = r6.mainDispatcher
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$forceFinishCurrentTransition$2 r2 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$forceFinishCurrentTransition$2
            r2.<init>(r4)
            java.lang.String r6 = "KeyguardTransitionRepository#forceFinishCurrentTransition"
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$2 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$3 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$4 = r6
            r6 = 0
            r0.I$0 = r6
            r0.I$1 = r6
            r0.I$2 = r6
            r0.I$3 = r6
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r6 != r1) goto L9c
        L9b:
            return r1
        L9c:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L9f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.forceFinishCurrentTransition(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final int getAnimLevel() {
        return this.animLevel;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository
    public TransitionInfo getCurrentTransitionInfo() {
        return this.currentTransitionInfo;
    }

    public final TransitionStep getCurrentTransitionStep() {
        return this.lastStep;
    }

    public final boolean getForceDelayForRaceConditionTest() {
        return this.forceDelayForRaceConditionTest;
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository
    public Flow getTransitions() {
        return this.transitions;
    }

    public final void setForceDelayForRaceConditionTest(boolean z) {
        this.forceDelayForRaceConditionTest = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0081 A[PHI: r9
  0x0081: PHI (r9v2 com.android.systemui.keyguard.shared.model.TransitionInfo) = 
  (r9v1 com.android.systemui.keyguard.shared.model.TransitionInfo)
  (r9v1 com.android.systemui.keyguard.shared.model.TransitionInfo)
  (r9v6 com.android.systemui.keyguard.shared.model.TransitionInfo)
 binds: [B:23:0x0072, B:25:0x007e, B:17:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.C13861
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1 r0 = (com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.C13861) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1 r0 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L5e
            if (r2 == r6) goto L56
            if (r2 == r4) goto L4e
            if (r2 != r3) goto L48
            java.lang.Object r8 = r0.L$5
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r8 = r0.L$4
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            java.lang.Object r8 = r0.L$3
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r8 = r0.L$2
            kotlin.coroutines.CoroutineContext r8 = (kotlin.coroutines.CoroutineContext) r8
            java.lang.Object r8 = r0.L$1
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r8 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r8 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r8
            kotlin.ResultKt.throwOnFailure(r10)
            return r10
        L48:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r5
        L4e:
            java.lang.Object r9 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r9 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L81
        L56:
            java.lang.Object r9 = r0.L$0
            com.android.systemui.keyguard.shared.model.TransitionInfo r9 = (com.android.systemui.keyguard.shared.model.TransitionInfo) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L70
        L5e:
            kotlin.ResultKt.throwOnFailure(r10)
            r8.currentTransitionInfo = r9
            kotlinx.coroutines.sync.Mutex r10 = r8.withContextMutex
            r0.L$0 = r9
            r0.label = r6
            java.lang.Object r10 = r10.lock(r5, r0)
            if (r10 != r1) goto L70
            goto Lbf
        L70:
            boolean r10 = r8.forceDelayForRaceConditionTest
            if (r10 == 0) goto L81
            r0.L$0 = r9
            r0.label = r4
            r6 = 50
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.delay(r6, r0)
            if (r10 != r1) goto L81
            goto Lbf
        L81:
            kotlinx.coroutines.CoroutineDispatcher r10 = r8.mainDispatcher
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2 r2 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$startTransition$2
            r2.<init>(r9, r5)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r8
            java.lang.String r8 = "KeyguardTransitionRepository#startTransition"
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$1 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$3 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r0.L$4 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$5 = r8
            r8 = 0
            r0.I$0 = r8
            r0.I$1 = r8
            r0.I$2 = r8
            r0.I$3 = r8
            r0.label = r3
            java.lang.Object r8 = kotlinx.coroutines.BuildersKt.withContext(r10, r2, r0)
            if (r8 != r1) goto Lc0
        Lbf:
            return r1
        Lc0:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.startTransition(com.android.systemui.keyguard.shared.model.TransitionInfo, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository
    public /* bridge */ /* synthetic */ Flow transition(KeyguardState keyguardState, KeyguardState keyguardState2) {
        return super.transition(keyguardState, keyguardState2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00bc, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r12, r5, r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object updateTransition(java.util.UUID r12, float r13, com.android.systemui.keyguard.shared.model.TransitionState r14, kotlin.coroutines.Continuation r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.C13881
            if (r0 == 0) goto L13
            r0 = r15
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$1 r0 = (com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.C13881) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$1 r0 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$1
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L62
            if (r2 == r5) goto L50
            if (r2 != r4) goto L4a
            java.lang.Object r11 = r0.L$6
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r11 = r0.L$5
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
            java.lang.Object r11 = r0.L$4
            kotlin.jvm.functions.Function2 r11 = (kotlin.jvm.functions.Function2) r11
            java.lang.Object r11 = r0.L$3
            kotlin.coroutines.CoroutineContext r11 = (kotlin.coroutines.CoroutineContext) r11
            java.lang.Object r11 = r0.L$2
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r11 = r0.L$1
            com.android.systemui.keyguard.shared.model.TransitionState r11 = (com.android.systemui.keyguard.shared.model.TransitionState) r11
            java.lang.Object r11 = r0.L$0
            java.util.UUID r11 = (java.util.UUID) r11
            kotlin.ResultKt.throwOnFailure(r15)
            goto Lbf
        L4a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            return r3
        L50:
            float r13 = r0.F$0
            java.lang.Object r12 = r0.L$1
            r14 = r12
            com.android.systemui.keyguard.shared.model.TransitionState r14 = (com.android.systemui.keyguard.shared.model.TransitionState) r14
            java.lang.Object r12 = r0.L$0
            java.util.UUID r12 = (java.util.UUID) r12
            kotlin.ResultKt.throwOnFailure(r15)
        L5e:
            r7 = r12
            r8 = r13
            r9 = r14
            goto L76
        L62:
            kotlin.ResultKt.throwOnFailure(r15)
            kotlinx.coroutines.sync.Mutex r15 = r11.withContextMutex
            r0.L$0 = r12
            r0.L$1 = r14
            r0.F$0 = r13
            r0.label = r5
            java.lang.Object r15 = r15.lock(r3, r0)
            if (r15 != r1) goto L5e
            goto Lbe
        L76:
            kotlinx.coroutines.CoroutineDispatcher r12 = r11.mainDispatcher
            com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$2 r5 = new com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl$updateTransition$2
            r10 = 0
            r6 = r11
            r5.<init>(r7, r8, r9, r10)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$1 = r11
            java.lang.String r11 = "KeyguardTransitionRepository#updateTransition"
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r0.L$2 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$3 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$4 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)
            r0.L$5 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$6 = r11
            r0.F$0 = r8
            r11 = 0
            r0.I$0 = r11
            r0.I$1 = r11
            r0.I$2 = r11
            r0.I$3 = r11
            r0.label = r4
            java.lang.Object r11 = kotlinx.coroutines.BuildersKt.withContext(r12, r5, r0)
            if (r11 != r1) goto Lbf
        Lbe:
            return r1
        Lbf:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl.updateTransition(java.util.UUID, float, com.android.systemui.keyguard.shared.model.TransitionState, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
