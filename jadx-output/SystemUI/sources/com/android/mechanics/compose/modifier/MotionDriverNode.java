package com.android.mechanics.compose.modifier;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntOffset;
import com.android.mechanics.GestureContext;
import com.android.mechanics.ManagedMotionValue;
import com.android.mechanics.MotionValueCollection;
import com.android.mechanics.compose.modifier.MotionDriver;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MotionDriverNode extends Modifier.Node implements TraversableNode, LayoutModifierNode, MotionDriver, CompositionLocalConsumerModifierNode {
    private LayoutCoordinates driverCoordinates;
    private final GestureContext initialGestureContext;
    public int lookAheadHeight;
    private final MotionValueCollection motionValues;
    private final Object traverseKey = "MotionDriverNode";
    private final MutableState verticalState$delegate = SnapshotStateKt.mutableStateOf(MotionDriver.State.MinValue, SnapshotStateKt.structuralEqualityPolicy());
    private final MutableFloatState input$delegate = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.mechanics.compose.modifier.MotionDriverNode$onAttach$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MotionDriverNode.this.new AnonymousClass1(continuation);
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
                MotionValueCollection motionValueCollection = MotionDriverNode.this.motionValues;
                this.label = 1;
                if (motionValueCollection.keepRunning(this) == coroutine_suspended) {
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

    public static Unit $r8$lambda$FK30THrA9hWXRR6n04GUuGi8XCs(MotionDriverNode motionDriverNode, Placeable placeable, Placeable.PlacementScope placementScope) {
        motionDriverNode.driverCoordinates = placementScope.getCoordinates();
        placementScope.m3854place70tqf50(placeable, IntOffset.Companion.m4554getZeronOccac(), 0.0f);
        return Unit.INSTANCE;
    }

    public MotionDriverNode(Function0 function0, String str) {
        GestureContext gestureContext = (GestureContext) function0.invoke();
        this.initialGestureContext = gestureContext;
        this.motionValues = new MotionValueCollection(new MotionDriverNode$motionValues$1(this, MotionDriverNode.class, "input", "getInput()F", 0), gestureContext, 0.01f, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getInput() {
        return this.input$delegate.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setInput(float f) {
        ((SnapshotMutableFloatStateImpl) this.input$delegate).setFloatValue(f);
    }

    @Override // com.android.mechanics.compose.modifier.MotionDriver
    /* renamed from: driverOffset-tuRUvjQ */
    public long mo5177driverOffsettuRUvjQ(Placeable.PlacementScope placementScope) {
        LayoutCoordinates layoutCoordinates = this.driverCoordinates;
        if (layoutCoordinates == null) {
            Path$$ExternalSyntheticBUOutline0.m("No driver coordinates");
            return 0L;
        }
        LayoutCoordinates coordinates = placementScope.getCoordinates();
        if (coordinates != null) {
            return layoutCoordinates.mo3830localPositionOfS_NoaFU(coordinates, Offset.Companion.m2843getZeroF1C5BW0(), (6 & 4) != 0);
        }
        Path$$ExternalSyntheticBUOutline0.m("No child coordinates");
        return 0L;
    }

    @Override // androidx.compose.ui.node.TraversableNode
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    @Override // com.android.mechanics.compose.modifier.MotionDriver
    public MotionDriver.State getVerticalState() {
        return (MotionDriver.State) this.verticalState$delegate.getValue();
    }

    @Override // com.android.mechanics.compose.modifier.MotionDriver
    public ManagedMotionValue maxHeightDriven(Function0 function0, String str) {
        return this.motionValues.create(function0, str);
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
        if (measureScope.isLookingAhead()) {
            this.lookAheadHeight = placeableMo3825measureBRTryo0.getHeight();
        } else {
            int height = placeableMo3825measureBRTryo0.getHeight();
            setVerticalState(height == 0 ? MotionDriver.State.MinValue : height == this.lookAheadHeight ? MotionDriver.State.MaxValue : MotionDriver.State.Transition);
            setInput(Constraints.m4497getMaxHeightimpl(j));
        }
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height2 = placeableMo3825measureBRTryo0.getHeight();
        MotionDriverNode$$ExternalSyntheticLambda0 motionDriverNode$$ExternalSyntheticLambda0 = new MotionDriverNode$$ExternalSyntheticLambda0();
        motionDriverNode$$ExternalSyntheticLambda0.f$0 = this;
        motionDriverNode$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height2, null, motionDriverNode$$ExternalSyntheticLambda0, 4, null);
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
        BuildersKt.launch$default(getCoroutineScope(), Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2);
    }

    public void setVerticalState(MotionDriver.State state) {
        this.verticalState$delegate.setValue(state);
    }
}
