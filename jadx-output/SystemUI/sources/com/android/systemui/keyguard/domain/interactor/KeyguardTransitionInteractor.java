package com.android.systemui.keyguard.domain.interactor;

import android.annotation.SuppressLint;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ObservableTransitionState;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionState;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardTransitionInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = Reflection.getOrCreateKotlinClass(KeyguardTransitionInteractor.class).getSimpleName();
    private final StateFlow currentKeyguardState;
    private final StateFlow finishedKeyguardState;
    private final Flow isInTransition;
    private final PowerInteractor powerInteractor;
    private final KeyguardTransitionRepository repository;
    private final SceneInteractor sceneInteractor;
    private final StateFlow sceneTransitionPair;
    private final CoroutineScope scope;
    private final StateFlow startedKeyguardTransitionStep;

    @SuppressLint({"SharedFlowCreation"})
    private final SharedFlow startedStepWithPrecedingStep;
    private final StateFlow transitionState;
    private final Flow transitions;
    private final Map<Edge.StateToState, MutableSharedFlow> transitionMap = new LinkedHashMap();
    private final Map<KeyguardState, MutableSharedFlow> transitionValueCache = new LinkedHashMap();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02181 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyguardTransitionInteractor this$0;

            public /* synthetic */ C02181(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        TransitionStep transitionStep = (TransitionStep) obj;
                        KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0;
                        if (transitionStep.getTransitionState() != TransitionState.CANCELED) {
                            float value = transitionStep.getTransitionState() == TransitionState.FINISHED ? 1.0f : transitionStep.getValue();
                            KeyguardState from = transitionStep.getFrom();
                            Companion companion = KeyguardTransitionInteractor.Companion;
                            keyguardTransitionInteractor.getTransitionValueFlow(from).tryEmit(Boxing.boxFloat(1.0f - value));
                            keyguardTransitionInteractor.getTransitionValueFlow(transitionStep.getTo()).tryEmit(Boxing.boxFloat(value));
                        }
                        Map map = keyguardTransitionInteractor.transitionMap;
                        Edge.Companion companion2 = Edge.Companion;
                        MutableSharedFlow mutableSharedFlow = (MutableSharedFlow) map.get(companion2.create(transitionStep.getFrom(), transitionStep.getTo()));
                        if (mutableSharedFlow != null) {
                            Boxing.boxBoolean(mutableSharedFlow.tryEmit(transitionStep));
                        }
                        MutableSharedFlow mutableSharedFlow2 = (MutableSharedFlow) keyguardTransitionInteractor.transitionMap.get(companion2.create(transitionStep.getFrom(), (KeyguardState) null));
                        if (mutableSharedFlow2 != null) {
                            Boxing.boxBoolean(mutableSharedFlow2.tryEmit(transitionStep));
                        }
                        MutableSharedFlow mutableSharedFlow3 = (MutableSharedFlow) keyguardTransitionInteractor.transitionMap.get(companion2.create((KeyguardState) null, transitionStep.getTo()));
                        if (mutableSharedFlow3 != null) {
                            Boxing.boxBoolean(mutableSharedFlow3.tryEmit(transitionStep));
                        }
                        if (transitionStep.getTransitionState() == TransitionState.FINISHED) {
                            for (KeyguardState keyguardState : KeyguardState.getEntries()) {
                                if (keyguardState != transitionStep.getTo()) {
                                    MutableSharedFlow transitionValueFlow = keyguardTransitionInteractor.getTransitionValueFlow(keyguardState);
                                    List replayCache = transitionValueFlow.getReplayCache();
                                    if (!replayCache.isEmpty() && ((Number) CollectionsKt___CollectionsKt.last(replayCache)).floatValue() != 0.0f) {
                                        transitionValueFlow.tryEmit(Boxing.boxFloat(0.0f));
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        WithPrev withPrev = (WithPrev) obj;
                        TransitionStep transitionStep2 = (TransitionStep) withPrev.previousValue;
                        TransitionStep transitionStep3 = (TransitionStep) withPrev.newValue;
                        if (transitionStep2.getTransitionState() != TransitionState.CANCELED || transitionStep3.getTo() == transitionStep2.getFrom()) {
                            if (transitionStep2.getTransitionState() == TransitionState.RUNNING) {
                                Log.e(KeyguardTransitionInteractor.TAG, "STARTED step (" + transitionStep3 + ") was preceded by a RUNNING step (" + transitionStep2 + "), which should never happen. Things could go badly here.");
                            }
                            break;
                        } else {
                            KeyguardTransitionInteractor keyguardTransitionInteractor2 = this.this$0;
                            KeyguardState from2 = transitionStep2.getFrom();
                            Companion companion3 = KeyguardTransitionInteractor.Companion;
                            Object objEmit = keyguardTransitionInteractor2.getTransitionValueFlow(from2).emit(Boxing.boxFloat(0.0f), continuation);
                            if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                                break;
                            }
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionInteractor.this.new AnonymousClass1(continuation);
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
                Flow transitions = KeyguardTransitionInteractor.this.repository.getTransitions();
                KeyguardTransitionInteractor keyguardTransitionInteractor = KeyguardTransitionInteractor.this;
                C02181 c02181 = new C02181(0);
                c02181.this$0 = keyguardTransitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (transitions.collect(c02181, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow startedStepWithPrecedingStep = KeyguardTransitionInteractor.this.getStartedStepWithPrecedingStep();
                KeyguardTransitionInteractor keyguardTransitionInteractor = KeyguardTransitionInteractor.this;
                AnonymousClass1.C02181 c02181 = new AnonymousClass1.C02181(i2);
                c02181.this$0 = keyguardTransitionInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (startedStepWithPrecedingStep.collect(c02181, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransition$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(3, (Continuation) obj3);
            anonymousClass3.Z$0 = zBooleanValue;
            anonymousClass3.L$0 = (ObservableTransitionState) obj2;
            return anonymousClass3.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor$isInTransition$7, reason: invalid class name */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass7 anonymousClass7 = new AnonymousClass7(2, continuation);
            anonymousClass7.L$0 = obj;
            return anonymousClass7;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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

    public KeyguardTransitionInteractor(CoroutineScope coroutineScope, KeyguardTransitionRepository keyguardTransitionRepository, SceneInteractor sceneInteractor, PowerInteractor powerInteractor) {
        this.scope = coroutineScope;
        this.repository = keyguardTransitionRepository;
        this.sceneInteractor = sceneInteractor;
        this.powerInteractor = powerInteractor;
        Flow transitions = keyguardTransitionRepository.getTransitions();
        this.transitions = transitions;
        SharingStarted.Companion companion = SharingStarted.Companion;
        this.transitionState = FlowExtKt.stateInTraced(transitions, "KTF-transitionState", coroutineScope, companion.getEagerly(), new TransitionStep((KeyguardState) null, (KeyguardState) null, 0.0f, (TransitionState) null, 31));
        this.sceneTransitionPair = FlowExtKt.stateInTraced(FlowKt.pairwise(sceneInteractor.getTransitionStateFlow()), "KTF-sceneTransitionPair", coroutineScope, companion.getEagerly(), new WithPrev(sceneInteractor.getTransitionStateFlow().getValue(), sceneInteractor.getTransitionStateFlow().getValue()));
        Flow flowPairwise = FlowKt.pairwise(keyguardTransitionRepository.getTransitions());
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$1 = new KeyguardTransitionInteractor$special$$inlined$map$1(4);
        keyguardTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        SharingStarted eagerly = companion.getEagerly();
        int i = 1;
        this.startedStepWithPrecedingStep = FlowExtKt.shareInTraced(keyguardTransitionInteractor$special$$inlined$map$1, "KTF-startedStepWithPrecedingStep", coroutineScope, eagerly, 1);
        Iterator it = KeyguardState.getEntries().iterator();
        while (it.hasNext()) {
            getTransitionValueFlow((KeyguardState) it.next()).tryEmit(Float.valueOf(0.0f));
        }
        CoroutineTracingKt.launchTraced$default(this.scope, "KTF-transition-update", null, null, new AnonymousClass1(null), 6);
        CoroutineTracingKt.launchTraced$default(this.scope, "KTF-update-canceled", null, null, new AnonymousClass2(null), 6);
        Flow transitions2 = this.repository.getTransitions();
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$12 = new KeyguardTransitionInteractor$special$$inlined$map$1(5);
        keyguardTransitionInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = transitions2;
        VarHandle.storeStoreFence();
        CoroutineScope coroutineScope2 = this.scope;
        SharingStarted.Companion companion2 = SharingStarted.Companion;
        this.startedKeyguardTransitionStep = FlowExtKt.stateInTraced(keyguardTransitionInteractor$special$$inlined$map$12, "KTF-startedKeyguardTransitionStep", coroutineScope2, companion2.getEagerly(), new TransitionStep((KeyguardState) null, (KeyguardState) null, 0.0f, (TransitionState) null, 31));
        Flow transitions3 = this.repository.getTransitions();
        int i2 = 0;
        KeyguardTransitionInteractor$$ExternalSyntheticLambda0 keyguardTransitionInteractor$$ExternalSyntheticLambda0 = new KeyguardTransitionInteractor$$ExternalSyntheticLambda0(i2);
        Flow flowConflate = kotlinx.coroutines.flow.FlowKt.conflate(transitions3);
        KeyguardTransitionInteractor$special$$inlined$mapDirect$1 keyguardTransitionInteractor$special$$inlined$mapDirect$1 = new KeyguardTransitionInteractor$special$$inlined$mapDirect$1(i2);
        keyguardTransitionInteractor$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = flowConflate;
        keyguardTransitionInteractor$special$$inlined$mapDirect$1.$callee$inlined = keyguardTransitionInteractor$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        CoroutineScope coroutineScope3 = this.scope;
        SharingStarted eagerly2 = companion2.getEagerly();
        KeyguardState keyguardState = KeyguardState.OFF;
        this.currentKeyguardState = FlowExtKt.stateInTraced(keyguardTransitionInteractor$special$$inlined$mapDirect$1, "KTF-currentKeyguardState", coroutineScope3, eagerly2, keyguardState);
        this.isInTransition = kotlinx.coroutines.flow.FlowKt.combine(isInTransitionWhere(new KeyguardTransitionInteractor$$ExternalSyntheticLambda0(i), new KeyguardTransitionInteractor$$ExternalSyntheticLambda0(i)), this.sceneInteractor.getTransitionStateFlow(), new AnonymousClass3(3, null));
        Flow transitions4 = this.repository.getTransitions();
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$13 = new KeyguardTransitionInteractor$special$$inlined$map$1(6);
        keyguardTransitionInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = transitions4;
        VarHandle.storeStoreFence();
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$14 = new KeyguardTransitionInteractor$special$$inlined$map$1(i2);
        keyguardTransitionInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = keyguardTransitionInteractor$special$$inlined$map$13;
        VarHandle.storeStoreFence();
        this.finishedKeyguardState = FlowExtKt.stateInTraced(keyguardTransitionInteractor$special$$inlined$map$14, "KTF-finishedKeyguardState", this.scope, companion2.getEagerly(), keyguardState);
    }

    @Deprecated
    public static /* synthetic */ void getCurrentKeyguardState$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getFinishedKeyguardState$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getStartedKeyguardTransitionStep$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getStartedStepWithPrecedingStep$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getTransitions$annotations() {
    }

    public final StateFlow getCurrentKeyguardState() {
        return this.currentKeyguardState;
    }

    @Deprecated
    public final KeyguardState getCurrentState() {
        return (KeyguardState) CollectionsKt___CollectionsKt.last(this.currentKeyguardState.getReplayCache());
    }

    public final StateFlow getFinishedKeyguardState() {
        return this.finishedKeyguardState;
    }

    public final CoroutineScope getScope() {
        return this.scope;
    }

    public final StateFlow getStartedKeyguardTransitionStep() {
        return this.startedKeyguardTransitionStep;
    }

    @Deprecated
    public final KeyguardState getStartedState() {
        return ((TransitionStep) this.startedKeyguardTransitionStep.getValue()).getTo();
    }

    public final SharedFlow getStartedStepWithPrecedingStep() {
        return this.startedStepWithPrecedingStep;
    }

    public final StateFlow getTransitionState() {
        return this.transitionState;
    }

    public final MutableSharedFlow getTransitionValueFlow(KeyguardState keyguardState) {
        Map<KeyguardState, MutableSharedFlow> map = this.transitionValueCache;
        MutableSharedFlow mutableSharedFlowTraceAs = map.get(keyguardState);
        if (mutableSharedFlowTraceAs == null) {
            mutableSharedFlowTraceAs = FlowExtKt.traceAs(SharedFlowKt.MutableSharedFlow(1, 2, BufferOverflow.DROP_OLDEST), "KTF-" + keyguardState.name());
            map.put(keyguardState, mutableSharedFlowTraceAs);
        }
        return mutableSharedFlowTraceAs;
    }

    public final Flow getTransitions() {
        return this.transitions;
    }

    public final Flow isCurrentlyIn(SceneKey sceneKey, KeyguardState keyguardState) {
        keyguardState.checkValidState();
        StateFlow stateFlow = this.currentKeyguardState;
        KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1 keyguardTransitionInteractor$isFinishedIn$$inlined$map$1 = new KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1(1);
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$state$inlined = keyguardState;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$isFinishedIn$$inlined$map$1);
    }

    public final Flow isFinishedIn(KeyguardState keyguardState) {
        keyguardState.checkValidState();
        StateFlow stateFlow = this.finishedKeyguardState;
        KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1 keyguardTransitionInteractor$isFinishedIn$$inlined$map$1 = new KeyguardTransitionInteractor$isFinishedIn$$inlined$map$1(0);
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        keyguardTransitionInteractor$isFinishedIn$$inlined$map$1.$state$inlined = keyguardState;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$isFinishedIn$$inlined$map$1);
    }

    @Deprecated
    public final Flow isFinishedInStateWhere(Function1 function1) {
        StateFlow stateFlow = this.finishedKeyguardState;
        KeyguardTransitionInteractor$special$$inlined$mapDirect$1 keyguardTransitionInteractor$special$$inlined$mapDirect$1 = new KeyguardTransitionInteractor$special$$inlined$mapDirect$1(1);
        keyguardTransitionInteractor$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = stateFlow;
        keyguardTransitionInteractor$special$$inlined$mapDirect$1.$callee$inlined = function1;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$special$$inlined$mapDirect$1);
    }

    public final Flow isFinishedInStateWhereWithScene(Function2 function2) {
        StateFlow stateFlow = this.finishedKeyguardState;
        KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1 keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1 = new KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1(1);
        keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
        keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.$fromStatePredicate$inlined = function2;
        keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.$toStatePredicate$inlined = this;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1);
    }

    public final Flow isInTransition(Edge edge, Edge edge2) {
        Flow flowTransition = transition(edge2 == null ? edge : edge2);
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$1 = new KeyguardTransitionInteractor$special$$inlined$map$1(1);
        keyguardTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransition;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(FlowExtKt.traceAs(kotlinx.coroutines.flow.FlowKt.onStart(keyguardTransitionInteractor$special$$inlined$map$1, new AnonymousClass7(2, null)), "isInTransition-" + edge + "-" + edge2));
    }

    @Deprecated
    public final Flow isInTransitionWhere(Function1 function1, Function1 function12) {
        Flow transitions = this.repository.getTransitions();
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$1 = new KeyguardTransitionInteractor$special$$inlined$map$1(2);
        keyguardTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = transitions;
        VarHandle.storeStoreFence();
        KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1 keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1 = new KeyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1(0);
        keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.$this_unsafeTransform$inlined = keyguardTransitionInteractor$special$$inlined$map$1;
        keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.$fromStatePredicate$inlined = function1;
        keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1.$toStatePredicate$inlined = function12;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$isInTransitionWhere$$inlined$map$1);
    }

    @SuppressLint({"SharedFlowCreation"})
    public final Flow transition(Edge edge) {
        edge.getClass();
        if (edge instanceof Edge.StateToState) {
            Edge.StateToState stateToState = (Edge.StateToState) edge;
            Edge.verifyValidKeyguardStates(stateToState.getFrom(), stateToState.getTo());
        } else if (edge instanceof Edge.ContentToState) {
            Edge.verifyValidKeyguardStates(null, ((Edge.ContentToState) edge).getTo());
        } else {
            if (!(edge instanceof Edge.StateToContent)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Edge.verifyValidKeyguardStates(((Edge.StateToContent) edge).getFrom(), null);
        }
        Edge.StateToState stateToState2 = (Edge.StateToState) edge;
        Map<Edge.StateToState, MutableSharedFlow> map = this.transitionMap;
        MutableSharedFlow mutableSharedFlowTraceAs = map.get(stateToState2);
        if (mutableSharedFlowTraceAs == null) {
            mutableSharedFlowTraceAs = FlowExtKt.traceAs(SharedFlowKt.MutableSharedFlow$default(0, 10, BufferOverflow.DROP_OLDEST, 1), "KTF-" + stateToState2.getFrom() + "-to-" + stateToState2.getTo());
            map.put(stateToState2, mutableSharedFlowTraceAs);
        }
        return mutableSharedFlowTraceAs;
    }

    public final Flow transitionValue(ContentKey contentKey, KeyguardState keyguardState) {
        return transitionValue(keyguardState);
    }

    public final Flow transitionValue(KeyguardState keyguardState) {
        return getTransitionValueFlow(keyguardState);
    }

    public final Flow isFinishedIn(ContentKey contentKey, KeyguardState keyguardState) {
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(isFinishedIn(keyguardState));
    }

    public final Flow isInTransitionWhere(Function2 function2) {
        Flow transitions = this.repository.getTransitions();
        KeyguardTransitionInteractor$special$$inlined$map$1 keyguardTransitionInteractor$special$$inlined$map$1 = new KeyguardTransitionInteractor$special$$inlined$map$1(3);
        keyguardTransitionInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = transitions;
        VarHandle.storeStoreFence();
        KeyguardTransitionInteractor$special$$inlined$mapDirect$1 keyguardTransitionInteractor$special$$inlined$mapDirect$1 = new KeyguardTransitionInteractor$special$$inlined$mapDirect$1(2);
        keyguardTransitionInteractor$special$$inlined$mapDirect$1.$this_unsafeTransform$inlined = keyguardTransitionInteractor$special$$inlined$map$1;
        keyguardTransitionInteractor$special$$inlined$mapDirect$1.$callee$inlined = function2;
        VarHandle.storeStoreFence();
        return kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(keyguardTransitionInteractor$special$$inlined$mapDirect$1);
    }

    public final Flow isInTransition() {
        return this.isInTransition;
    }

    public final Flow transition(Edge edge, Edge edge2) {
        if (edge2 != null) {
            edge = edge2;
        }
        return transition(edge);
    }
}
