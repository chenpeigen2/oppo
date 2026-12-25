package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.gestures.DragEvent;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.Velocity;
import androidx.compose.ui.unit.VelocityKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AnchoredDraggableNode extends DragGestureNode {
    private Density density;
    private FlingBehavior flingBehavior;
    private Orientation orientation;
    private OverscrollEffect overscrollEffect;
    public FlingBehavior resolvedFlingBehavior;
    private Boolean reverseDirection;
    private Boolean startDragImmediately;
    private AnchoredDraggableState state;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$drag$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function2 $forEachDelta;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AnchoredDraggableNode this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function2 function2, AnchoredDraggableNode anchoredDraggableNode, Continuation continuation) {
            super(3, continuation);
            this.$forEachDelta = function2;
            this.this$0 = anchoredDraggableNode;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$forEachDelta, this.this$0, (Continuation) obj3);
            anonymousClass2.L$0 = (AnchoredDraggableState$anchoredDragScope$1) obj;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) this.L$0;
                Function2 function2 = this.$forEachDelta;
                AnchoredDraggableNode anchoredDraggableNode = this.this$0;
                AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0 = new AnchoredDraggableNode$drag$2$$ExternalSyntheticLambda0(0);
                anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0.f$0 = anchoredDraggableNode;
                anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0.f$1 = anchoredDraggableState$anchoredDragScope$1;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (function2.invoke(anchoredDraggableNode$drag$2$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
    /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DragEvent.DragStopped $event;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1, reason: invalid class name and collision with other inner class name */
        final class C00021 extends SuspendLambda implements Function2 {
            /* synthetic */ long J$0;
            int label;
            final /* synthetic */ AnchoredDraggableNode this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00021(AnchoredDraggableNode anchoredDraggableNode, Continuation continuation) {
                super(2, continuation);
                this.this$0 = anchoredDraggableNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00021 c00021 = new C00021(this.this$0, continuation);
                c00021.J$0 = ((Velocity) obj).packedValue;
                return c00021;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00021) create(Velocity.m4600boximpl(((Velocity) obj).packedValue), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                long jM246access$toVelocityadjELrA;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    long j = this.J$0;
                    AnchoredDraggableNode anchoredDraggableNode = this.this$0;
                    float fM243access$toFloatTH1AsA0 = AnchoredDraggableNode.m243access$toFloatTH1AsA0(anchoredDraggableNode, j);
                    this.J$0 = j;
                    this.label = 1;
                    obj = AnchoredDraggableNode.access$fling(anchoredDraggableNode, fM243access$toFloatTH1AsA0, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    jM246access$toVelocityadjELrA = j;
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    jM246access$toVelocityadjELrA = this.J$0;
                    ResultKt.throwOnFailure(obj);
                }
                float fFloatValue = ((Number) obj).floatValue();
                float fRequireOffset = this.this$0.state.requireOffset();
                float fMinPosition = ((DefaultDraggableAnchors) this.this$0.state.getAnchors()).minPosition();
                if (fRequireOffset >= ((DefaultDraggableAnchors) this.this$0.state.getAnchors()).maxPosition() || fRequireOffset <= fMinPosition) {
                    jM246access$toVelocityadjELrA = AnchoredDraggableNode.m246access$toVelocityadjELrA(this.this$0, fFloatValue);
                }
                return Velocity.m4600boximpl(jM246access$toVelocityadjELrA);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DragEvent.DragStopped dragStopped, Continuation continuation) {
            super(2, continuation);
            this.$event = dragStopped;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AnchoredDraggableNode.this.new AnonymousClass1(this.$event, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
        
            if (androidx.compose.foundation.gestures.AnchoredDraggableNode.access$fling(r5, r8, r7) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
        
            if (r1.mo122applyToFlingBMRW4eQ(r4, r8, r7) == r0) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1a
                if (r1 == r4) goto L16
                if (r1 != r3) goto L10
                goto L16
            L10:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
                return r2
            L16:
                kotlin.ResultKt.throwOnFailure(r8)
                goto L69
            L1a:
                kotlin.ResultKt.throwOnFailure(r8)
                androidx.compose.foundation.gestures.AnchoredDraggableNode r8 = androidx.compose.foundation.gestures.AnchoredDraggableNode.this
                androidx.compose.foundation.gestures.DragEvent$DragStopped r1 = r7.$event
                long r5 = r1.m269getVelocity9UxMQ8M()
                boolean r1 = r8.isReverseDirection$1()
                if (r1 == 0) goto L32
                r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            L2d:
                long r5 = androidx.compose.ui.unit.Velocity.m4606timesadjELrA(r1, r5)
                goto L35
            L32:
                r1 = 1065353216(0x3f800000, float:1.0)
                goto L2d
            L35:
                float r8 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m243access$toFloatTH1AsA0(r8, r5)
                androidx.compose.foundation.gestures.AnchoredDraggableNode r1 = androidx.compose.foundation.gestures.AnchoredDraggableNode.this
                androidx.compose.foundation.OverscrollEffect r1 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getOverscrollEffect$p(r1)
                androidx.compose.foundation.gestures.AnchoredDraggableNode r5 = androidx.compose.foundation.gestures.AnchoredDraggableNode.this
                if (r1 != 0) goto L4c
                r7.label = r4
                java.lang.Object r7 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$fling(r5, r8, r7)
                if (r7 != r0) goto L69
                goto L68
            L4c:
                androidx.compose.foundation.OverscrollEffect r1 = androidx.compose.foundation.gestures.AnchoredDraggableNode.access$getOverscrollEffect$p(r5)
                r1.getClass()
                androidx.compose.foundation.gestures.AnchoredDraggableNode r4 = androidx.compose.foundation.gestures.AnchoredDraggableNode.this
                long r4 = androidx.compose.foundation.gestures.AnchoredDraggableNode.m246access$toVelocityadjELrA(r4, r8)
                androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1 r8 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$onDragStopped$1$1
                androidx.compose.foundation.gestures.AnchoredDraggableNode r6 = androidx.compose.foundation.gestures.AnchoredDraggableNode.this
                r8.<init>(r6, r2)
                r7.label = r3
                java.lang.Object r7 = r1.mo122applyToFlingBMRW4eQ(r4, r8, r7)
                if (r7 != r0) goto L69
            L68:
                return r0
            L69:
                kotlin.Unit r7 = kotlin.Unit.INSTANCE
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableNode.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AnchoredDraggableNode(AnchoredDraggableState anchoredDraggableState, Orientation orientation, boolean z, Boolean bool, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, Boolean bool2, FlingBehavior flingBehavior) {
        super(AnchoredDraggableKt.AlwaysDrag, z, mutableInteractionSource, orientation);
        this.state = anchoredDraggableState;
        this.orientation = orientation;
        this.reverseDirection = bool;
        this.overscrollEffect = overscrollEffect;
        this.startDragImmediately = bool2;
        this.flingBehavior = flingBehavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$fling(androidx.compose.foundation.gestures.AnchoredDraggableNode r6, float r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1
            if (r0 == 0) goto L16
            r0 = r8
            androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1 r0 = (androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1 r0 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$1
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L34
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.internal.Ref$FloatRef r6 = (kotlin.jvm.internal.Ref$FloatRef) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L71
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L3a:
            kotlin.ResultKt.throwOnFailure(r8)
            return r8
        L3e:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.compose.foundation.gestures.AnchoredDraggableState r8 = r6.state
            boolean r8 = r8.getUsePreModifierChangeBehavior$foundation()
            if (r8 == 0) goto L55
            androidx.compose.foundation.gestures.AnchoredDraggableState r6 = r6.state
            r0.label = r5
            java.lang.Object r6 = r6.settle(r7, r0)
            if (r6 != r1) goto L54
            goto L6f
        L54:
            return r6
        L55:
            kotlin.jvm.internal.Ref$FloatRef r8 = new kotlin.jvm.internal.Ref$FloatRef
            r8.<init>()
            r8.element = r7
            androidx.compose.foundation.gestures.AnchoredDraggableState r2 = r6.state
            androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2 r5 = new androidx.compose.foundation.gestures.AnchoredDraggableNode$fling$2
            r5.<init>(r6, r8, r7, r3)
            r0.L$0 = r8
            r0.label = r4
            androidx.compose.foundation.MutatePriority r6 = androidx.compose.foundation.MutatePriority.Default
            java.lang.Object r6 = r2.anchoredDrag(r6, r5, r0)
            if (r6 != r1) goto L70
        L6f:
            return r1
        L70:
            r6 = r8
        L71:
            float r6 = r6.element
            java.lang.Float r6 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.AnchoredDraggableNode.access$fling(androidx.compose.foundation.gestures.AnchoredDraggableNode, float, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* renamed from: access$toFloat-TH1AsA0, reason: not valid java name */
    public static final float m243access$toFloatTH1AsA0(AnchoredDraggableNode anchoredDraggableNode, long j) {
        return anchoredDraggableNode.orientation == Orientation.Vertical ? Velocity.m4603getYimpl(j) : Velocity.m4602getXimpl(j);
    }

    /* renamed from: access$toOffset-tuRUvjQ, reason: not valid java name */
    public static final long m245access$toOffsettuRUvjQ(AnchoredDraggableNode anchoredDraggableNode, float f) {
        Orientation orientation = anchoredDraggableNode.orientation;
        float f2 = orientation == Orientation.Horizontal ? f : 0.0f;
        if (orientation != Orientation.Vertical) {
            f = 0.0f;
        }
        return (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    /* renamed from: access$toVelocity-adjELrA, reason: not valid java name */
    public static final long m246access$toVelocityadjELrA(AnchoredDraggableNode anchoredDraggableNode, float f) {
        Orientation orientation = anchoredDraggableNode.orientation;
        float f2 = orientation == Orientation.Horizontal ? f : 0.0f;
        if (orientation != Orientation.Vertical) {
            f = 0.0f;
        }
        return VelocityKt.Velocity(f2, f);
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public Object drag(Function2 function2, Continuation continuation) {
        Object objAnchoredDrag = this.state.anchoredDrag(MutatePriority.Default, new AnonymousClass2(function2, this, null), continuation);
        return objAnchoredDrag == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAnchoredDrag : Unit.INSTANCE;
    }

    public final FlingBehavior getResolvedFlingBehavior() {
        FlingBehavior flingBehavior = this.resolvedFlingBehavior;
        if (flingBehavior != null) {
            return flingBehavior;
        }
        return null;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode, androidx.compose.ui.node.PointerInputModifierNode
    /* renamed from: getTouchBoundsExpansion-RZrCHBk */
    public /* bridge */ /* synthetic */ long mo114getTouchBoundsExpansionRZrCHBk() {
        return super.mo114getTouchBoundsExpansionRZrCHBk();
    }

    public final boolean isReverseDirection$1() {
        Boolean bool = this.reverseDirection;
        if (bool == null) {
            return DelegatableNodeKt.requireLayoutDirection(this) == LayoutDirection.Rtl && this.orientation == Orientation.Horizontal;
        }
        bool.getClass();
        return bool.booleanValue();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        updateFlingBehavior(this.flingBehavior);
    }

    @Override // androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.PointerInputModifierNode
    public final void onDensityChange() {
        onCancelPointerInput();
        if (this.isAttached) {
            Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
            Density density = this.density;
            if (density == null || !density.equals(densityRequireDensity)) {
                this.density = densityRequireDensity;
                updateFlingBehavior(this.flingBehavior);
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    /* renamed from: onDragStarted-k-4lQ0M, reason: not valid java name */
    public final void mo247onDragStartedk4lQ0M(long j) {
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public void onDragStopped(DragEvent.DragStopped dragStopped) {
        if (this.isAttached) {
            BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass1(dragStopped, null), 3);
        }
    }

    public final void setResolvedFlingBehavior(FlingBehavior flingBehavior) {
        this.resolvedFlingBehavior = flingBehavior;
    }

    @Override // androidx.compose.foundation.gestures.DragGestureNode
    public final boolean startDragImmediately() {
        Boolean bool = this.startDragImmediately;
        return bool != null ? bool.booleanValue() : this.state.isAnimationRunning();
    }

    public final void update(AnchoredDraggableState anchoredDraggableState, Orientation orientation, boolean z, Boolean bool, MutableInteractionSource mutableInteractionSource, OverscrollEffect overscrollEffect, Boolean bool2, FlingBehavior flingBehavior) {
        boolean z2;
        this.flingBehavior = flingBehavior;
        boolean z3 = true;
        if (Intrinsics.areEqual(this.state, anchoredDraggableState)) {
            z2 = false;
        } else {
            this.state = anchoredDraggableState;
            updateFlingBehavior(flingBehavior);
            z2 = true;
        }
        if (this.orientation != orientation) {
            this.orientation = orientation;
            z2 = true;
        }
        if (Intrinsics.areEqual(this.reverseDirection, bool)) {
            z3 = z2;
        } else {
            this.reverseDirection = bool;
        }
        this.startDragImmediately = bool2;
        this.overscrollEffect = overscrollEffect;
        update(((DragGestureNode) this).canDrag, z, mutableInteractionSource, orientation, z3);
    }

    public final void updateFlingBehavior(FlingBehavior flingBehavior) {
        if (flingBehavior == null) {
            AnchoredDraggableDefaults anchoredDraggableDefaults = AnchoredDraggableDefaults.INSTANCE;
            AnimationSpec snapAnimationSpec = anchoredDraggableDefaults.getSnapAnimationSpec();
            Function1 positionalThreshold = anchoredDraggableDefaults.getPositionalThreshold();
            Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
            this.density = densityRequireDensity;
            flingBehavior = AnchoredDraggableKt.anchoredDraggableFlingBehavior(this.state, densityRequireDensity, positionalThreshold, snapAnimationSpec);
        }
        setResolvedFlingBehavior(flingBehavior);
    }
}
