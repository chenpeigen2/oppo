package androidx.compose.ui.graphics;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OutlineKt {
    public static final void addOutline(Path path, Outline outline) {
        if (outline instanceof Outline.Rectangle) {
            path.addRect(((Outline.Rectangle) outline).getRect(), Path.Direction.CounterClockwise);
            return;
        }
        if (outline instanceof Outline.Rounded) {
            path.addRoundRect(((Outline.Rounded) outline).getRoundRect(), Path.Direction.CounterClockwise);
        } else if (outline instanceof Outline.Generic) {
            path.mo2923addPathUv8p0NA(((Outline.Generic) outline).getPath(), Offset.Companion.m2843getZeroF1C5BW0());
        } else {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        }
    }

    public static final void drawOutline(Canvas canvas, Outline outline, Paint paint) {
        if (outline instanceof Outline.Rectangle) {
            canvas.drawRect(((Outline.Rectangle) outline).getRect(), paint);
            return;
        }
        if (!(outline instanceof Outline.Rounded)) {
            if (outline instanceof Outline.Generic) {
                canvas.drawPath(((Outline.Generic) outline).getPath(), paint);
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        Outline.Rounded rounded = (Outline.Rounded) outline;
        Path roundRectPath$ui_graphics = rounded.getRoundRectPath$ui_graphics();
        if (roundRectPath$ui_graphics != null) {
            canvas.drawPath(roundRectPath$ui_graphics, paint);
        } else {
            canvas.drawRoundRect(rounded.getRoundRect().getLeft(), rounded.getRoundRect().getTop(), rounded.getRoundRect().getRight(), rounded.getRoundRect().getBottom(), Float.intBitsToFloat((int) (rounded.getRoundRect().m2863getBottomLeftCornerRadiuskKHJgLs() >> 32)), Float.intBitsToFloat((int) (rounded.getRoundRect().m2863getBottomLeftCornerRadiuskKHJgLs() & 4294967295L)), paint);
        }
    }

    /* renamed from: drawOutline-hn5TExg, reason: not valid java name */
    public static final void m3107drawOutlinehn5TExg(DrawScope drawScope, Outline outline, Brush brush, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        if (outline instanceof Outline.Rectangle) {
            Rect rect = ((Outline.Rectangle) outline).getRect();
            float left = rect.getLeft();
            float top = rect.getTop();
            drawScope.mo3225drawRectAsUm42w(brush, (Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & 4294967295L), size(rect), f, drawStyle, colorFilter, i);
            return;
        }
        if (!(outline instanceof Outline.Rounded)) {
            if (outline instanceof Outline.Generic) {
                drawScope.mo3221drawPathGBMwjPU(((Outline.Generic) outline).getPath(), brush, f, drawStyle, colorFilter, i);
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        Outline.Rounded rounded = (Outline.Rounded) outline;
        Path roundRectPath$ui_graphics = rounded.getRoundRectPath$ui_graphics();
        if (roundRectPath$ui_graphics != null) {
            drawScope.mo3221drawPathGBMwjPU(roundRectPath$ui_graphics, brush, f, drawStyle, colorFilter, i);
            return;
        }
        RoundRect roundRect = rounded.getRoundRect();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() >> 32));
        float left2 = roundRect.getLeft();
        float top2 = roundRect.getTop();
        long jFloatToRawIntBits = (Float.floatToRawIntBits(left2) << 32) | (Float.floatToRawIntBits(top2) & 4294967295L);
        float width = roundRect.getWidth();
        float height = roundRect.getHeight();
        drawScope.mo3227drawRoundRectZuiqVtQ(brush, jFloatToRawIntBits, (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), f, drawStyle, colorFilter, i);
    }

    /* renamed from: drawOutline-hn5TExg$default, reason: not valid java name */
    public static /* synthetic */ void m3108drawOutlinehn5TExg$default(ContentDrawScope contentDrawScope, Outline outline, Brush brush, float f, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        m3107drawOutlinehn5TExg(contentDrawScope, outline, brush, f, Fill.INSTANCE, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
    }

    /* renamed from: drawOutline-wDX37Ww, reason: not valid java name */
    public static final void m3109drawOutlinewDX37Ww(DrawScope drawScope, Outline outline, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i) {
        if (outline instanceof Outline.Rectangle) {
            Rect rect = ((Outline.Rectangle) outline).getRect();
            float left = rect.getLeft();
            float top = rect.getTop();
            drawScope.mo3226drawRectnJ9OG0(j, (Float.floatToRawIntBits(left) << 32) | (Float.floatToRawIntBits(top) & 4294967295L), size(rect), f, drawStyle, colorFilter, i);
            return;
        }
        if (!(outline instanceof Outline.Rounded)) {
            if (outline instanceof Outline.Generic) {
                drawScope.mo3222drawPathLG529CI(((Outline.Generic) outline).getPath(), j, f, drawStyle, colorFilter, i);
                return;
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
        }
        Outline.Rounded rounded = (Outline.Rounded) outline;
        Path roundRectPath$ui_graphics = rounded.getRoundRectPath$ui_graphics();
        if (roundRectPath$ui_graphics != null) {
            drawScope.mo3222drawPathLG529CI(roundRectPath$ui_graphics, j, f, drawStyle, colorFilter, i);
            return;
        }
        RoundRect roundRect = rounded.getRoundRect();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (roundRect.m2863getBottomLeftCornerRadiuskKHJgLs() >> 32));
        float left2 = roundRect.getLeft();
        float top2 = roundRect.getTop();
        long jFloatToRawIntBits = (Float.floatToRawIntBits(left2) << 32) | (Float.floatToRawIntBits(top2) & 4294967295L);
        float width = roundRect.getWidth();
        float height = roundRect.getHeight();
        drawScope.mo3228drawRoundRectuAw5IA(j, jFloatToRawIntBits, (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(height) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), drawStyle, f, colorFilter, i);
    }

    /* renamed from: drawOutline-wDX37Ww$default, reason: not valid java name */
    public static /* synthetic */ void m3110drawOutlinewDX37Ww$default(DrawScope drawScope, Outline outline, long j, float f, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        m3109drawOutlinewDX37Ww(drawScope, outline, j, f, Fill.INSTANCE, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
    }

    public static final long size(Rect rect) {
        float right = rect.getRight() - rect.getLeft();
        float bottom = rect.getBottom() - rect.getTop();
        return (Float.floatToRawIntBits(bottom) & 4294967295L) | (Float.floatToRawIntBits(right) << 32);
    }
}
