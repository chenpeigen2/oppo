package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface DrawScope extends Density {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int DefaultBlendMode = BlendMode.Companion.m2966getSrcOver0nO6VwU();
        public static final int DefaultFilterQuality = FilterQuality.Companion.m3056getLowfv9h1I();

        /* renamed from: getDefaultBlendMode-0nO6VwU, reason: not valid java name */
        public final int m3258getDefaultBlendMode0nO6VwU() {
            return DefaultBlendMode;
        }

        /* renamed from: getDefaultFilterQuality-f-v9h1I, reason: not valid java name */
        public final int m3259getDefaultFilterQualityfv9h1I() {
            return DefaultFilterQuality;
        }
    }

    /* renamed from: drawCircle-V9BoPsw$default, reason: not valid java name */
    static /* synthetic */ void m3244drawCircleV9BoPsw$default(DrawScope drawScope, Brush brush, float f, long j, int i, int i2) {
        Fill fill = Fill.INSTANCE;
        if ((i2 & 64) != 0) {
            i = Companion.m3258getDefaultBlendMode0nO6VwU();
        }
        drawScope.mo3213drawCircleV9BoPsw(brush, f, j, 1.0f, fill, null, i);
    }

    /* renamed from: drawCircle-VaOC9Bg$default, reason: not valid java name */
    static /* synthetic */ void m3245drawCircleVaOC9Bg$default(DrawScope drawScope, long j, float f, long j2, float f2, DrawStyle drawStyle, int i, int i2) {
        if ((i2 & 2) != 0) {
            f = Size.m2873getMinDimensionimpl(drawScope.mo3230getSizeNHjbRc()) / 2.0f;
        }
        drawScope.mo3214drawCircleVaOC9Bg(j, f, (i2 & 4) != 0 ? drawScope.mo3229getCenterF1C5BW0() : j2, (i2 & 8) != 0 ? 1.0f : f2, (i2 & 16) != 0 ? Fill.INSTANCE : drawStyle, null, (i2 & 64) != 0 ? Companion.m3258getDefaultBlendMode0nO6VwU() : i);
    }

    /* renamed from: drawImage-AZ2fEMs$default, reason: not valid java name */
    static void m3246drawImageAZ2fEMs$default(DrawScope drawScope, ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2, int i3) {
        drawScope.mo3215drawImageAZ2fEMs(imageBitmap, (i3 & 2) != 0 ? IntOffset.Companion.m4554getZeronOccac() : j, j2, (i3 & 8) != 0 ? IntOffset.Companion.m4554getZeronOccac() : j3, (i3 & 16) != 0 ? j2 : j4, (i3 & 32) != 0 ? 1.0f : f, (i3 & 64) != 0 ? Fill.INSTANCE : drawStyle, colorFilter, (i3 & 256) != 0 ? Companion.m3258getDefaultBlendMode0nO6VwU() : i, (i3 & 512) != 0 ? Companion.m3259getDefaultFilterQualityfv9h1I() : i2);
    }

    /* renamed from: drawImage-gbVJVH8$default, reason: not valid java name */
    static /* synthetic */ void m3247drawImagegbVJVH8$default(DrawScope drawScope, ImageBitmap imageBitmap, long j, float f, ColorFilter colorFilter, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = Offset.Companion.m2843getZeroF1C5BW0();
        }
        long j2 = j;
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        Fill fill = Fill.INSTANCE;
        if ((i2 & 32) != 0) {
            i = Companion.m3258getDefaultBlendMode0nO6VwU();
        }
        drawScope.mo3216drawImagegbVJVH8(imageBitmap, j2, f2, fill, colorFilter, i);
    }

    /* renamed from: drawPath-GBMwjPU$default, reason: not valid java name */
    static /* synthetic */ void m3250drawPathGBMwjPU$default(DrawScope drawScope, Path path, Brush brush, float f, Stroke stroke, ColorFilter colorFilter, int i, int i2) {
        if ((i2 & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        DrawStyle drawStyle = stroke;
        if ((i2 & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        DrawStyle drawStyle2 = drawStyle;
        if ((i2 & 16) != 0) {
            colorFilter = null;
        }
        ColorFilter colorFilter2 = colorFilter;
        if ((i2 & 32) != 0) {
            i = Companion.m3258getDefaultBlendMode0nO6VwU();
        }
        drawScope.mo3221drawPathGBMwjPU(path, brush, f2, drawStyle2, colorFilter2, i);
    }

    /* renamed from: drawPath-LG529CI$default, reason: not valid java name */
    static /* synthetic */ void m3251drawPathLG529CI$default(DrawScope drawScope, Path path, long j, DrawStyle drawStyle, int i, int i2) {
        float f = (i2 & 4) != 0 ? 1.0f : 0.2f;
        if ((i2 & 8) != 0) {
            drawStyle = Fill.INSTANCE;
        }
        DrawStyle drawStyle2 = drawStyle;
        if ((i2 & 32) != 0) {
            i = Companion.m3258getDefaultBlendMode0nO6VwU();
        }
        drawScope.mo3222drawPathLG529CI(path, j, f, drawStyle2, null, i);
    }

    /* renamed from: drawRect-AsUm42w$default, reason: not valid java name */
    static /* synthetic */ void m3252drawRectAsUm42w$default(DrawScope drawScope, Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = Offset.Companion.m2843getZeroF1C5BW0();
        }
        long j3 = j;
        drawScope.mo3225drawRectAsUm42w(brush, j3, (i2 & 4) != 0 ? m3256offsetSizePENXr5M(drawScope.mo3230getSizeNHjbRc(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i2 & 32) != 0 ? null : colorFilter, (i2 & 64) != 0 ? Companion.m3258getDefaultBlendMode0nO6VwU() : i);
    }

    /* renamed from: drawRect-n-J9OG0$default, reason: not valid java name */
    static /* synthetic */ void m3253drawRectnJ9OG0$default(DrawScope drawScope, long j, long j2, long j3, float f, Stroke stroke, ColorFilter colorFilter, int i, int i2) {
        long jM2843getZeroF1C5BW0 = (i2 & 2) != 0 ? Offset.Companion.m2843getZeroF1C5BW0() : j2;
        drawScope.mo3226drawRectnJ9OG0(j, jM2843getZeroF1C5BW0, (i2 & 4) != 0 ? m3256offsetSizePENXr5M(drawScope.mo3230getSizeNHjbRc(), jM2843getZeroF1C5BW0) : j3, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? Fill.INSTANCE : stroke, (i2 & 32) != 0 ? null : colorFilter, (i2 & 64) != 0 ? Companion.m3258getDefaultBlendMode0nO6VwU() : i);
    }

    /* renamed from: drawRoundRect-ZuiqVtQ$default, reason: not valid java name */
    static /* synthetic */ void m3254drawRoundRectZuiqVtQ$default(DrawScope drawScope, Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        long jM2843getZeroF1C5BW0 = (i2 & 2) != 0 ? Offset.Companion.m2843getZeroF1C5BW0() : j;
        drawScope.mo3227drawRoundRectZuiqVtQ(brush, jM2843getZeroF1C5BW0, (i2 & 4) != 0 ? m3256offsetSizePENXr5M(drawScope.mo3230getSizeNHjbRc(), jM2843getZeroF1C5BW0) : j2, j3, (i2 & 16) != 0 ? 1.0f : f, (i2 & 32) != 0 ? Fill.INSTANCE : drawStyle, (i2 & 64) != 0 ? null : colorFilter, (i2 & 128) != 0 ? Companion.m3258getDefaultBlendMode0nO6VwU() : i);
    }

    /* renamed from: drawRoundRect-u-Aw5IA$default, reason: not valid java name */
    static /* synthetic */ void m3255drawRoundRectuAw5IA$default(DrawScope drawScope, long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, int i, int i2) {
        long jM2843getZeroF1C5BW0 = (i2 & 2) != 0 ? Offset.Companion.m2843getZeroF1C5BW0() : j2;
        drawScope.mo3228drawRoundRectuAw5IA(j, jM2843getZeroF1C5BW0, (i2 & 4) != 0 ? m3256offsetSizePENXr5M(drawScope.mo3230getSizeNHjbRc(), jM2843getZeroF1C5BW0) : j3, (i2 & 8) != 0 ? CornerRadius.Companion.m2812getZerokKHJgLs() : j4, (i2 & 16) != 0 ? Fill.INSTANCE : drawStyle, (i2 & 32) != 0 ? 1.0f : f, null, (i2 & 128) != 0 ? Companion.m3258getDefaultBlendMode0nO6VwU() : i);
    }

    /* renamed from: offsetSize-PENXr5M, reason: not valid java name */
    static long m3256offsetSizePENXr5M(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
    }

    /* renamed from: drawArc-illE91I */
    void mo3211drawArcillE91I(Brush brush, float f, float f2, boolean z, long j, long j2, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawArc-yD3GUKo */
    void mo3212drawArcyD3GUKo(long j, float f, float f2, boolean z, long j2, long j3, float f3, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawCircle-V9BoPsw */
    void mo3213drawCircleV9BoPsw(Brush brush, float f, long j, float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawCircle-VaOC9Bg */
    void mo3214drawCircleVaOC9Bg(long j, float f, long j2, float f2, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawImage-AZ2fEMs */
    default void mo3215drawImageAZ2fEMs(ImageBitmap imageBitmap, long j, long j2, long j3, long j4, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i, int i2) {
        m3246drawImageAZ2fEMs$default(this, imageBitmap, j, j2, j3, j4, f, drawStyle, colorFilter, i, 0, 512);
    }

    /* renamed from: drawImage-gbVJVH8 */
    void mo3216drawImagegbVJVH8(ImageBitmap imageBitmap, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawLine-1RTmtNc */
    void mo3217drawLine1RTmtNc(Brush brush, long j, long j2, float f, int i, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i2);

    /* renamed from: drawLine-NGM6Ib0 */
    void mo3218drawLineNGM6Ib0(long j, long j2, long j3, float f, int i, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i2);

    /* renamed from: drawOval-AsUm42w */
    void mo3219drawOvalAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawOval-n-J9OG0 */
    void mo3220drawOvalnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawPath-GBMwjPU */
    void mo3221drawPathGBMwjPU(Path path, Brush brush, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawPath-LG529CI */
    void mo3222drawPathLG529CI(Path path, long j, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawPoints-F8ZwMP8 */
    void mo3223drawPointsF8ZwMP8(List<Offset> list, int i, long j, float f, int i2, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i3);

    /* renamed from: drawPoints-Gsft0Ws */
    void mo3224drawPointsGsft0Ws(List<Offset> list, int i, Brush brush, float f, int i2, PathEffect pathEffect, float f2, ColorFilter colorFilter, int i3);

    /* renamed from: drawRect-AsUm42w */
    void mo3225drawRectAsUm42w(Brush brush, long j, long j2, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawRect-n-J9OG0 */
    void mo3226drawRectnJ9OG0(long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawRoundRect-ZuiqVtQ */
    void mo3227drawRoundRectZuiqVtQ(Brush brush, long j, long j2, long j3, float f, DrawStyle drawStyle, ColorFilter colorFilter, int i);

    /* renamed from: drawRoundRect-u-Aw5IA */
    void mo3228drawRoundRectuAw5IA(long j, long j2, long j3, long j4, DrawStyle drawStyle, float f, ColorFilter colorFilter, int i);

    /* renamed from: getCenter-F1C5BW0 */
    default long mo3229getCenterF1C5BW0() {
        return SizeKt.m2880getCenteruvyYCjk(((CanvasDrawScope$drawContext$1) getDrawContext()).mo3235getSizeNHjbRc());
    }

    @Override // androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    DrawContext getDrawContext();

    @Override // androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    LayoutDirection getLayoutDirection();

    /* renamed from: getSize-NH-jbRc */
    default long mo3230getSizeNHjbRc() {
        return ((CanvasDrawScope$drawContext$1) getDrawContext()).mo3235getSizeNHjbRc();
    }

    /* renamed from: record-JVtK1S4 */
    default void mo3231recordJVtK1S4(GraphicsLayer graphicsLayer, long j, final Function1 function1) {
        graphicsLayer.m3275recordmLhObY(this, getLayoutDirection(), j, new Function1() { // from class: androidx.compose.ui.graphics.drawscope.DrawScope$record$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                DrawScope drawScope = (DrawScope) obj;
                DrawScope drawScope2 = this.this$0;
                Density density = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getDensity();
                LayoutDirection layoutDirection = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getLayoutDirection();
                Canvas canvas = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas();
                long jMo3235getSizeNHjbRc = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).mo3235getSizeNHjbRc();
                GraphicsLayer graphicsLayer2 = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getGraphicsLayer();
                Function1 function12 = function1;
                Density density2 = ((CanvasDrawScope$drawContext$1) drawScope2.getDrawContext()).getDensity();
                LayoutDirection layoutDirection2 = ((CanvasDrawScope$drawContext$1) drawScope2.getDrawContext()).getLayoutDirection();
                Canvas canvas2 = ((CanvasDrawScope$drawContext$1) drawScope2.getDrawContext()).getCanvas();
                long jMo3235getSizeNHjbRc2 = ((CanvasDrawScope$drawContext$1) drawScope2.getDrawContext()).mo3235getSizeNHjbRc();
                GraphicsLayer graphicsLayer3 = ((CanvasDrawScope$drawContext$1) drawScope2.getDrawContext()).getGraphicsLayer();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope2.getDrawContext();
                canvasDrawScope$drawContext$1.setDensity(density);
                canvasDrawScope$drawContext$1.setLayoutDirection(layoutDirection);
                canvasDrawScope$drawContext$1.setCanvas(canvas);
                canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc);
                canvasDrawScope$drawContext$1.setGraphicsLayer(graphicsLayer2);
                canvas.save();
                try {
                    function12.invoke(drawScope2);
                    canvas.restore();
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$12 = (CanvasDrawScope$drawContext$1) drawScope2.getDrawContext();
                    canvasDrawScope$drawContext$12.setDensity(density2);
                    canvasDrawScope$drawContext$12.setLayoutDirection(layoutDirection2);
                    canvasDrawScope$drawContext$12.setCanvas(canvas2);
                    canvasDrawScope$drawContext$12.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc2);
                    canvasDrawScope$drawContext$12.setGraphicsLayer(graphicsLayer3);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    canvas.restore();
                    CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$13 = (CanvasDrawScope$drawContext$1) drawScope2.getDrawContext();
                    canvasDrawScope$drawContext$13.setDensity(density2);
                    canvasDrawScope$drawContext$13.setLayoutDirection(layoutDirection2);
                    canvasDrawScope$drawContext$13.setCanvas(canvas2);
                    canvasDrawScope$drawContext$13.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc2);
                    canvasDrawScope$drawContext$13.setGraphicsLayer(graphicsLayer3);
                    throw th;
                }
            }
        });
    }

    @Override // androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
