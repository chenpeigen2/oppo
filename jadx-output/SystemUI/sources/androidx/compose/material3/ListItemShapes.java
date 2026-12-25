package androidx.compose.material3;

import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListItemShapes {
    private final Shape draggedShape;
    private final Shape focusedShape;
    private final Shape hoveredShape;
    private final Shape pressedShape;
    private final Shape selectedShape;
    private final Shape shape;

    public ListItemShapes(Shape shape, Shape shape2, Shape shape3, Shape shape4, Shape shape5, Shape shape6) {
        this.shape = shape;
        this.selectedShape = shape2;
        this.pressedShape = shape3;
        this.focusedShape = shape4;
        this.hoveredShape = shape5;
        this.draggedShape = shape6;
    }

    public final ListItemShapes copy(Shape shape, Shape shape2, Shape shape3, Shape shape4, Shape shape5, Shape shape6) {
        ListItemShapes$$ExternalSyntheticLambda0 listItemShapes$$ExternalSyntheticLambda0 = new ListItemShapes$$ExternalSyntheticLambda0(0);
        listItemShapes$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material3 = takeOrElse$material3(shape, listItemShapes$$ExternalSyntheticLambda0);
        ListItemShapes$$ExternalSyntheticLambda0 listItemShapes$$ExternalSyntheticLambda02 = new ListItemShapes$$ExternalSyntheticLambda0(1);
        listItemShapes$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material32 = takeOrElse$material3(shape2, listItemShapes$$ExternalSyntheticLambda02);
        ListItemShapes$$ExternalSyntheticLambda0 listItemShapes$$ExternalSyntheticLambda03 = new ListItemShapes$$ExternalSyntheticLambda0(2);
        listItemShapes$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material33 = takeOrElse$material3(shape3, listItemShapes$$ExternalSyntheticLambda03);
        ListItemShapes$$ExternalSyntheticLambda0 listItemShapes$$ExternalSyntheticLambda04 = new ListItemShapes$$ExternalSyntheticLambda0(3);
        listItemShapes$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material34 = takeOrElse$material3(shape4, listItemShapes$$ExternalSyntheticLambda04);
        ListItemShapes$$ExternalSyntheticLambda0 listItemShapes$$ExternalSyntheticLambda05 = new ListItemShapes$$ExternalSyntheticLambda0(4);
        listItemShapes$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material35 = takeOrElse$material3(shape5, listItemShapes$$ExternalSyntheticLambda05);
        ListItemShapes$$ExternalSyntheticLambda0 listItemShapes$$ExternalSyntheticLambda06 = new ListItemShapes$$ExternalSyntheticLambda0(5);
        listItemShapes$$ExternalSyntheticLambda06.f$0 = this;
        VarHandle.storeStoreFence();
        return new ListItemShapes(shapeTakeOrElse$material3, shapeTakeOrElse$material32, shapeTakeOrElse$material33, shapeTakeOrElse$material34, shapeTakeOrElse$material35, takeOrElse$material3(shape6, listItemShapes$$ExternalSyntheticLambda06));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ListItemShapes)) {
            return false;
        }
        ListItemShapes listItemShapes = (ListItemShapes) obj;
        return Intrinsics.areEqual(this.shape, listItemShapes.shape) && Intrinsics.areEqual(this.selectedShape, listItemShapes.selectedShape) && Intrinsics.areEqual(this.pressedShape, listItemShapes.pressedShape) && Intrinsics.areEqual(this.focusedShape, listItemShapes.focusedShape) && Intrinsics.areEqual(this.hoveredShape, listItemShapes.hoveredShape) && Intrinsics.areEqual(this.draggedShape, listItemShapes.draggedShape);
    }

    public final Shape getDraggedShape() {
        return this.draggedShape;
    }

    public final Shape getFocusedShape() {
        return this.focusedShape;
    }

    public final Shape getHoveredShape() {
        return this.hoveredShape;
    }

    public final Shape getPressedShape() {
        return this.pressedShape;
    }

    public final Shape getSelectedShape() {
        return this.selectedShape;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final int hashCode() {
        return this.draggedShape.hashCode() + ((this.hoveredShape.hashCode() + ((this.focusedShape.hashCode() + ((this.pressedShape.hashCode() + ((this.selectedShape.hashCode() + (this.shape.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final Shape takeOrElse$material3(Shape shape, Function0 function0) {
        return shape == null ? (Shape) function0.invoke() : shape;
    }
}
