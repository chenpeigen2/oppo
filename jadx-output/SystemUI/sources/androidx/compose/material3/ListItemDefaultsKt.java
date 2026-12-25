package androidx.compose.material3;

import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.material3.internal.AnimatedShapeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Shape;
import com.heytap.accessory.constant.AFConstants;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ListItemDefaultsKt {
    public static final Shape shapeForInteraction(ListItemShapes listItemShapes, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, FiniteAnimationSpec finiteAnimationSpec, Composer composer, int i) {
        composer.startReplaceGroup(2080718032);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2080718032, i, -1, "androidx.compose.material3.shapeForInteraction (ListItemDefaults.kt:1059)");
        }
        Shape pressedShape = z2 ? listItemShapes.getPressedShape() : z5 ? listItemShapes.getDraggedShape() : z ? listItemShapes.getSelectedShape() : z3 ? listItemShapes.getFocusedShape() : z4 ? listItemShapes.getHoveredShape() : listItemShapes.getShape();
        if ((listItemShapes.getShape() instanceof RoundedCornerShape) && (listItemShapes.getSelectedShape() instanceof RoundedCornerShape) && (listItemShapes.getPressedShape() instanceof RoundedCornerShape) && (listItemShapes.getFocusedShape() instanceof RoundedCornerShape) && (listItemShapes.getHoveredShape() instanceof RoundedCornerShape) && (listItemShapes.getDraggedShape() instanceof RoundedCornerShape)) {
            composer.startReplaceGroup(1703365676);
            composer.startMovableGroup(-1884714849, listItemShapes);
            Shape shapeRememberAnimatedShape = AnimatedShapeKt.rememberAnimatedShape((RoundedCornerShape) pressedShape, finiteAnimationSpec, composer, (i >> 15) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
            composer.endMovableGroup();
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return shapeRememberAnimatedShape;
        }
        if (!(listItemShapes.getShape() instanceof CornerBasedShape) || !(listItemShapes.getSelectedShape() instanceof CornerBasedShape) || !(listItemShapes.getPressedShape() instanceof CornerBasedShape) || !(listItemShapes.getFocusedShape() instanceof CornerBasedShape) || !(listItemShapes.getHoveredShape() instanceof CornerBasedShape) || !(listItemShapes.getDraggedShape() instanceof CornerBasedShape)) {
            composer.startReplaceGroup(1703594642);
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return pressedShape;
        }
        composer.startReplaceGroup(1703498542);
        composer.startMovableGroup(-1884710563, listItemShapes);
        Shape shapeRememberAnimatedShape2 = AnimatedShapeKt.rememberAnimatedShape((CornerBasedShape) pressedShape, finiteAnimationSpec, composer, (i >> 15) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT);
        composer.endMovableGroup();
        composer.endReplaceGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return shapeRememberAnimatedShape2;
    }
}
