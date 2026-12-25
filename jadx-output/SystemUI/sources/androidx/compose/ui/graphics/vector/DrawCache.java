package androidx.compose.ui.graphics.vector;

import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DrawCache {
    private Canvas cachedCanvas;
    private ImageBitmap mCachedImage;
    private Density scopeDensity;
    private LayoutDirection layoutDirection = LayoutDirection.Ltr;
    public long size = IntSize.Companion.m4577getZeroYbymL2g();
    public int config = ImageBitmapConfig.Companion.m3080getArgb8888_sVssgQ();
    private final CanvasDrawScope cacheScope = new CanvasDrawScope();

    public static /* synthetic */ void getMCachedImage$annotations() {
    }

    /* renamed from: drawCachedImage-FqjB98A, reason: not valid java name */
    public final void m3319drawCachedImageFqjB98A(int i, long j, Density density, LayoutDirection layoutDirection, Function1 function1) {
        this.scopeDensity = density;
        this.layoutDirection = layoutDirection;
        ImageBitmap imageBitmapM3084ImageBitmapx__hDU = this.mCachedImage;
        Canvas Canvas = this.cachedCanvas;
        if (imageBitmapM3084ImageBitmapx__hDU == null || Canvas == null || ((int) (j >> 32)) > imageBitmapM3084ImageBitmapx__hDU.getWidth() || ((int) (j & 4294967295L)) > imageBitmapM3084ImageBitmapx__hDU.getHeight() || this.config != i) {
            imageBitmapM3084ImageBitmapx__hDU = ImageBitmapKt.m3084ImageBitmapx__hDU((int) (j >> 32), (int) (j & 4294967295L), i, true, ColorSpaces.INSTANCE.getSrgb());
            Canvas = CanvasKt.Canvas(imageBitmapM3084ImageBitmapx__hDU);
            this.mCachedImage = imageBitmapM3084ImageBitmapx__hDU;
            this.cachedCanvas = Canvas;
            this.config = i;
        }
        this.size = j;
        CanvasDrawScope canvasDrawScope = this.cacheScope;
        long jM4581toSizeozmzZPI = IntSizeKt.m4581toSizeozmzZPI(j);
        CanvasDrawScope.DrawParams drawParams = canvasDrawScope.getDrawParams();
        Density densityComponent1 = drawParams.component1();
        LayoutDirection layoutDirectionComponent2 = drawParams.component2();
        Canvas canvasComponent3 = drawParams.component3();
        long j2 = drawParams.size;
        CanvasDrawScope.DrawParams drawParams2 = canvasDrawScope.getDrawParams();
        drawParams2.setDensity(density);
        drawParams2.setLayoutDirection(layoutDirection);
        drawParams2.setCanvas(Canvas);
        drawParams2.m3234setSizeuvyYCjk(jM4581toSizeozmzZPI);
        Canvas.save();
        DrawScope.m3253drawRectnJ9OG0$default(canvasDrawScope, Color.Companion.m3018getBlack0d7_KjU(), 0L, 0L, 0.0f, null, null, BlendMode.Companion.m2939getClear0nO6VwU(), 62);
        function1.invoke(canvasDrawScope);
        Canvas.restore();
        CanvasDrawScope.DrawParams drawParams3 = canvasDrawScope.getDrawParams();
        drawParams3.setDensity(densityComponent1);
        drawParams3.setLayoutDirection(layoutDirectionComponent2);
        drawParams3.setCanvas(canvasComponent3);
        drawParams3.m3234setSizeuvyYCjk(j2);
        ((AndroidImageBitmap) imageBitmapM3084ImageBitmapx__hDU).prepareToDraw();
    }

    public final void drawInto(DrawScope drawScope, float f, ColorFilter colorFilter) {
        ImageBitmap imageBitmap = this.mCachedImage;
        if (imageBitmap == null) {
            InlineClassHelperKt.throwIllegalStateException("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        DrawScope.m3246drawImageAZ2fEMs$default(drawScope, imageBitmap, 0L, this.size, 0L, 0L, f, null, colorFilter, 0, 0, 858);
    }

    public final ImageBitmap getMCachedImage() {
        return this.mCachedImage;
    }

    public final void setMCachedImage(ImageBitmap imageBitmap) {
        this.mCachedImage = imageBitmap;
    }
}
