package androidx.compose.material3;

import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MenuItemShapes {
    private final Shape selectedShape;
    private final Shape shape;

    public MenuItemShapes(Shape shape, Shape shape2) {
        this.shape = shape;
        this.selectedShape = shape2;
    }

    public final MenuItemShapes copy(Shape shape, Shape shape2) {
        MenuItemShapes$$ExternalSyntheticLambda0 menuItemShapes$$ExternalSyntheticLambda0 = new MenuItemShapes$$ExternalSyntheticLambda0(0);
        menuItemShapes$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material3 = takeOrElse$material3(shape, menuItemShapes$$ExternalSyntheticLambda0);
        MenuItemShapes$$ExternalSyntheticLambda0 menuItemShapes$$ExternalSyntheticLambda02 = new MenuItemShapes$$ExternalSyntheticLambda0(1);
        menuItemShapes$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return new MenuItemShapes(shapeTakeOrElse$material3, takeOrElse$material3(shape2, menuItemShapes$$ExternalSyntheticLambda02));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof MenuItemShapes)) {
            MenuItemShapes menuItemShapes = (MenuItemShapes) obj;
            if (Intrinsics.areEqual(this.shape, menuItemShapes.shape) && Intrinsics.areEqual(this.selectedShape, menuItemShapes.selectedShape)) {
                return true;
            }
        }
        return false;
    }

    public final Shape getSelectedShape() {
        return this.selectedShape;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final int hashCode() {
        return this.selectedShape.hashCode() + (this.shape.hashCode() * 31);
    }

    public final Shape takeOrElse$material3(Shape shape, Function0 function0) {
        return shape == null ? (Shape) function0.invoke() : shape;
    }
}
