package androidx.compose.material3;

import androidx.compose.ui.graphics.Shape;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MenuGroupShapes {
    private final Shape inactiveShape;
    private final Shape shape;

    public MenuGroupShapes(Shape shape, Shape shape2) {
        this.shape = shape;
        this.inactiveShape = shape2;
    }

    public final MenuGroupShapes copy(Shape shape, Shape shape2) {
        MenuGroupShapes$$ExternalSyntheticLambda0 menuGroupShapes$$ExternalSyntheticLambda0 = new MenuGroupShapes$$ExternalSyntheticLambda0(0);
        menuGroupShapes$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Shape shapeTakeOrElse$material3 = takeOrElse$material3(shape, menuGroupShapes$$ExternalSyntheticLambda0);
        MenuGroupShapes$$ExternalSyntheticLambda0 menuGroupShapes$$ExternalSyntheticLambda02 = new MenuGroupShapes$$ExternalSyntheticLambda0(1);
        menuGroupShapes$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        return new MenuGroupShapes(shapeTakeOrElse$material3, takeOrElse$material3(shape2, menuGroupShapes$$ExternalSyntheticLambda02));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof MenuGroupShapes)) {
            MenuGroupShapes menuGroupShapes = (MenuGroupShapes) obj;
            if (Intrinsics.areEqual(this.shape, menuGroupShapes.shape) && Intrinsics.areEqual(this.inactiveShape, menuGroupShapes.inactiveShape)) {
                return true;
            }
        }
        return false;
    }

    public final Shape getInactiveShape() {
        return this.inactiveShape;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final int hashCode() {
        return this.inactiveShape.hashCode() + (this.shape.hashCode() * 31);
    }

    public final Shape takeOrElse$material3(Shape shape, Function0 function0) {
        return shape == null ? (Shape) function0.invoke() : shape;
    }
}
