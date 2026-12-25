package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.CornerSize;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ShapesKt {
    private static final ProvidableCompositionLocal<Shapes> LocalShapes = CompositionLocalKt.staticCompositionLocalOf(new ShapesKt$$ExternalSyntheticLambda0());

    public static final CornerBasedShape bottom(CornerBasedShape cornerBasedShape, CornerSize cornerSize) {
        return CornerBasedShape.copy$default(cornerBasedShape, cornerSize, cornerSize, null, null, 12);
    }

    public static final CornerBasedShape end(CornerBasedShape cornerBasedShape, CornerSize cornerSize) {
        return CornerBasedShape.copy$default(cornerBasedShape, cornerSize, null, null, cornerSize, 6);
    }

    public static final Shape fromToken(Shapes shapes, ShapeKeyTokens shapeKeyTokens) {
        switch (shapeKeyTokens.ordinal()) {
            case 0:
                return shapes.getExtraExtraLarge();
            case 1:
                return shapes.getExtraLarge();
            case 2:
                return shapes.getExtraLargeIncreased();
            case 3:
                return top(shapes.getExtraLarge(), ShapeDefaults.INSTANCE.getCornerNone$material3());
            case 4:
                return shapes.getExtraSmall();
            case 5:
                return top(shapes.getExtraSmall(), ShapeDefaults.INSTANCE.getCornerNone$material3());
            case 6:
                return RoundedCornerShapeKt.getCircleShape();
            case 7:
                return shapes.getLarge();
            case 8:
                return end(shapes.getLarge(), ShapeDefaults.INSTANCE.getCornerNone$material3());
            case 9:
                return shapes.getLargeIncreased();
            case 10:
                return start(shapes.getLarge(), ShapeDefaults.INSTANCE.getCornerNone$material3());
            case 11:
                return top(shapes.getLarge(), ShapeDefaults.INSTANCE.getCornerNone$material3());
            case 12:
                return shapes.getMedium();
            case 13:
                return RectangleShapeKt.getRectangleShape();
            case 14:
                return shapes.getSmall();
            default:
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
        }
    }

    public static final ProvidableCompositionLocal<Shapes> getLocalShapes() {
        return LocalShapes;
    }

    public static final Shape getValue(ShapeKeyTokens shapeKeyTokens, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1629172543, i, -1, "androidx.compose.material3.<get-value> (Shapes.kt:405)");
        }
        Shape shapeFromToken = fromToken(MaterialTheme.INSTANCE.getShapes(composer, 6), shapeKeyTokens);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return shapeFromToken;
    }

    public static final CornerBasedShape start(CornerBasedShape cornerBasedShape, CornerSize cornerSize) {
        return CornerBasedShape.copy$default(cornerBasedShape, null, cornerSize, cornerSize, null, 9);
    }

    public static final CornerBasedShape top(CornerBasedShape cornerBasedShape, CornerSize cornerSize) {
        return CornerBasedShape.copy$default(cornerBasedShape, null, null, cornerSize, cornerSize, 3);
    }
}
