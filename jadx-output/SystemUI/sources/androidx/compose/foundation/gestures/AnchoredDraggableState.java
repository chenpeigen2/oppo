package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import java.lang.invoke.VarHandle;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredDraggableState {
    public static final Companion Companion = new Companion();
    private final AnchoredDraggableState$anchoredDragScope$1 anchoredDragScope;
    private final MutableState anchors$delegate;
    private Function1 confirmValueChange;
    private final MutableState currentValue$delegate;
    public DecayAnimationSpec decayAnimationSpec;
    private final MutatorMutex dragMutex;
    private final MutableState dragTarget$delegate;
    private final MutableFloatState lastVelocity$delegate;
    private final MutableFloatState offset$delegate;
    public Function1 positionalThreshold;
    private final State progress$delegate;
    private final MutableState settledValue$delegate;
    public AnimationSpec snapAnimationSpec;
    private final State targetValue$delegate;
    public Function0 velocityThreshold;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function3 $block;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$2$2, reason: invalid class name and collision with other inner class name */
        final class C00032 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3 $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AnchoredDraggableState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00032(AnchoredDraggableState anchoredDraggableState, Continuation continuation, Function3 function3) {
                super(2, continuation);
                this.$block = function3;
                this.this$0 = anchoredDraggableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00032 c00032 = new C00032(this.this$0, continuation, this.$block);
                c00032.L$0 = obj;
                return c00032;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00032) create((DraggableAnchors) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DraggableAnchors draggableAnchors = (DraggableAnchors) this.L$0;
                    Function3 function3 = this.$block;
                    AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.this$0.anchoredDragScope;
                    this.label = 1;
                    if (function3.invoke(anchoredDraggableState$anchoredDragScope$1, draggableAnchors, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Continuation continuation, Function3 function3) {
            super(1, continuation);
            this.$block = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AnchoredDraggableState.this.new AnonymousClass2(continuation, this.$block);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState anchoredDraggableState = AnchoredDraggableState.this;
                AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda1 = new AnchoredDraggableState$$ExternalSyntheticLambda1(2);
                anchoredDraggableState$$ExternalSyntheticLambda1.f$0 = anchoredDraggableState;
                VarHandle.storeStoreFence();
                C00032 c00032 = new C00032(anchoredDraggableState, null, this.$block);
                this.label = 1;
                if (AnchoredDraggableKt.access$restartable(anchoredDraggableState$$ExternalSyntheticLambda1, c00032, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Object objClosestAnchor = AnchoredDraggableState.this.getAnchors().closestAnchor(AnchoredDraggableState.this.getOffset());
            if (objClosestAnchor != null) {
                if (Math.abs(AnchoredDraggableState.this.getOffset() - ((DefaultDraggableAnchors) AnchoredDraggableState.this.getAnchors()).positionOf(objClosestAnchor)) < 0.5f && ((Boolean) AnchoredDraggableState.this.getConfirmValueChange$foundation().invoke(objClosestAnchor)).booleanValue()) {
                    AnchoredDraggableState.this.setSettledValue(objClosestAnchor);
                    AnchoredDraggableState.this.setCurrentValue(objClosestAnchor);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3, reason: invalid class name */
    final class AnonymousClass3 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AnchoredDraggableState.this.anchoredDrag(null, null, null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function4 $block;
        final /* synthetic */ Object $targetValue;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function4 $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AnchoredDraggableState this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Function4 function4, AnchoredDraggableState anchoredDraggableState, Continuation continuation) {
                super(2, continuation);
                this.$block = function4;
                this.this$0 = anchoredDraggableState;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    DraggableAnchors draggableAnchors = (DraggableAnchors) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4 function4 = this.$block;
                    AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.this$0.anchoredDragScope;
                    this.label = 1;
                    if (function4.invoke(anchoredDraggableState$anchoredDragScope$1, draggableAnchors, objComponent2, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Object obj, Function4 function4, Continuation continuation) {
            super(1, continuation);
            this.$targetValue = obj;
            this.$block = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return AnchoredDraggableState.this.new AnonymousClass4(this.$targetValue, this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((AnonymousClass4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState.this.setDragTarget(this.$targetValue);
                AnchoredDraggableState anchoredDraggableState = AnchoredDraggableState.this;
                AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda1 = new AnchoredDraggableState$$ExternalSyntheticLambda1(3);
                anchoredDraggableState$$ExternalSyntheticLambda1.f$0 = anchoredDraggableState;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$block, anchoredDraggableState, null);
                this.label = 1;
                if (AnchoredDraggableKt.access$restartable(anchoredDraggableState$$ExternalSyntheticLambda1, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) AnchoredDraggableState.this.getConfirmValueChange$foundation().invoke(this.$targetValue)).booleanValue()) {
                AnchoredDraggableState.this.anchoredDragScope.dragTo(((DefaultDraggableAnchors) AnchoredDraggableState.this.getAnchors()).positionOf(this.$targetValue), AnchoredDraggableState.this.getLastVelocity());
                AnchoredDraggableState.this.setSettledValue(this.$targetValue);
                AnchoredDraggableState.this.setCurrentValue(this.$targetValue);
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$-jF1vLY3eib_omE0BWBCRZQxlp0, reason: not valid java name */
    public static Object m248$r8$lambda$jF1vLY3eib_omE0BWBCRZQxlp0(AnchoredDraggableState anchoredDraggableState) {
        Object dragTarget = anchoredDraggableState.getDragTarget();
        if (dragTarget != null) {
            return dragTarget;
        }
        float offset = anchoredDraggableState.getOffset();
        if (Float.isNaN(offset)) {
            return anchoredDraggableState.getCurrentValue();
        }
        float fPositionOf = ((DefaultDraggableAnchors) anchoredDraggableState.getAnchors()).positionOf(anchoredDraggableState.getCurrentValue());
        if (Float.isNaN(fPositionOf) || offset == fPositionOf) {
            return anchoredDraggableState.getCurrentValue();
        }
        Object objClosestAnchor = anchoredDraggableState.getAnchors().closestAnchor(offset);
        return objClosestAnchor == null ? anchoredDraggableState.getCurrentValue() : objClosestAnchor;
    }

    public AnchoredDraggableState(Object obj) {
        this.confirmValueChange = new AnchoredDraggableState$$ExternalSyntheticLambda0(0);
        this.dragMutex = new MutatorMutex();
        this.currentValue$delegate = SnapshotStateKt.mutableStateOf(obj, SnapshotStateKt.structuralEqualityPolicy());
        this.settledValue$delegate = SnapshotStateKt.mutableStateOf(obj, SnapshotStateKt.structuralEqualityPolicy());
        AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda1 = new AnchoredDraggableState$$ExternalSyntheticLambda1(0);
        anchoredDraggableState$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.targetValue$delegate = SnapshotStateKt.derivedStateOf(anchoredDraggableState$$ExternalSyntheticLambda1);
        this.offset$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(Float.NaN);
        SnapshotMutationPolicy snapshotMutationPolicyStructuralEqualityPolicy = SnapshotStateKt.structuralEqualityPolicy();
        AnchoredDraggableState$$ExternalSyntheticLambda1 anchoredDraggableState$$ExternalSyntheticLambda12 = new AnchoredDraggableState$$ExternalSyntheticLambda1(1);
        anchoredDraggableState$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.progress$delegate = SnapshotStateKt.derivedStateOf(snapshotMutationPolicyStructuralEqualityPolicy, anchoredDraggableState$$ExternalSyntheticLambda12);
        this.lastVelocity$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);
        this.dragTarget$delegate = SnapshotStateKt.mutableStateOf(null, SnapshotStateKt.structuralEqualityPolicy());
        float f = AnchoredDraggableKt.AnchoredDraggableMinFlingVelocity;
        this.anchors$delegate = SnapshotStateKt.mutableStateOf(new DefaultDraggableAnchors(CollectionsKt__CollectionsKt.emptyList(), new float[0]), SnapshotStateKt.structuralEqualityPolicy());
        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = new AnchoredDraggableState$anchoredDragScope$1();
        anchoredDraggableState$anchoredDragScope$1.this$0 = this;
        anchoredDraggableState$anchoredDragScope$1.distance = Float.NaN;
        VarHandle.storeStoreFence();
        this.anchoredDragScope = anchoredDraggableState$anchoredDragScope$1;
    }

    @Deprecated
    public static /* synthetic */ void getDecayAnimationSpec$annotations() {
    }

    private final Object getDragTarget() {
        return this.dragTarget$delegate.getValue();
    }

    @Deprecated
    public static /* synthetic */ void getProgress$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getSnapAnimationSpec$annotations() {
    }

    public static /* synthetic */ void getUsePreModifierChangeBehavior$foundation$annotations() {
    }

    private final void setAnchors(DraggableAnchors draggableAnchors) {
        this.anchors$delegate.setValue(draggableAnchors);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCurrentValue(Object obj) {
        this.currentValue$delegate.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDragTarget(Object obj) {
        this.dragTarget$delegate.setValue(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLastVelocity(float f) {
        ((SnapshotMutableFloatStateImpl) this.lastVelocity$delegate).setFloatValue(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOffset(float f) {
        ((SnapshotMutableFloatStateImpl) this.offset$delegate).setFloatValue(f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSettledValue(Object obj) {
        this.settledValue$delegate.setValue(obj);
    }

    public static /* synthetic */ void updateAnchors$default(AnchoredDraggableState anchoredDraggableState, DraggableAnchors draggableAnchors) {
        Object targetValue;
        if (Float.isNaN(anchoredDraggableState.getOffset()) || (targetValue = draggableAnchors.closestAnchor(anchoredDraggableState.getOffset())) == null) {
            targetValue = anchoredDraggableState.getTargetValue();
        }
        anchoredDraggableState.updateAnchors(draggableAnchors, targetValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object anchoredDrag(java.lang.Object r6, androidx.compose.foundation.MutatePriority r7, kotlin.jvm.functions.Function4 r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof androidx.compose.foundation.gestures.AnchoredDraggableState.AnonymousClass3
            if (r0 == 0) goto L13
            r0 = r9
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableState.AnonymousClass3) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$3
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2a
            goto L51
        L2a:
            r6 = move-exception
            goto L55
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r4
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.compose.foundation.gestures.DraggableAnchors r9 = r5.getAnchors()
            androidx.compose.foundation.gestures.DefaultDraggableAnchors r9 = (androidx.compose.foundation.gestures.DefaultDraggableAnchors) r9
            boolean r9 = r9.hasPositionFor(r6)
            if (r9 == 0) goto L59
            androidx.compose.foundation.MutatorMutex r9 = r5.dragMutex     // Catch: java.lang.Throwable -> L2a
            androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4 r2 = new androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDrag$4     // Catch: java.lang.Throwable -> L2a
            r2.<init>(r6, r8, r4)     // Catch: java.lang.Throwable -> L2a
            r0.label = r3     // Catch: java.lang.Throwable -> L2a
            java.lang.Object r6 = r9.mutate(r7, r2, r0)     // Catch: java.lang.Throwable -> L2a
            if (r6 != r1) goto L51
            return r1
        L51:
            r5.setDragTarget(r4)
            goto L6d
        L55:
            r5.setDragTarget(r4)
            throw r6
        L59:
            kotlin.jvm.functions.Function1 r7 = r5.confirmValueChange
            java.lang.Object r7 = r7.invoke(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L6d
            r5.setSettledValue(r6)
            r5.setCurrentValue(r6)
        L6d:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableState.anchoredDrag(java.lang.Object, androidx.compose.foundation.MutatePriority, kotlin.jvm.functions.Function4, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final float dispatchRawDelta(float f) {
        float fNewOffsetForDelta$foundation = newOffsetForDelta$foundation(f);
        float fRequireOffset = fNewOffsetForDelta$foundation - requireOffset();
        this.anchoredDragScope.dragTo(fNewOffsetForDelta$foundation, 0.0f);
        return fRequireOffset;
    }

    public final DraggableAnchors getAnchors() {
        return (DraggableAnchors) this.anchors$delegate.getValue();
    }

    public final Function1 getConfirmValueChange$foundation() {
        return this.confirmValueChange;
    }

    public final Object getCurrentValue() {
        return this.currentValue$delegate.getValue();
    }

    public final DecayAnimationSpec getDecayAnimationSpec() {
        DecayAnimationSpec decayAnimationSpec = this.decayAnimationSpec;
        if (decayAnimationSpec != null) {
            return decayAnimationSpec;
        }
        return null;
    }

    public final float getLastVelocity() {
        return this.lastVelocity$delegate.getFloatValue();
    }

    public final float getOffset() {
        return this.offset$delegate.getFloatValue();
    }

    public final Function1 getPositionalThreshold$foundation() {
        Function1 function1 = this.positionalThreshold;
        if (function1 != null) {
            return function1;
        }
        return null;
    }

    public final float getProgress() {
        return ((Number) this.progress$delegate.getValue()).floatValue();
    }

    public final Object getSettledValue() {
        return this.settledValue$delegate.getValue();
    }

    public final AnimationSpec getSnapAnimationSpec() {
        AnimationSpec animationSpec = this.snapAnimationSpec;
        if (animationSpec != null) {
            return animationSpec;
        }
        return null;
    }

    public final Object getTargetValue() {
        return this.targetValue$delegate.getValue();
    }

    public final boolean getUsePreModifierChangeBehavior$foundation() {
        return (this.positionalThreshold == null || this.velocityThreshold == null || this.snapAnimationSpec == null || this.decayAnimationSpec == null) ? false : true;
    }

    public final Function0 getVelocityThreshold$foundation() {
        Function0 function0 = this.velocityThreshold;
        if (function0 != null) {
            return function0;
        }
        return null;
    }

    public final boolean isAnimationRunning() {
        return getDragTarget() != null;
    }

    public final float newOffsetForDelta$foundation(float f) {
        return RangesKt___RangesKt.coerceIn((Float.isNaN(getOffset()) ? 0.0f : getOffset()) + f, ((DefaultDraggableAnchors) getAnchors()).minPosition(), ((DefaultDraggableAnchors) getAnchors()).maxPosition());
    }

    public final float requireOffset() {
        if (Float.isNaN(getOffset())) {
            InlineClassHelperKt.throwIllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return getOffset();
    }

    public final void setConfirmValueChange$foundation(Function1 function1) {
        this.confirmValueChange = function1;
    }

    public final void setDecayAnimationSpec$foundation(DecayAnimationSpec decayAnimationSpec) {
        this.decayAnimationSpec = decayAnimationSpec;
    }

    public final void setPositionalThreshold$foundation(Function1 function1) {
        this.positionalThreshold = function1;
    }

    public final void setSnapAnimationSpec$foundation(AnimationSpec animationSpec) {
        this.snapAnimationSpec = animationSpec;
    }

    public final void setVelocityThreshold$foundation(Function0 function0) {
        this.velocityThreshold = function0;
    }

    public final Object settle(AnimationSpec animationSpec, Continuation continuation) {
        Object currentValue = getCurrentValue();
        Object objClosestAnchor = getAnchors().closestAnchor(requireOffset());
        if (objClosestAnchor == null || !((Boolean) this.confirmValueChange.invoke(objClosestAnchor)).booleanValue()) {
            Object objAnimateTo = AnchoredDraggableKt.animateTo(this, currentValue, animationSpec, continuation);
            return objAnimateTo == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo : Unit.INSTANCE;
        }
        Object objAnimateTo2 = AnchoredDraggableKt.animateTo(this, objClosestAnchor, animationSpec, continuation);
        return objAnimateTo2 == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnimateTo2 : Unit.INSTANCE;
    }

    public final boolean trySnapTo(Object obj) {
        MutatorMutex mutatorMutex = this.dragMutex;
        boolean zTryLock = mutatorMutex.tryLock();
        if (!zTryLock) {
            return zTryLock;
        }
        try {
            AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = this.anchoredDragScope;
            float fPositionOf = ((DefaultDraggableAnchors) getAnchors()).positionOf(obj);
            if (!Float.isNaN(fPositionOf)) {
                anchoredDraggableState$anchoredDragScope$1.dragTo(fPositionOf, 0.0f);
                setDragTarget(null);
            }
            setCurrentValue(obj);
            setSettledValue(obj);
            mutatorMutex.unlock();
            return zTryLock;
        } catch (Throwable th) {
            mutatorMutex.unlock();
            throw th;
        }
    }

    public final void updateAnchors(DraggableAnchors draggableAnchors, Object obj) {
        if (Intrinsics.areEqual(getAnchors(), draggableAnchors)) {
            return;
        }
        setAnchors(draggableAnchors);
        if (trySnapTo(obj)) {
            return;
        }
        setDragTarget(obj);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        @Deprecated
        public final <T> Saver Saver(AnimationSpec animationSpec, DecayAnimationSpec decayAnimationSpec, Function1 function1, Function0 function0, Function1 function12) {
            AnchoredDraggableState$Companion$$ExternalSyntheticLambda0 anchoredDraggableState$Companion$$ExternalSyntheticLambda0 = new AnchoredDraggableState$Companion$$ExternalSyntheticLambda0(0);
            AnchoredDraggableState$Companion$$ExternalSyntheticLambda1 anchoredDraggableState$Companion$$ExternalSyntheticLambda1 = new AnchoredDraggableState$Companion$$ExternalSyntheticLambda1();
            anchoredDraggableState$Companion$$ExternalSyntheticLambda1.f$0 = function1;
            anchoredDraggableState$Companion$$ExternalSyntheticLambda1.f$1 = function0;
            anchoredDraggableState$Companion$$ExternalSyntheticLambda1.f$2 = animationSpec;
            anchoredDraggableState$Companion$$ExternalSyntheticLambda1.f$3 = decayAnimationSpec;
            anchoredDraggableState$Companion$$ExternalSyntheticLambda1.f$4 = function12;
            VarHandle.storeStoreFence();
            return SaverKt.Saver(anchoredDraggableState$Companion$$ExternalSyntheticLambda0, anchoredDraggableState$Companion$$ExternalSyntheticLambda1);
        }

        @Deprecated
        public final <T> Saver Saver(Function1 function1) {
            AnchoredDraggableState$Companion$$ExternalSyntheticLambda0 anchoredDraggableState$Companion$$ExternalSyntheticLambda0 = new AnchoredDraggableState$Companion$$ExternalSyntheticLambda0(1);
            AnchoredDraggableState$Companion$$ExternalSyntheticLambda3 anchoredDraggableState$Companion$$ExternalSyntheticLambda3 = new AnchoredDraggableState$Companion$$ExternalSyntheticLambda3();
            anchoredDraggableState$Companion$$ExternalSyntheticLambda3.f$0 = function1;
            VarHandle.storeStoreFence();
            return SaverKt.Saver(anchoredDraggableState$Companion$$ExternalSyntheticLambda0, anchoredDraggableState$Companion$$ExternalSyntheticLambda3);
        }

        public final <T> Saver Saver() {
            return SaverKt.Saver(new AnchoredDraggableState$Companion$$ExternalSyntheticLambda0(2), new AnchoredDraggableState$$ExternalSyntheticLambda0(1));
        }
    }

    /* JADX WARN: Failed to inline method: androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay$default(androidx.compose.foundation.gestures.AnchoredDraggableState, java.lang.Object, float, kotlin.coroutines.Continuation):java.lang.Object */
    /* JADX WARN: Not passed register '(r5v0 'this' androidx.compose.foundation.gestures.AnchoredDraggableState A[IMMUTABLE_TYPE, THIS])' in method call: androidx.compose.foundation.gestures.AnchoredDraggableKt.animateToWithDecay$default(androidx.compose.foundation.gestures.AnchoredDraggableState, java.lang.Object, float, kotlin.coroutines.Continuation):java.lang.Object */
    @Deprecated
    public final Object settle(float f, Continuation continuation) {
        if (!getUsePreModifierChangeBehavior$foundation()) {
            InlineClassHelperKt.throwIllegalArgumentException("AnchoredDraggableState was configured through a constructor without providing positional and velocity threshold. This overload of settle has been deprecated. Please refer to AnchoredDraggableState#settle(animationSpec) for more information.");
        }
        Object currentValue = getCurrentValue();
        Object objAccess$computeTarget = AnchoredDraggableKt.access$computeTarget(getAnchors(), requireOffset(), f, getPositionalThreshold$foundation(), getVelocityThreshold$foundation());
        if (((Boolean) this.confirmValueChange.invoke(objAccess$computeTarget)).booleanValue()) {
            return AnchoredDraggableKt.animateToWithDecay(this, objAccess$computeTarget, f, getUsePreModifierChangeBehavior$foundation() ? getSnapAnimationSpec() : AnchoredDraggableDefaults.INSTANCE.getSnapAnimationSpec(), getUsePreModifierChangeBehavior$foundation() ? getDecayAnimationSpec() : AnchoredDraggableDefaults.INSTANCE.getDecayAnimationSpec(), continuation);
        }
        return AnchoredDraggableKt.animateToWithDecay$default(this, currentValue, f, continuation);
    }

    public final Object anchoredDrag(MutatePriority mutatePriority, Function3 function3, Continuation continuation) {
        Object objMutate = this.dragMutex.mutate(mutatePriority, new AnonymousClass2(null, function3), continuation);
        return objMutate == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMutate : Unit.INSTANCE;
    }

    public AnchoredDraggableState(Object obj, DraggableAnchors draggableAnchors) {
        this(obj);
        setAnchors(draggableAnchors);
        trySnapTo(obj);
    }

    @Deprecated
    public AnchoredDraggableState(Object obj, Function1 function1) {
        this(obj);
        this.confirmValueChange = function1;
    }

    @Deprecated
    public AnchoredDraggableState(Object obj, DraggableAnchors draggableAnchors, Function1 function1) {
        this(obj, function1);
        setAnchors(draggableAnchors);
        trySnapTo(obj);
    }
}
