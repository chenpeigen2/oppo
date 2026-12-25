package androidx.compose.foundation;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class RectListNode extends Modifier.Node implements GlobalPositionAwareModifierNode {
    private Rect androidRect;
    private Function1 rect;

    public RectListNode(Function1 function1) {
        this.rect = function1;
    }

    public abstract MutableVector currentRects();

    public Function1 getRect() {
        return this.rect;
    }

    public final View getView() {
        return DelegatableNode_androidKt.requireView(this);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        MutableVector mutableVectorCurrentRects = currentRects();
        Rect rect = this.androidRect;
        if (rect != null) {
            mutableVectorCurrentRects.remove(rect);
        }
        updateRects(mutableVectorCurrentRects);
        this.androidRect = null;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public void onGloballyPositioned(LayoutCoordinates layoutCoordinates) {
        Rect rect;
        if (getRect() == null) {
            androidx.compose.ui.geometry.Rect rectBoundsInRoot = LayoutCoordinatesKt.boundsInRoot(layoutCoordinates);
            rect = new Rect(MathKt.roundToInt(rectBoundsInRoot.getLeft()), MathKt.roundToInt(rectBoundsInRoot.getTop()), MathKt.roundToInt(rectBoundsInRoot.getRight()), MathKt.roundToInt(rectBoundsInRoot.getBottom()));
        } else {
            Function1 rect2 = getRect();
            rect2.getClass();
            androidx.compose.ui.geometry.Rect rect3 = (androidx.compose.ui.geometry.Rect) rect2.invoke(layoutCoordinates);
            LayoutCoordinates layoutCoordinatesFindRootCoordinates = LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates);
            long jMo3829localPositionOfR5De75A = layoutCoordinatesFindRootCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates, rect3.m2856getTopLeftF1C5BW0());
            long jMo3829localPositionOfR5De75A2 = layoutCoordinatesFindRootCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates, rect3.m2857getTopRightF1C5BW0());
            long jMo3829localPositionOfR5De75A3 = layoutCoordinatesFindRootCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates, rect3.m2849getBottomLeftF1C5BW0());
            long jMo3829localPositionOfR5De75A4 = layoutCoordinatesFindRootCoordinates.mo3829localPositionOfR5De75A(layoutCoordinates, rect3.m2850getBottomRightF1C5BW0());
            int i = (int) (jMo3829localPositionOfR5De75A >> 32);
            int i2 = (int) (jMo3829localPositionOfR5De75A2 >> 32);
            int i3 = (int) (jMo3829localPositionOfR5De75A3 >> 32);
            int i4 = (int) (jMo3829localPositionOfR5De75A4 >> 32);
            int i5 = (int) (jMo3829localPositionOfR5De75A & 4294967295L);
            int i6 = (int) (jMo3829localPositionOfR5De75A2 & 4294967295L);
            int i7 = (int) (jMo3829localPositionOfR5De75A3 & 4294967295L);
            int i8 = (int) (jMo3829localPositionOfR5De75A4 & 4294967295L);
            rect = new Rect(MathKt.roundToInt(ComparisonsKt___ComparisonsJvmKt.minOf(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), MathKt.roundToInt(ComparisonsKt___ComparisonsJvmKt.minOf(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8))), MathKt.roundToInt(ComparisonsKt___ComparisonsJvmKt.maxOf(Float.intBitsToFloat(i), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), MathKt.roundToInt(ComparisonsKt___ComparisonsJvmKt.maxOf(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8))));
        }
        MutableVector mutableVectorCurrentRects = currentRects();
        Object obj = this.androidRect;
        if (obj != null) {
            mutableVectorCurrentRects.remove(obj);
        }
        if (!rect.isEmpty()) {
            mutableVectorCurrentRects.add(rect);
        }
        updateRects(mutableVectorCurrentRects);
        this.androidRect = rect;
    }

    public void setRect(Function1 function1) {
        this.rect = function1;
    }

    public abstract void updateRects(MutableVector mutableVector);
}
