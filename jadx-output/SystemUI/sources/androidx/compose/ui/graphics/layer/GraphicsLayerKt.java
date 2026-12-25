package androidx.compose.ui.graphics.layer;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class GraphicsLayerKt {
    public static final void drawLayer(DrawScope drawScope, GraphicsLayer graphicsLayer) {
        graphicsLayer.draw$ui_graphics(((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas(), ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getGraphicsLayer());
    }

    public static final void setOutline(GraphicsLayer graphicsLayer, Outline outline) {
        if (outline instanceof Outline.Rectangle) {
            Outline.Rectangle rectangle = (Outline.Rectangle) outline;
            float left = rectangle.getRect().getLeft();
            float top = rectangle.getRect().getTop();
            long jFloatToRawIntBits = (Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & 4294967295L);
            Rect rect = rectangle.getRect();
            float right = rect.getRight() - rect.getLeft();
            Rect rect2 = rectangle.getRect();
            float bottom = rect2.getBottom() - rect2.getTop();
            graphicsLayer.m3280setRoundRectOutlineTNW_H78(jFloatToRawIntBits, (Float.floatToRawIntBits(right) << 32) | (Float.floatToRawIntBits(bottom) & 4294967295L), 0.0f);
            return;
        }
        if (outline instanceof Outline.Generic) {
            graphicsLayer.setPathOutline(((Outline.Generic) outline).getPath());
            return;
        }
        if (!(outline instanceof Outline.Rounded)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return;
        }
        Outline.Rounded rounded = (Outline.Rounded) outline;
        if (rounded.getRoundRectPath$ui_graphics() != null) {
            graphicsLayer.setPathOutline(rounded.getRoundRectPath$ui_graphics());
            return;
        }
        RoundRect roundRect = rounded.getRoundRect();
        float left2 = roundRect.getLeft();
        float top2 = roundRect.getTop();
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(top2) & 4294967295L) | (Float.floatToRawIntBits(left2) << 32);
        float width = roundRect.getWidth();
        float height = roundRect.getHeight();
        graphicsLayer.m3280setRoundRectOutlineTNW_H78(jFloatToRawIntBits2, (4294967295L & Float.floatToRawIntBits(height)) | (Float.floatToRawIntBits(width) << 32), Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() >> 32)));
    }
}
