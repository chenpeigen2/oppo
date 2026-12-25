package com.android.systemui.keyguard.domain.interactor;

import android.animation.ValueAnimator;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class TransitionInteractor {
    private final CoroutineDispatcher bgDispatcher;
    private final KeyguardState fromState;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardOcclusionInteractor keyguardOcclusionInteractor;
    private final CoroutineDispatcher mainDispatcher;
    private final String name;
    private final PowerInteractor powerInteractor;
    private final KeyguardTransitionInteractor transitionInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForSleepTransition$4, reason: invalid class name */
    public final class AnonymousClass4 implements FlowCollector {
        public /* synthetic */ Function1 $modeOnCanceledFromStartedStep;
        public /* synthetic */ TransitionInteractor this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            ((Boolean) obj).getClass();
            Function1 function1 = this.$modeOnCanceledFromStartedStep;
            TransitionInteractor transitionInteractor = this.this$0;
            Object objStartTransitionTo$default = TransitionInteractor.startTransitionTo$default(transitionInteractor, (KeyguardState) transitionInteractor.getKeyguardInteractor().getAsleepKeyguardState().getValue(), null, (TransitionModeOnCanceled) function1.invoke(transitionInteractor.getTransitionInteractor().getStartedKeyguardTransitionStep().getValue()), "Sleep transition triggered", continuation, 2);
            return objStartTransitionTo$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objStartTransitionTo$default : Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ KeyguardInteractor $keyguardInteractor;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C02191 implements FlowCollector {
            public /* synthetic */ TransitionInteractor this$0;

            /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
            
                if (com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r2, r3, null, r5, "keyguardInteractor.onCameraLaunchDetected", r7, 2) == r1) goto L29;
             */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
            @Override // kotlinx.coroutines.flow.FlowCollector
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel r10, kotlin.coroutines.Continuation r11) {
                /*
                    r9 = this;
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor r0 = r9.this$0
                    boolean r1 = r11 instanceof com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1
                    if (r1 == 0) goto L16
                    r1 = r11
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1 r1 = (com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1) r1
                    int r2 = r1.label
                    r3 = -2147483648(0xffffffff80000000, float:-0.0)
                    r4 = r2 & r3
                    if (r4 == 0) goto L16
                    int r2 = r2 - r3
                    r1.label = r2
                L14:
                    r7 = r1
                    goto L1c
                L16:
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1 r1 = new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$listenForTransitionToCamera$1$1$emit$1
                    r1.<init>(r9, r11)
                    goto L14
                L1c:
                    java.lang.Object r11 = r7.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r7.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L4b
                    if (r2 == r4) goto L43
                    if (r2 != r3) goto L3c
                    java.lang.Object r9 = r7.L$2
                    com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r9 = (com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled) r9
                    java.lang.Object r9 = r7.L$1
                    com.android.systemui.keyguard.shared.model.TransitionStep r9 = (com.android.systemui.keyguard.shared.model.TransitionStep) r9
                    java.lang.Object r9 = r7.L$0
                    com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel r9 = (com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel) r9
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto La6
                L3c:
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                    r9 = 0
                    return r9
                L43:
                    java.lang.Object r10 = r7.L$0
                    com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel r10 = (com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel) r10
                    kotlin.ResultKt.throwOnFailure(r11)
                    goto L5d
                L4b:
                    kotlin.ResultKt.throwOnFailure(r11)
                    java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                    r7.L$0 = r11
                    r7.label = r4
                    java.lang.Object r11 = r0.maybeHandleInsecurePowerGesture(r7)
                    if (r11 != r1) goto L5d
                    goto La5
                L5d:
                    java.lang.Boolean r11 = (java.lang.Boolean) r11
                    boolean r11 = r11.booleanValue()
                    if (r11 != 0) goto La9
                    com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor r11 = r0.getTransitionInteractor()
                    kotlinx.coroutines.flow.StateFlow r11 = r11.getTransitionState()
                    java.lang.Object r11 = r11.getValue()
                    com.android.systemui.keyguard.shared.model.TransitionStep r11 = (com.android.systemui.keyguard.shared.model.TransitionStep) r11
                    com.android.systemui.keyguard.shared.model.KeyguardState r0 = r11.getTo()
                    com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.AOD
                    if (r0 != r2) goto L7f
                    com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r0 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.REVERSE
                L7d:
                    r5 = r0
                    goto L82
                L7f:
                    com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled r0 = com.android.systemui.keyguard.shared.model.TransitionModeOnCanceled.RESET
                    goto L7d
                L82:
                    com.android.systemui.keyguard.domain.interactor.TransitionInteractor r2 = r9.this$0
                    r9 = r3
                    com.android.systemui.keyguard.shared.model.KeyguardState r3 = com.android.systemui.keyguard.shared.model.KeyguardState.OCCLUDED
                    java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                    r7.L$0 = r10
                    java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
                    r7.L$1 = r10
                    java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
                    r7.L$2 = r10
                    r7.label = r9
                    r4 = 0
                    java.lang.String r6 = "keyguardInteractor.onCameraLaunchDetected"
                    r8 = 2
                    java.lang.Object r9 = com.android.systemui.keyguard.domain.interactor.TransitionInteractor.startTransitionTo$default(r2, r3, r4, r5, r6, r7, r8)
                    if (r9 != r1) goto La6
                La5:
                    return r1
                La6:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                La9:
                    kotlin.Unit r9 = kotlin.Unit.INSTANCE
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.TransitionInteractor.AnonymousClass1.C02191.emit(com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardInteractor keyguardInteractor, Continuation continuation) {
            super(2, continuation);
            this.$keyguardInteractor = keyguardInteractor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TransitionInteractor.this.new AnonymousClass1(this.$keyguardInteractor, continuation);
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
                Flow flowFilterRelevantKeyguardState = TransitionInteractor.this.filterRelevantKeyguardState(this.$keyguardInteractor.getOnCameraLaunchDetected());
                TransitionInteractor transitionInteractor = TransitionInteractor.this;
                C02191 c02191 = new C02191();
                c02191.this$0 = transitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowFilterRelevantKeyguardState.collect(c02191, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1, reason: invalid class name and case insensitive filesystem */
    final class C14111 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C14111(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransitionInteractor.this.maybeHandleInsecurePowerGesture(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeStartTransitionToOccludedOrInsecureCamera$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C14121 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C14121(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TransitionInteractor.this.maybeStartTransitionToOccludedOrInsecureCamera(null, this);
        }
    }

    public TransitionInteractor(KeyguardState keyguardState, KeyguardTransitionInteractor keyguardTransitionInteractor, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, PowerInteractor powerInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, KeyguardInteractor keyguardInteractor) {
        this.fromState = keyguardState;
        this.transitionInteractor = keyguardTransitionInteractor;
        this.mainDispatcher = coroutineDispatcher;
        this.bgDispatcher = coroutineDispatcher2;
        this.powerInteractor = powerInteractor;
        this.keyguardOcclusionInteractor = keyguardOcclusionInteractor;
        this.keyguardInteractor = keyguardInteractor;
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        this.name = simpleName == null ? "UnknownTransitionInteractor" : simpleName;
    }

    public static /* synthetic */ Object startTransitionTo$default(TransitionInteractor transitionInteractor, KeyguardState keyguardState, ValueAnimator valueAnimator, TransitionModeOnCanceled transitionModeOnCanceled, String str, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            valueAnimator = transitionInteractor.getDefaultAnimatorForTransitionsToState(keyguardState);
        }
        ValueAnimator valueAnimator2 = valueAnimator;
        if ((i & 4) != 0) {
            transitionModeOnCanceled = TransitionModeOnCanceled.LAST_VALUE;
        }
        TransitionModeOnCanceled transitionModeOnCanceled2 = transitionModeOnCanceled;
        if ((i & 8) != 0) {
            str = "";
        }
        return transitionInteractor.startTransitionTo(keyguardState, valueAnimator2, transitionModeOnCanceled2, str, continuation);
    }

    public final <T> Flow filterRelevantKeyguardState(Flow flow) {
        TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1 = new TransitionInteractor$filterRelevantKeyguardState$$inlined$filter$1();
        transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
        transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1.this$0 = this;
        VarHandle.storeStoreFence();
        return transitionInteractor$filterRelevantKeyguardState$$inlined$filter$1;
    }

    public final <T> Flow filterRelevantKeyguardStateAnd(Flow flow, Function1 function1) {
        TransitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1 transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1 = new TransitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1();
        transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1.$this_unsafeTransform$inlined = flow;
        transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1.this$0 = this;
        transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1.$predicate$inlined$1 = function1;
        VarHandle.storeStoreFence();
        return transitionInteractor$filterRelevantKeyguardStateAnd$$inlined$filter$1;
    }

    public final CoroutineDispatcher getBgDispatcher() {
        return this.bgDispatcher;
    }

    public abstract ValueAnimator getDefaultAnimatorForTransitionsToState(KeyguardState keyguardState);

    public final KeyguardState getFromState() {
        return this.fromState;
    }

    public abstract InternalKeyguardTransitionInteractor getInternalTransitionInteractor();

    public final KeyguardInteractor getKeyguardInteractor() {
        return this.keyguardInteractor;
    }

    public final KeyguardOcclusionInteractor getKeyguardOcclusionInteractor() {
        return this.keyguardOcclusionInteractor;
    }

    public final CoroutineDispatcher getMainDispatcher() {
        return this.mainDispatcher;
    }

    public final String getName() {
        return this.name;
    }

    public final PowerInteractor getPowerInteractor() {
        return this.powerInteractor;
    }

    public final KeyguardTransitionInteractor getTransitionInteractor() {
        return this.transitionInteractor;
    }

    public abstract KeyguardTransitionRepository getTransitionRepository();

    public final boolean inOrTransitioningToRelevantKeyguardState() {
        return getInternalTransitionInteractor().currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo() == this.fromState;
    }

    public Object listenForSleepTransition(Function1 function1, Continuation continuation) {
        Flow flowIsAsleep = this.powerInteractor.isAsleep();
        TransitionInteractor$listenForSleepTransition$suspendImpl$$inlined$filter$1 transitionInteractor$listenForSleepTransition$suspendImpl$$inlined$filter$1 = new TransitionInteractor$listenForSleepTransition$suspendImpl$$inlined$filter$1();
        transitionInteractor$listenForSleepTransition$suspendImpl$$inlined$filter$1.$this_unsafeTransform$inlined = flowIsAsleep;
        VarHandle.storeStoreFence();
        Flow flowFilterRelevantKeyguardState = filterRelevantKeyguardState(transitionInteractor$listenForSleepTransition$suspendImpl$$inlined$filter$1);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.$modeOnCanceledFromStartedStep = function1;
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        Object objCollect = flowFilterRelevantKeyguardState.collect(anonymousClass4, continuation);
        return objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final void listenForTransitionToCamera(CoroutineScope coroutineScope, KeyguardInteractor keyguardInteractor) {
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(keyguardInteractor, null), 7);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
    
        if (startTransitionTo$default(r9, r2, null, null, "Power button gesture while keyguard is dismissible", r6, 6) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
    
        if (startTransitionTo$default(r9, r2, null, null, "Power button gesture on dismissable keyguard", r6, 6) == r0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @kotlin.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object maybeHandleInsecurePowerGesture(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.android.systemui.keyguard.domain.interactor.TransitionInteractor.C14111
            if (r0 == 0) goto L14
            r0 = r10
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1 r0 = (com.android.systemui.keyguard.domain.interactor.TransitionInteractor.C14111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1 r0 = new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeHandleInsecurePowerGesture$1
            r0.<init>(r10)
            goto L12
        L1a:
            java.lang.Object r10 = r6.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r8 = 1
            if (r1 == 0) goto L39
            if (r1 == r8) goto L35
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            goto L90
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
            r9 = 0
            return r9
        L35:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L67
        L39:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor r10 = r9.keyguardOcclusionInteractor
            boolean r10 = r10.shouldTransitionFromPowerButtonGesture()
            if (r10 == 0) goto L95
            com.android.systemui.keyguard.domain.interactor.KeyguardInteractor r10 = r9.keyguardInteractor
            kotlinx.coroutines.flow.StateFlow r10 = r10.isKeyguardDismissible()
            java.lang.Object r10 = r10.getValue()
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L6c
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
            r6.label = r8
            r3 = 0
            r4 = 0
            java.lang.String r5 = "Power button gesture while keyguard is dismissible"
            r7 = 6
            r1 = r9
            java.lang.Object r9 = startTransitionTo$default(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L67
            goto L8f
        L67:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            return r9
        L6c:
            r1 = r9
            com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor r9 = r1.keyguardOcclusionInteractor
            kotlinx.coroutines.flow.StateFlow r9 = r9.getOccludingActivityWillDismissKeyguard()
            java.lang.Object r9 = r9.getValue()
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L95
            r9 = r2
            com.android.systemui.keyguard.shared.model.KeyguardState r2 = com.android.systemui.keyguard.shared.model.KeyguardState.GONE
            r6.label = r9
            r3 = 0
            r4 = 0
            java.lang.String r5 = "Power button gesture on dismissable keyguard"
            r7 = 6
            java.lang.Object r9 = startTransitionTo$default(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r0) goto L90
        L8f:
            return r0
        L90:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r8)
            return r9
        L95:
            r9 = 0
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.TransitionInteractor.maybeHandleInsecurePowerGesture(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        if (r7.invoke(r6, "Power button gesture on lockscreen", r0) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a9, code lost:
    
        if (r7.invoke(r6, "SHOW_WHEN_LOCKED activity on top", r0) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object maybeStartTransitionToOccludedOrInsecureCamera(kotlin.jvm.functions.Function3 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.android.systemui.keyguard.domain.interactor.TransitionInteractor.C14121
            if (r0 == 0) goto L13
            r0 = r8
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeStartTransitionToOccludedOrInsecureCamera$1 r0 = (com.android.systemui.keyguard.domain.interactor.TransitionInteractor.C14121) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeStartTransitionToOccludedOrInsecureCamera$1 r0 = new com.android.systemui.keyguard.domain.interactor.TransitionInteractor$maybeStartTransitionToOccludedOrInsecureCamera$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4c
            if (r2 == r5) goto L43
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lac
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            r6 = 0
            return r6
        L3b:
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function3 r6 = (kotlin.jvm.functions.Function3) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L84
        L43:
            java.lang.Object r6 = r0.L$0
            r7 = r6
            kotlin.jvm.functions.Function3 r7 = (kotlin.jvm.functions.Function3) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L69
        L4c:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.flags.RefactorFlagUtils r8 = com.android.systemui.flags.RefactorFlagUtils.INSTANCE
            java.lang.String r2 = "New code path expects com.android.systemui.keyguard_wm_state_refactor to be enabled."
            r8.assertOnEngBuild(r2)
            com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor r8 = r6.keyguardOcclusionInteractor
            boolean r8 = r8.shouldTransitionFromPowerButtonGesture()
            if (r8 == 0) goto L89
            r0.L$0 = r7
            r0.label = r5
            java.lang.Object r8 = r6.maybeHandleInsecurePowerGesture(r0)
            if (r8 != r1) goto L69
            goto Lab
        L69:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r6 = r8.booleanValue()
            if (r6 != 0) goto L84
            com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.OCCLUDED
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r8
            r0.label = r4
            java.lang.String r8 = "Power button gesture on lockscreen"
            java.lang.Object r6 = r7.invoke(r6, r8, r0)
            if (r6 != r1) goto L84
            goto Lab
        L84:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r6
        L89:
            com.android.systemui.keyguard.domain.interactor.KeyguardOcclusionInteractor r6 = r6.keyguardOcclusionInteractor
            kotlinx.coroutines.flow.StateFlow r6 = r6.getShowWhenLockedActivityInfo()
            java.lang.Object r6 = r6.getValue()
            com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel r6 = (com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel) r6
            boolean r6 = r6.isOnTop
            if (r6 == 0) goto Lb1
            com.android.systemui.keyguard.shared.model.KeyguardState r6 = com.android.systemui.keyguard.shared.model.KeyguardState.OCCLUDED
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r8
            r0.label = r3
            java.lang.String r8 = "SHOW_WHEN_LOCKED activity on top"
            java.lang.Object r6 = r7.invoke(r6, r8, r0)
            if (r6 != r1) goto Lac
        Lab:
            return r1
        Lac:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r6
        Lb1:
            r6 = 0
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.TransitionInteractor.maybeStartTransitionToOccludedOrInsecureCamera(kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract void start();

    public final Object startTransitionTo(KeyguardState keyguardState, ValueAnimator valueAnimator, TransitionModeOnCanceled transitionModeOnCanceled, String str, Continuation continuation) {
        keyguardState.checkValidState();
        if (this.fromState == getInternalTransitionInteractor().currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo()) {
            return getTransitionRepository().startTransition(new TransitionInfo(Bundler$$ExternalSyntheticOutline0.m(this.name, !StringsKt__StringsKt.isBlank(str) ? Bundler$$ExternalSyntheticOutline0.m("(", str, ")") : ""), this.fromState, keyguardState, valueAnimator, transitionModeOnCanceled), continuation);
        }
        Log.e(this.name, "Ignoring startTransition: This interactor asked to transition from " + this.fromState + " -> " + keyguardState + ", but we last transitioned to " + getInternalTransitionInteractor().currentTransitionInfoInternal$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().getTo() + ", not " + this.fromState + ". This should never happen - check currentTransitionInfoInternal or use filterRelevantKeyguardState before starting transitions.");
        return null;
    }
}
