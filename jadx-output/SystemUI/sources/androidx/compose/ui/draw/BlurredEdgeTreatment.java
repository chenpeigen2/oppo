package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BlurredEdgeTreatment {
    public static final Companion Companion = new Companion();
    private static final Shape Rectangle = m2738constructorimpl(RectangleShapeKt.getRectangleShape());
    private static final Shape Unbounded = m2738constructorimpl(null);
    private final Shape shape;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: getRectangle---Goahg, reason: not valid java name */
        public final Shape m2740getRectangleGoahg() {
            return BlurredEdgeTreatment.Rectangle;
        }

        /* renamed from: getUnbounded---Goahg, reason: not valid java name */
        public final Shape m2741getUnboundedGoahg() {
            return BlurredEdgeTreatment.Unbounded;
        }
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static Shape m2738constructorimpl(Shape shape) {
        return shape;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof BlurredEdgeTreatment) && Intrinsics.areEqual(this.shape, ((BlurredEdgeTreatment) obj).shape);
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final int hashCode() {
        Shape shape = this.shape;
        if (shape == null) {
            return 0;
        }
        return shape.hashCode();
    }

    public final String toString() {
        return "BlurredEdgeTreatment(shape=" + this.shape + ')';
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Shape m2739unboximpl() {
        return this.shape;
    }
}
