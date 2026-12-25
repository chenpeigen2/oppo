package androidx.compose.material3;

import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class IconToggleButtonShapes {
    private final Shape checkedShape;
    private final Shape pressedShape;
    private final Shape shape;

    public IconToggleButtonShapes(Shape shape, Shape shape2, Shape shape3) {
        this.shape = shape;
        this.pressedShape = shape2;
        this.checkedShape = shape3;
    }

    public final IconToggleButtonShapes copy(Shape shape, Shape shape2, Shape shape3) {
        IconToggleButtonShapes$$ExternalSyntheticLambda0 iconToggleButtonShapes$$ExternalSyntheticLambda0 = new IconToggleButtonShapes$$ExternalSyntheticLambda0(0);
        iconToggleButtonShapes$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material3 = takeOrElse$material3(shape, iconToggleButtonShapes$$ExternalSyntheticLambda0);
        IconToggleButtonShapes$$ExternalSyntheticLambda0 iconToggleButtonShapes$$ExternalSyntheticLambda02 = new IconToggleButtonShapes$$ExternalSyntheticLambda0(1);
        iconToggleButtonShapes$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material32 = takeOrElse$material3(shape2, iconToggleButtonShapes$$ExternalSyntheticLambda02);
        IconToggleButtonShapes$$ExternalSyntheticLambda0 iconToggleButtonShapes$$ExternalSyntheticLambda03 = new IconToggleButtonShapes$$ExternalSyntheticLambda0(2);
        iconToggleButtonShapes$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        return new IconToggleButtonShapes(shapeTakeOrElse$material3, shapeTakeOrElse$material32, takeOrElse$material3(shape3, iconToggleButtonShapes$$ExternalSyntheticLambda03));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof IconToggleButtonShapes)) {
            return false;
        }
        IconToggleButtonShapes iconToggleButtonShapes = (IconToggleButtonShapes) obj;
        return Intrinsics.areEqual(this.shape, iconToggleButtonShapes.shape) && Intrinsics.areEqual(this.pressedShape, iconToggleButtonShapes.pressedShape) && Intrinsics.areEqual(this.checkedShape, iconToggleButtonShapes.checkedShape);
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
