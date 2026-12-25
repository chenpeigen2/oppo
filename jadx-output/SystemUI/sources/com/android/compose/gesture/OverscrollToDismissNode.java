package com.android.compose.gesture;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.compose.gesture.NestedDraggable;
import com.android.mechanics.DistanceGestureContext;
import com.android.mechanics.MotionValue;
import com.android.mechanics.debug.DebugMotionValueNode;
import com.android.mechanics.effects.MagneticDetach$Defaults;
import com.android.mechanics.effects.MagneticDetach$State;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.SemanticValueKt;
import com.android.mechanics.spec.builder.ComposeMotionBuilderContext;
import com.android.mechanics.spec.builder.MotionBuilderContextKt;
import com.android.mechanics.spec.builder.MotionSpecBuilderKt;
import com.android.mechanics.spring.SpringParametersKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class OverscrollToDismissNode extends DelegatingNode implements LayoutModifierNode, CompositionLocalConsumerModifierNode, ObserverModifierNode, NestedDraggable, NestedDraggable.Controller {
    public int contentBoxWidth;
    private NestedDraggableRootNode delegateNode;
    public ComposeMotionBuilderContext motionBuilderContext;
    public MotionValue motionValue;
    private Job motionValueJob;
    private Function0 onDismissed;
    public static final Companion Companion = new Companion();
    private static final SemanticKey isDismissedState = new SemanticKey("isDismissed");
    public static final float AbortVelocity = Dp.m4514constructorimpl(100.0f);
    public static final long SnapBackSpring = SpringParametersKt.SpringParameters(550.0f, 0.95f);
    private final DistanceGestureContext gestureContext = new DistanceGestureContext(0.0f, InputDirection.Max, 1.0f);
    private final MutableState dragState$delegate = SnapshotStateKt.mutableStateOf(DragState.Idle.INSTANCE, SnapshotStateKt.structuralEqualityPolicy());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getAbortVelocity-D9Ej5fM, reason: not valid java name */
        public final float m4951getAbortVelocityD9Ej5fM() {
            return OverscrollToDismissNode.AbortVelocity;
        }

        /* renamed from: getSnapBackSpring-Xm82nJY, reason: not valid java name */
        public final long m4952getSnapBackSpringXm82nJY() {
            return OverscrollToDismissNode.SnapBackSpring;
        }

        public final SemanticKey isDismissedState() {
            return OverscrollToDismissNode.isDismissedState;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DragState {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Dismissed implements DragState {
            public final float targetOffset;

            public Dismissed(float f) {
                this.targetOffset = f;
            }

            public final Dismissed copy(float f) {
                return new Dismissed(f);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Dismissed) && Float.compare(this.targetOffset, ((Dismissed) obj).targetOffset) == 0;
            }

            public final float getTargetOffset() {
                return this.targetOffset;
            }

            public final int hashCode() {
                return Float.hashCode(this.targetOffset);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(this.targetOffset, "Dismissed(targetOffset=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Dragging implements DragState {
            public final float sign;

            public Dragging(float f) {
                this.sign = f;
            }

            public final Dragging copy(float f) {
                return new Dragging(f);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Dragging) && Float.compare(this.sign, ((Dragging) obj).sign) == 0;
            }

            public final float getSign() {
                return this.sign;
            }

            public final int hashCode() {
                return Float.hashCode(this.sign);
            }

            public String toString() {
                return ListPopupWindow$$ExternalSyntheticOutline0.m(this.sign, "Dragging(sign=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Idle implements DragState {
            public static final Idle INSTANCE = new Idle();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.gesture.OverscrollToDismissNode$onAttach$2, reason: invalid class name */
    final /* synthetic */ class AnonymousClass2 extends PropertyReference0Impl {
        @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.jvm.internal.PropertyReference0, kotlin.reflect.KProperty0
        public Object get() {
            return ((State) this.receiver).getValue();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.compose.gesture.OverscrollToDismissNode$onAttach$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OverscrollToDismissNode.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OverscrollToDismissNode overscrollToDismissNode = OverscrollToDismissNode.this;
                this.label = 1;
                if (OverscrollToDismissNode.access$keepRunningUntilDismissed(overscrollToDismissNode, this) == coroutine_suspended) {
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

    /* renamed from: $r8$lambda$-mB8-udWe2jaHKfQGlFmAhnPW14, reason: not valid java name */
    public static boolean m4950$r8$lambda$mB8udWe2jaHKfQGlFmAhnPW14(MotionValue motionValue) {
        Boolean bool = (Boolean) motionValue.get(isDismissedState);
        return ((bool != null ? bool.booleanValue() : false) && motionValue.isStable()) ? false : true;
    }

    public static Unit $r8$lambda$FHiMgjFIh9wO5wyGoUiyCr3m7OU(OverscrollToDismissNode overscrollToDismissNode) {
        overscrollToDismissNode.gestureContext.setDirectionChangeSlop(((ViewConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(overscrollToDismissNode, CompositionLocalsKt.getLocalViewConfiguration())).getTouchSlop());
        return Unit.INSTANCE;
    }

    public static MotionSpec $r8$lambda$sOkQa_KAMSCyw9cfpPvCf0CfgqY(OverscrollToDismissNode overscrollToDismissNode) {
        ComposeMotionBuilderContext composeMotionBuilderContext = overscrollToDismissNode.motionBuilderContext;
        if (composeMotionBuilderContext == null) {
            composeMotionBuilderContext = null;
        }
        DragState dragState = overscrollToDismissNode.getDragState();
        boolean zAreEqual = Intrinsics.areEqual(dragState, DragState.Idle.INSTANCE);
        long j = SnapBackSpring;
        if (zAreEqual) {
            return MotionSpecBuilderKt.m5271fixedSpatialValueSpecsSCGfME$default(composeMotionBuilderContext, 0.0f, j, 4);
        }
        if (dragState instanceof DragState.Dragging) {
            return MotionSpecBuilderKt.m5275spatialMotionSpec4OEwqks$default(composeMotionBuilderContext, null, new OverscrollToDismissNode$$ExternalSyntheticLambda4(1), 15);
        }
        if (dragState instanceof DragState.Dismissed) {
            return MotionSpecBuilderKt.m5270fixedSpatialValueSpecsSCGfME(composeMotionBuilderContext, ((DragState.Dismissed) overscrollToDismissNode.getDragState()).getTargetOffset(), j, CollectionsKt__CollectionsJVMKt.listOf(SemanticValueKt.with(isDismissedState, Boolean.TRUE)));
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public OverscrollToDismissNode(Orientation orientation, boolean z, Function0 function0) {
        this.onDismissed = function0;
        this.delegateNode = (NestedDraggableRootNode) delegate(new NestedDraggableRootNode(this, orientation, null, z, true));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object access$keepRunningUntilDismissed(com.android.compose.gesture.OverscrollToDismissNode r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1 r0 = (com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1 r0 = new com.android.compose.gesture.OverscrollToDismissNode$keepRunningUntilDismissed$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L33
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L33:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.mechanics.MotionValue r6 = r5.motionValue
            if (r6 != 0) goto L3b
            goto L3c
        L3b:
            r3 = r6
        L3c:
            com.android.compose.gesture.OverscrollToDismissNode$$ExternalSyntheticLambda4 r6 = new com.android.compose.gesture.OverscrollToDismissNode$$ExternalSyntheticLambda4
            r2 = 0
            r6.<init>(r2)
            r0.label = r4
            java.lang.Object r6 = r3.keepRunningWhile(r6, r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            kotlin.jvm.functions.Function0 r5 = r5.onDismissed
            r5.invoke()
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.gesture.OverscrollToDismissNode.access$keepRunningUntilDismissed(com.android.compose.gesture.OverscrollToDismissNode, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    private final DragState getDragState() {
        return (DragState) this.dragState$delegate.getValue();
    }

    private final void setDragState(DragState dragState) {
        this.dragState$delegate.setValue(dragState);
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public boolean getAutoStopNestedDrags() {
        return true;
    }

    public final Function0 getOnDismissed() {
        return this.onDismissed;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
        this.contentBoxWidth = placeableMo3825measureBRTryo0.getMeasuredWidth();
        int measuredWidth = placeableMo3825measureBRTryo0.getMeasuredWidth();
        int measuredHeight = placeableMo3825measureBRTryo0.getMeasuredHeight();
        OverscrollToDismissNode$$ExternalSyntheticLambda0 overscrollToDismissNode$$ExternalSyntheticLambda0 = new OverscrollToDismissNode$$ExternalSyntheticLambda0();
        overscrollToDismissNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        overscrollToDismissNode$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, overscrollToDismissNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        this.motionBuilderContext = MotionBuilderContextKt.motionBuilderContext(this);
        OverscrollToDismissNode$$ExternalSyntheticLambda1 overscrollToDismissNode$$ExternalSyntheticLambda1 = new OverscrollToDismissNode$$ExternalSyntheticLambda1(0);
        overscrollToDismissNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        State stateDerivedStateOf = SnapshotStateKt.derivedStateOf(overscrollToDismissNode$$ExternalSyntheticLambda1);
        OverscrollToDismissNode$$ExternalSyntheticLambda1 overscrollToDismissNode$$ExternalSyntheticLambda12 = new OverscrollToDismissNode$$ExternalSyntheticLambda1(1);
        overscrollToDismissNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        MotionValue motionValue = new MotionValue(overscrollToDismissNode$$ExternalSyntheticLambda12, this.gestureContext, new AnonymousClass2(stateDerivedStateOf, State.class, "value", "getValue()Ljava/lang/Object;", 0), (String) null, 0.0f, 56);
        this.motionValue = motionValue;
        delegate(new DebugMotionValueNode(motionValue));
        onObservedReadsChanged();
        this.motionValueJob = BuildersKt.launch$default(getCoroutineScope(), null, null, new AnonymousClass3(null), 3);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        Job job = this.motionValueJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public final float onDrag(float f) {
        if (!(getDragState() instanceof DragState.Dragging)) {
            return 0.0f;
        }
        float dragOffset = this.gestureContext.getDragOffset();
        float dragOffset2 = this.gestureContext.getDragOffset() + f;
        float sign = ((DragState.Dragging) getDragState()).getSign();
        float f2 = dragOffset2 * sign;
        float f3 = (f2 >= 0.0f ? f2 : 0.0f) * sign;
        this.gestureContext.setDragOffset(f3);
        return f3 - dragOffset;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    /* renamed from: onDragStarted-w4f02Oo */
    public NestedDraggable.Controller mo4871onDragStartedw4f02Oo(long j, float f, int i, PointerType pointerType) {
        this.gestureContext.reset(0.0f, f < 0.0f ? InputDirection.Min : InputDirection.Max);
        setDragState(new DragState.Dragging(f));
        return this;
    }

    @Override // com.android.compose.gesture.NestedDraggable.Controller
    public Object onDragStopped(float f, Function1 function1, Continuation continuation) {
        MotionValue motionValue = this.motionValue;
        if (motionValue == null) {
            motionValue = null;
        }
        MagneticDetach$State magneticDetach$State = (MagneticDetach$State) motionValue.get(MagneticDetach$Defaults.INSTANCE.getAttachDetachState());
        Density densityRequireDensity = DelegatableNodeKt.requireDensity(this);
        MotionValue motionValue2 = this.motionValue;
        float fSignum = Math.signum((motionValue2 != null ? motionValue2 : null).getOutput());
        setDragState((magneticDetach$State == MagneticDetach$State.Attached || (magneticDetach$State == MagneticDetach$State.Detached && ((Math.abs(f) > densityRequireDensity.mo239toPx0680j_4(AbortVelocity) ? 1 : (Math.abs(f) == densityRequireDensity.mo239toPx0680j_4(AbortVelocity) ? 0 : -1)) > 0 && (Math.signum(f) > fSignum ? 1 : (Math.signum(f) == fSignum ? 0 : -1)) != 0))) ? DragState.Idle.INSTANCE : new DragState.Dismissed(this.contentBoxWidth * fSignum));
        return Boxing.boxFloat(f);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        OverscrollToDismissNode$$ExternalSyntheticLambda1 overscrollToDismissNode$$ExternalSyntheticLambda1 = new OverscrollToDismissNode$$ExternalSyntheticLambda1(2);
        overscrollToDismissNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, overscrollToDismissNode$$ExternalSyntheticLambda1);
    }

    public final void setOnDismissed(Function0 function0) {
        this.onDismissed = function0;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPreScroll(float f) {
        MotionValue motionValue = this.motionValue;
        if (motionValue == null) {
            motionValue = null;
        }
        Boolean bool = (Boolean) motionValue.get(isDismissedState);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public boolean shouldStartDrag(PointerInputChange pointerInputChange) {
        return false;
    }

    public final void update(Orientation orientation, boolean z, Function0 function0) {
        this.onDismissed = function0;
        this.delegateNode.update(this, orientation, null, z, true);
    }
}
