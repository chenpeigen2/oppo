package androidx.compose.ui.text.platform.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPathEffect_androidKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CustomBulletSpan implements LeadingMarginSpan {
    public final float alpha;
    private final Brush brush;
    public final float bulletHeightPx;
    public final float bulletWidthPx;
    private final Density density;
    public final int diff;
    private final DrawStyle drawStyle;
    public final int minimumRequiredIndent;
    private final Shape shape;

    /* renamed from: $r8$lambda$oULVl-FUQ73Gsq6SJmIijOCV3-E, reason: not valid java name */
    public static Unit m4384$r8$lambda$oULVlFUQ73Gsq6SJmIijOCV3E(CustomBulletSpan customBulletSpan, long j, int i, Canvas canvas, Paint paint, int i2, float f) {
        Outline outlineMo170createOutlinePq9zytI = customBulletSpan.shape.mo170createOutlinePq9zytI(j, i > 0 ? LayoutDirection.Ltr : LayoutDirection.Rtl, customBulletSpan.density);
        float f2 = i2;
        if (outlineMo170createOutlinePq9zytI instanceof Outline.Generic) {
            canvas.save();
            Outline.Generic generic = (Outline.Generic) outlineMo170createOutlinePq9zytI;
            Rect bounds = generic.getBounds();
            canvas.translate(f2, f - ((bounds.getBottom() - bounds.getTop()) / 2.0f));
            Path path = generic.getPath();
            if (!(path instanceof AndroidPath)) {
                Expressions$28$$ExternalSyntheticBUOutline0.m("Unable to obtain android.graphics.Path");
                return null;
            }
            canvas.drawPath(((AndroidPath) path).getInternalPath(), paint);
            canvas.restore();
        } else if (outlineMo170createOutlinePq9zytI instanceof Outline.Rounded) {
            Outline.Rounded rounded = (Outline.Rounded) outlineMo170createOutlinePq9zytI;
            if (RoundRectKt.isSimple(rounded.getRoundRect())) {
                float fIntBitsToFloat = Float.intBitsToFloat((int) (rounded.getRoundRect().m2865getTopLeftCornerRadiuskKHJgLs() >> 32));
                canvas.drawRoundRect(f2, f - (rounded.getRoundRect().getHeight() / 2.0f), (rounded.getRoundRect().getWidth() * i) + f2, (rounded.getRoundRect().getHeight() / 2.0f) + f, fIntBitsToFloat, fIntBitsToFloat, paint);
            } else {
                Path Path = AndroidPath_androidKt.Path();
                Path.addRoundRect(rounded.getRoundRect(), Path.Direction.CounterClockwise);
                canvas.save();
                canvas.translate(f2, f - (rounded.getRoundRect().getHeight() / 2.0f));
                if (!(Path instanceof AndroidPath)) {
                    Expressions$28$$ExternalSyntheticBUOutline0.m("Unable to obtain android.graphics.Path");
                    return null;
                }
                canvas.drawPath(((AndroidPath) Path).getInternalPath(), paint);
                canvas.restore();
            }
        } else {
            if (!(outlineMo170createOutlinePq9zytI instanceof Outline.Rectangle)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            Outline.Rectangle rectangle = (Outline.Rectangle) outlineMo170createOutlinePq9zytI;
            Rect rect = rectangle.getRect();
            float bottom = f - ((rect.getBottom() - rect.getTop()) / 2.0f);
            Rect rect2 = rectangle.getRect();
            float right = rect2.getRight() - rect2.getLeft();
            Rect rect3 = rectangle.getRect();
            canvas.drawRect(f2, bottom, (right * i) + f2, ((rect3.getBottom() - rect3.getTop()) / 2.0f) + f, paint);
        }
        return Unit.INSTANCE;
    }

    public CustomBulletSpan(Shape shape, float f, float f2, float f3, Brush brush, float f4, DrawStyle drawStyle, Density density, float f5) {
        this.shape = shape;
        this.bulletWidthPx = f;
        this.bulletHeightPx = f2;
        this.brush = brush;
        this.alpha = f4;
        this.drawStyle = drawStyle;
        this.density = density;
        int iRoundToInt = MathKt.roundToInt(f + f3);
        this.minimumRequiredIndent = iRoundToInt;
        this.diff = MathKt.roundToInt(f5) - iRoundToInt;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        if (canvas == null) {
            return;
        }
        float f = (i3 + i5) / 2.0f;
        int i8 = i - this.minimumRequiredIndent;
        if (i8 < 0) {
            i8 = 0;
        }
        if (((Spanned) charSequence).getSpanStart(this) != i6 || paint == null) {
            return;
        }
        Paint.Style style = paint.getStyle();
        DrawStyle drawStyle = this.drawStyle;
        Integer numValueOf = null;
        if (Intrinsics.areEqual(drawStyle, Fill.INSTANCE)) {
            paint.setStyle(Paint.Style.FILL);
        } else {
            if (!(drawStyle instanceof Stroke)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            paint.setStyle(Paint.Style.STROKE);
            Stroke stroke = (Stroke) drawStyle;
            paint.setStrokeWidth(stroke.getWidth());
            paint.setStrokeMiter(stroke.getMiter());
            paint.setStrokeCap(DrawStyleSpan_androidKt.m4385toAndroidCapBeK7IIE(stroke.m3260getCapKaPHkGw()));
            paint.setStrokeJoin(DrawStyleSpan_androidKt.m4386toAndroidJoinWw9F2mQ(stroke.m3261getJoinLxFBmk8()));
            PathEffect pathEffect = stroke.getPathEffect();
            paint.setPathEffect(pathEffect != null ? AndroidPathEffect_androidKt.asAndroidPathEffect(pathEffect) : null);
        }
        float f2 = this.bulletWidthPx;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(this.bulletHeightPx) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
        Brush brush = this.brush;
        float f3 = this.alpha;
        if (brush == null) {
            if (!Float.isNaN(f3)) {
                numValueOf = Integer.valueOf(paint.getAlpha());
                paint.setAlpha((int) Math.rint(f3 * 255.0f));
            }
            m4384$r8$lambda$oULVlFUQ73Gsq6SJmIijOCV3E(this, jFloatToRawIntBits, i2, canvas, paint, i8, f);
            if (numValueOf != null) {
                paint.setAlpha(numValueOf.intValue());
            }
        } else {
            int i9 = i8;
            if (brush instanceof SolidColor) {
                int color = paint.getColor();
                if (!Float.isNaN(f3)) {
                    numValueOf = Integer.valueOf(paint.getAlpha());
                    paint.setAlpha((int) Math.rint(f3 * 255.0f));
                }
                paint.setColor(ColorKt.m3041toArgb8_81llA(((SolidColor) brush).m3159getValue0d7_KjU()));
                m4384$r8$lambda$oULVlFUQ73Gsq6SJmIijOCV3E(this, jFloatToRawIntBits, i2, canvas, paint, i9, f);
                paint.setColor(color);
                if (numValueOf != null) {
                    paint.setAlpha(numValueOf.intValue());
                }
            } else {
                if (!(brush instanceof ShaderBrush)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                Shader shader = paint.getShader();
                if (!Float.isNaN(f3)) {
                    numValueOf = Integer.valueOf(paint.getAlpha());
                    paint.setAlpha((int) Math.rint(f3 * 255.0f));
                }
                paint.setShader(((ShaderBrush) brush).mo2987createShaderuvyYCjk(jFloatToRawIntBits));
                m4384$r8$lambda$oULVlFUQ73Gsq6SJmIijOCV3E(this, jFloatToRawIntBits, i2, canvas, paint, i9, f);
                paint.setShader(shader);
                if (numValueOf != null) {
                    paint.setAlpha(numValueOf.intValue());
                }
            }
        }
        paint.setStyle(style);
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z) {
        int i = this.diff;
        if (i >= 0) {
            return 0;
        }
        return Math.abs(i);
    }
}
