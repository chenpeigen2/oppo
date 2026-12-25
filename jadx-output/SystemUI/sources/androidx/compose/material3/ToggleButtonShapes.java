package androidx.compose.material3;

import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ToggleButtonShapes {
    private final Shape checkedShape;
    private final Shape pressedShape;
    private final Shape shape;

    public ToggleButtonShapes(Shape shape, Shape shape2, Shape shape3) {
        this.shape = shape;
        this.pressedShape = shape2;
        this.checkedShape = shape3;
    }

    public final ToggleButtonShapes copy(Shape shape, Shape shape2, Shape shape3) {
        ToggleButtonShapes$$ExternalSyntheticLambda0 toggleButtonShapes$$ExternalSyntheticLambda0 = new ToggleButtonShapes$$ExternalSyntheticLambda0(0);
        toggleButtonShapes$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material3 = takeOrElse$material3(shape, toggleButtonShapes$$ExternalSyntheticLambda0);
        ToggleButtonShapes$$ExternalSyntheticLambda0 toggleButtonShapes$$ExternalSyntheticLambda02 = new ToggleButtonShapes$$ExternalSyntheticLambda0(1);
        toggleButtonShapes$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material32 = takeOrElse$material3(shape2, toggleButtonShapes$$ExternalSyntheticLambda02);
        ToggleButtonShapes$$ExternalSyntheticLambda0 toggleButtonShapes$$ExternalSyntheticLambda03 = new ToggleButtonShapes$$ExternalSyntheticLambda0(2);
        toggleButtonShapes$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        return new ToggleButtonShapes(shapeTakeOrElse$material3, shapeTakeOrElse$material32, takeOrElse$material3(shape3, toggleButtonShapes$$ExternalSyntheticLambda03));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ToggleButtonShapes)) {
            return false;
        }
        ToggleButtonShapes toggleButtonShapes = (ToggleButtonShapes) obj;
        return Intrinsics.areEqual(this.shape, toggleButtonShapes.shape) && Intrinsics.areEqual(this.pressedShape, toggleButtonShapes.pressedShape) && Intrinsics.areEqual(this.checkedShape, toggleButtonShapes.checkedShape);
    }

    public final Shape getCheckedShape() {
        return this.checkedShape;
    }

    public final Shape getPressedShape() {
        return this.pressedShape;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final int hashCode() {
        return this.checkedShape.hashCode() + ((this.pressedShape.hashCode() + (this.shape.hashCode() * 31)) * 31);
    }

    public final Shape takeOrElse$material3(Shape shape, Function0 function0) {
        return shape == null ? (Shape) function0.invoke() : shape;
    }
}
