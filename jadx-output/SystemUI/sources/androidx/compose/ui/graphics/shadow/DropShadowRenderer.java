package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.CompositeShaderBrush;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.ImageBitmapKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.ShaderKt;
import androidx.compose.ui.graphics.colorspace.ColorSpaces;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DropShadowRenderer extends ShadowRenderer {
    private CompositeShaderBrush compositeShader;
    private final Paint paint;
    private final Shadow shadow;
    private ImageBitmap shadowBitmap;

    public DropShadowRenderer(Shadow shadow, Outline outline) {
        super(outline);
        this.shadow = shadow;
        this.paint = AndroidPaint_androidKt.Paint();
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* renamed from: buildShadow-_SMYjrA, reason: not valid java name */
    public void mo3311buildShadow_SMYjrA(DrawScope drawScope, long j, long j2, Path path) {
        ImageBitmap imageBitmapM3084ImageBitmapx__hDU;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(this.shadow.m3316getRadiusD9Ej5fM());
        float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(this.shadow.m3317getSpreadD9Ej5fM());
        if (path != null) {
            float f = 2.0f * fMo239toPx0680j_42;
            float f2 = (fMo239toPx0680j_4 * 2.0f) + f;
            imageBitmapM3084ImageBitmapx__hDU = ImageBitmapKt.m3084ImageBitmapx__hDU((int) Math.ceil(Float.intBitsToFloat((int) (j >> 32)) + f2), (int) Math.ceil(Float.intBitsToFloat((int) (4294967295L & j)) + f2), ImageBitmapConfig.Companion.m3079getAlpha8_sVssgQ(), true, ColorSpaces.INSTANCE.getSrgb());
            Canvas Canvas = CanvasKt.Canvas(imageBitmapM3084ImageBitmapx__hDU);
            if (fMo239toPx0680j_42 > 0.0f) {
                float f3 = fMo239toPx0680j_42 + fMo239toPx0680j_4;
                Canvas.translate(f3, f3);
                Canvas.drawPath(path, BlurKt.m3310configureShadowFoewPVk$default(this.paint, 0, fMo239toPx0680j_4 > 0.0f ? Blur_androidKt.BlurFilter(fMo239toPx0680j_4) : null, 0, 11));
                Paint paintM3310configureShadowFoewPVk$default = BlurKt.m3310configureShadowFoewPVk$default(this.paint, 0, fMo239toPx0680j_4 > 0.0f ? Blur_androidKt.BlurFilter(fMo239toPx0680j_4) : null, PaintingStyle.Companion.m3113getStrokeTiuSbCo(), 3);
                paintM3310configureShadowFoewPVk$default.setStrokeWidth(f);
                Canvas.drawPath(path, paintM3310configureShadowFoewPVk$default);
            } else {
                BlurKt.m3310configureShadowFoewPVk$default(this.paint, 0, fMo239toPx0680j_4 > 0.0f ? Blur_androidKt.BlurFilter(fMo239toPx0680j_4) : null, 0, 11);
                Canvas.translate(fMo239toPx0680j_4, fMo239toPx0680j_4);
                Canvas.drawPath(path, this.paint);
            }
        } else {
            float f4 = (fMo239toPx0680j_42 * 2.0f) + (fMo239toPx0680j_4 * 2.0f);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) + f4;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) + f4;
            ImageBitmap imageBitmapM3084ImageBitmapx__hDU2 = ImageBitmapKt.m3084ImageBitmapx__hDU((int) Math.ceil(fIntBitsToFloat), (int) Math.ceil(fIntBitsToFloat2), ImageBitmapConfig.Companion.m3079getAlpha8_sVssgQ(), true, ColorSpaces.INSTANCE.getSrgb());
            CanvasKt.Canvas(imageBitmapM3084ImageBitmapx__hDU2).drawRoundRect(fMo239toPx0680j_4, fMo239toPx0680j_4, fIntBitsToFloat - fMo239toPx0680j_4, fIntBitsToFloat2 - fMo239toPx0680j_4, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), BlurKt.m3310configureShadowFoewPVk$default(this.paint, 0, fMo239toPx0680j_4 > 0.0f ? Blur_androidKt.BlurFilter(fMo239toPx0680j_4) : null, 0, 11));
            imageBitmapM3084ImageBitmapx__hDU = imageBitmapM3084ImageBitmapx__hDU2;
        }
        this.shadowBitmap = imageBitmapM3084ImageBitmapx__hDU;
    }

    public final Shadow getShadow() {
        return this.shadow;
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* renamed from: onDrawShadow-MLmccfk, reason: not valid java name */
    public void mo3312onDrawShadowMLmccfk(DrawScope drawScope, long j, long j2, Path path, float f, ColorFilter colorFilter, Brush brush, int i) {
        Brush brushShaderBrush = brush;
        ImageBitmap imageBitmap = this.shadowBitmap;
        if (imageBitmap != null) {
            float f2 = -(drawScope.mo239toPx0680j_4(this.shadow.m3317getSpreadD9Ej5fM()) + drawScope.mo239toPx0680j_4(this.shadow.m3316getRadiusD9Ej5fM()));
            if (brushShaderBrush == null || colorFilter != null) {
                DrawScope.m3247drawImagegbVJVH8$default(drawScope, imageBitmap, (4294967295L & Float.floatToRawIntBits(f2)) | (Float.floatToRawIntBits(f2) << 32), f, colorFilter, i, 8);
                return;
            }
            CompositeShaderBrush compositeShaderBrush = this.compositeShader;
            if (compositeShaderBrush == null || !Intrinsics.areEqual(compositeShaderBrush.getSrcBrush(), brushShaderBrush)) {
                Brush.Companion companion = Brush.Companion;
                ShaderBrush ShaderBrush = BrushKt.ShaderBrush(ShaderKt.m3140ImageShaderF49vj9s$default(imageBitmap));
                if (brushShaderBrush instanceof ShaderBrush) {
                    float width = imageBitmap.getWidth();
                    float height = imageBitmap.getHeight();
                    brushShaderBrush = BrushKt.ShaderBrush(((ShaderBrush) brushShaderBrush).mo2987createShaderuvyYCjk((Float.floatToRawIntBits(height) & 4294967295L) | (Float.floatToRawIntBits(width) << 32)));
                }
                compositeShaderBrush = (CompositeShaderBrush) companion.m2975composite7EN7VTw(ShaderBrush, brushShaderBrush, BlendMode.Companion.m2964getSrcIn0nO6VwU());
                this.compositeShader = compositeShaderBrush;
            }
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(f2, f2);
            try {
                float width2 = imageBitmap.getWidth();
                float height2 = imageBitmap.getHeight();
                DrawScope.m3252drawRectAsUm42w$default(drawScope, compositeShaderBrush, 0L, (Float.floatToRawIntBits(height2) & 4294967295L) | (Float.floatToRawIntBits(width2) << 32), f, null, null, i, 50);
            } finally {
                float f3 = -f2;
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(f3, f3);
            }
        }
    }
}
