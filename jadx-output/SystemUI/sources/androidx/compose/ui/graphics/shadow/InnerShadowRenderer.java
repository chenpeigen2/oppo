package androidx.compose.ui.graphics.shadow;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.BrushKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.CanvasKt;
import androidx.compose.ui.graphics.ClipOp;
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
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.DpOffset;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InnerShadowRenderer extends ShadowRenderer {
    private CompositeShaderBrush compositeShader;
    private float[] matrix;
    private final Paint paint;
    private final Shadow shadow;
    private ShaderBrush shadowMask;

    public InnerShadowRenderer(Shadow shadow, Outline outline) {
        super(outline);
        this.shadow = shadow;
        this.paint = AndroidPaint_androidKt.Paint();
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* renamed from: buildShadow-_SMYjrA */
    public void mo3311buildShadow_SMYjrA(DrawScope drawScope, long j, long j2, Path path) {
        ShaderBrush ShaderBrush;
        float f;
        char c;
        int i;
        ImageBitmap imageBitmapM3084ImageBitmapx__hDU;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(this.shadow.m3316getRadiusD9Ej5fM());
        float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(this.shadow.m3317getSpreadD9Ej5fM());
        float fMo239toPx0680j_43 = drawScope.mo239toPx0680j_4(DpOffset.m4528getXD9Ej5fM(this.shadow.m3315getOffsetRKDOV3M()));
        float fMo239toPx0680j_44 = drawScope.mo239toPx0680j_4(DpOffset.m4530getYD9Ej5fM(this.shadow.m3315getOffsetRKDOV3M()));
        if (path != null) {
            int iCeil = (int) Math.ceil(Float.intBitsToFloat((int) (j >> 32)));
            int iCeil2 = (int) Math.ceil(Float.intBitsToFloat((int) (j & 4294967295L)));
            if (fMo239toPx0680j_42 > 0.0f) {
                Rect bounds = path.getBounds();
                c = ' ';
                float right = bounds.getRight() - bounds.getLeft();
                float bottom = bounds.getBottom() - bounds.getTop();
                i = iCeil;
                imageBitmapM3084ImageBitmapx__hDU = ImageBitmapKt.m3084ImageBitmapx__hDU((int) Math.ceil(right), (int) Math.ceil(bottom), ImageBitmapConfig.Companion.m3079getAlpha8_sVssgQ(), true, ColorSpaces.INSTANCE.getSrgb());
                Canvas Canvas = CanvasKt.Canvas(imageBitmapM3084ImageBitmapx__hDU);
                Canvas.drawPath(path, this.paint);
                Canvas.mo2886clipRectN_I0leg(0.0f, 0.0f, right, bottom, ClipOp.Companion.m2993getIntersectrtfAjoo());
                f = 0.0f;
                Paint paintM3310configureShadowFoewPVk$default = BlurKt.m3310configureShadowFoewPVk$default(this.paint, BlendMode.Companion.m2939getClear0nO6VwU(), null, PaintingStyle.Companion.m3113getStrokeTiuSbCo(), 5);
                paintM3310configureShadowFoewPVk$default.setStrokeWidth(fMo239toPx0680j_42 * 2.0f);
                Canvas.drawPath(path, paintM3310configureShadowFoewPVk$default);
            } else {
                f = 0.0f;
                c = ' ';
                i = iCeil;
                imageBitmapM3084ImageBitmapx__hDU = null;
            }
            int iCeil3 = ((int) Math.ceil(fMo239toPx0680j_4)) * 2;
            ImageBitmap imageBitmapM3084ImageBitmapx__hDU2 = ImageBitmapKt.m3084ImageBitmapx__hDU(i + iCeil3, iCeil2 + iCeil3, ImageBitmapConfig.Companion.m3079getAlpha8_sVssgQ(), true, ColorSpaces.INSTANCE.getSrgb());
            Canvas Canvas2 = CanvasKt.Canvas(imageBitmapM3084ImageBitmapx__hDU2);
            if (imageBitmapM3084ImageBitmapx__hDU != null) {
                Canvas2.drawRect(0.0f, 0.0f, imageBitmapM3084ImageBitmapx__hDU2.getWidth(), imageBitmapM3084ImageBitmapx__hDU2.getHeight(), BlurKt.m3310configureShadowFoewPVk$default(this.paint, 0, null, 0, 15));
                Canvas2.mo2890drawImaged4ec7I(imageBitmapM3084ImageBitmapx__hDU, (Float.floatToRawIntBits(fMo239toPx0680j_44) & 4294967295L) | (Float.floatToRawIntBits(fMo239toPx0680j_43) << c), BlurKt.m3310configureShadowFoewPVk$default(this.paint, BlendMode.Companion.m2967getXor0nO6VwU(), fMo239toPx0680j_4 > f ? Blur_androidKt.BlurFilter(fMo239toPx0680j_4) : null, 0, 9));
                ShaderBrush = BrushKt.ShaderBrush(ShaderKt.m3140ImageShaderF49vj9s$default(imageBitmapM3084ImageBitmapx__hDU2));
            } else {
                Canvas2.save();
                Canvas2.translate(fMo239toPx0680j_43, fMo239toPx0680j_44);
                Canvas2.drawPath(path, BlurKt.m3310configureShadowFoewPVk$default(this.paint, 0, fMo239toPx0680j_4 > f ? Blur_androidKt.BlurFilter(fMo239toPx0680j_4) : null, 0, 11));
                Canvas2.restore();
                Canvas2.drawRect(0.0f, 0.0f, imageBitmapM3084ImageBitmapx__hDU2.getWidth(), imageBitmapM3084ImageBitmapx__hDU2.getHeight(), BlurKt.m3310configureShadowFoewPVk$default(this.paint, BlendMode.Companion.m2967getXor0nO6VwU(), null, 0, 13));
                ShaderBrush = BrushKt.ShaderBrush(ShaderKt.m3140ImageShaderF49vj9s$default(imageBitmapM3084ImageBitmapx__hDU2));
            }
        } else {
            int i2 = (int) (j >> 32);
            int i3 = (int) (j & 4294967295L);
            ImageBitmap imageBitmapM3084ImageBitmapx__hDU3 = ImageBitmapKt.m3084ImageBitmapx__hDU((int) Math.ceil(Float.intBitsToFloat(i2)), (int) Math.ceil(Float.intBitsToFloat(i3)), ImageBitmapConfig.Companion.m3079getAlpha8_sVssgQ(), true, ColorSpaces.INSTANCE.getSrgb());
            Canvas Canvas3 = CanvasKt.Canvas(imageBitmapM3084ImageBitmapx__hDU3);
            float f2 = fMo239toPx0680j_43 + fMo239toPx0680j_42;
            float f3 = fMo239toPx0680j_44 + fMo239toPx0680j_42;
            Canvas3.drawRoundRect(f2, f3, Math.max(f2, (Float.intBitsToFloat(i2) + fMo239toPx0680j_43) - fMo239toPx0680j_42), Math.max(f3, (Float.intBitsToFloat(i3) + fMo239toPx0680j_44) - fMo239toPx0680j_42), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), BlurKt.m3310configureShadowFoewPVk$default(this.paint, 0, fMo239toPx0680j_4 > 0.0f ? Blur_androidKt.BlurFilter(fMo239toPx0680j_4) : null, 0, 11));
            Canvas3.drawRect(0.0f, 0.0f, imageBitmapM3084ImageBitmapx__hDU3.getWidth(), imageBitmapM3084ImageBitmapx__hDU3.getHeight(), BlurKt.m3310configureShadowFoewPVk$default(this.paint, BlendMode.Companion.m2967getXor0nO6VwU(), null, 0, 13));
            ShaderBrush = BrushKt.ShaderBrush(ShaderKt.m3140ImageShaderF49vj9s$default(imageBitmapM3084ImageBitmapx__hDU3));
        }
        this.shadowMask = ShaderBrush;
    }

    @Override // androidx.compose.ui.graphics.shadow.ShadowRenderer
    /* renamed from: onDrawShadow-MLmccfk */
    public void mo3312onDrawShadowMLmccfk(DrawScope drawScope, long j, long j2, Path path, float f, ColorFilter colorFilter, Brush brush, int i) {
        ShaderBrush shaderBrush = this.shadowMask;
        if (shaderBrush != null) {
            if (this.shadow.getBrush() instanceof ShaderBrush) {
                Brush brush2 = this.shadow.getBrush();
                CompositeShaderBrush compositeShaderBrush = this.compositeShader;
                if (compositeShaderBrush == null || !Intrinsics.areEqual(compositeShaderBrush.getSrcBrush(), brush2)) {
                    compositeShaderBrush = new CompositeShaderBrush(BrushKt.toShaderBrush(shaderBrush), BrushKt.toShaderBrush(brush2), BlendMode.Companion.m2964getSrcIn0nO6VwU());
                    this.compositeShader = compositeShaderBrush;
                }
                shaderBrush = compositeShaderBrush;
            }
            ShaderBrush shaderBrush2 = shaderBrush;
            if (path != null) {
                DrawScope.m3250drawPathGBMwjPU$default(drawScope, path, shaderBrush2, f, null, colorFilter, i, 8);
            } else if (CornerRadius.m2809equalsimpl0(j2, CornerRadius.Companion.m2812getZerokKHJgLs())) {
                DrawScope.m3252drawRectAsUm42w$default(drawScope, shaderBrush2, 0L, 0L, f, null, colorFilter, i, 22);
            } else {
                DrawScope.m3254drawRoundRectZuiqVtQ$default(drawScope, shaderBrush2, 0L, 0L, j2, f, null, colorFilter, this.shadow.m3313getBlendMode0nO6VwU(), 38);
            }
        }
    }
}
