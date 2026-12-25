package androidx.compose.material3;

import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ButtonShapes {
    private final Shape pressedShape;
    private final Shape shape;

    public ButtonShapes(Shape shape, Shape shape2) {
        this.shape = shape;
        this.pressedShape = shape2;
    }

    public final ButtonShapes copy(Shape shape, Shape shape2) {
        ButtonShapes$$ExternalSyntheticLambda0 buttonShapes$$ExternalSyntheticLambda0 = new ButtonShapes$$ExternalSyntheticLambda0(0);
        buttonShapes$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material3 = takeOrElse$material3(shape, buttonShapes$$ExternalSyntheticLambda0);
        ButtonShapes$$ExternalSyntheticLambda0 buttonShapes$$ExternalSyntheticLambda02 = new ButtonShapes$$ExternalSyntheticLambda0(1);
        buttonShapes$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return new ButtonShapes(shapeTakeOrElse$material3, takeOrElse$material3(shape2, buttonShapes$$ExternalSyntheticLambda02));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ButtonShapes)) {
            return false;
        }
        ButtonShapes buttonShapes = (ButtonShapes) obj;
        return Intrinsics.areEqual(this.shape, buttonShapes.shape) && Intrinsics.areEqual(this.pressedShape, buttonShapes.pressedShape);
    }

    public final Shape getPressedShape() {
        return this.pressedShape;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final int hashCode() {
        return this.pressedShape.hashCode() + (this.shape.hashCode() * 31);
    }

    public final Shape takeOrElse$material3(Shape shape, Function0 function0) {
        return shape == null ? (Shape) function0.invoke() : shape;
    }
}
