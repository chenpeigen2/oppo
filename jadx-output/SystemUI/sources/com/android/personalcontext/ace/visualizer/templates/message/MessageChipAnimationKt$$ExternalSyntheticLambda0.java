package com.android.personalcontext.ace.visualizer.templates.message;

import android.graphics.BlurMaskFilter;
import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Paint;
import androidx.compose.ui.graphics.PaintingStyle;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class MessageChipAnimationKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ Animatable f$4;
    public /* synthetic */ Dp f$5;
    public /* synthetic */ float f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ long f$9;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Animatable animatable = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        long j3 = this.f$3;
        Animatable animatable2 = this.f$4;
        Dp dp = this.f$5;
        float f = this.f$6;
        float f2 = this.f$7;
        float f3 = this.f$8;
        long j4 = this.f$9;
        DrawScope drawScope = (DrawScope) obj;
        float radians = (float) Math.toRadians(((Number) animatable.getValue()).floatValue());
        float fSqrt = ((float) Math.sqrt((Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) * Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L))) + (Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) * Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))))) / 2.0f;
        long jM2880getCenteruvyYCjk = SizeKt.m2880getCenteruvyYCjk(drawScope.mo3230getSizeNHjbRc());
        double d = radians;
        float fCos = (float) Math.cos(d);
        float fSin = (float) Math.sin(d);
        int i = (int) (jM2880getCenteruvyYCjk >> 32);
        float f4 = fCos * fSqrt;
        float fIntBitsToFloat = Float.intBitsToFloat(i) - f4;
        int i2 = (int) (jM2880getCenteruvyYCjk & 4294967295L);
        float f5 = fSqrt * fSin;
        float fIntBitsToFloat2 = Float.intBitsToFloat(i2) - f5;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) + f4;
        float fIntBitsToFloat4 = Float.intBitsToFloat(i2) + f5;
        Brush brushM2979linearGradientmHitzGk = Brush.Companion.m2979linearGradientmHitzGk(new Pair[]{TuplesKt.to(Float.valueOf(0.2f), Color.m2994boximpl(j)), TuplesKt.to(Float.valueOf(0.5f), Color.m2994boximpl(j2)), TuplesKt.to(Float.valueOf(0.8f), Color.m2994boximpl(j3))}, jFloatToRawIntBits, (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat4) & 4294967295L), TileMode.Companion.m3174getClamp3opZhB0());
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(MessageConstants.INSTANCE.m5318getCornerRadiusD9Ej5fM());
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_4) & 4294967295L);
        float fFloatValue = ((Number) animatable2.getValue()).floatValue();
        float f6 = 1.0f - fFloatValue;
        if (dp != null && Dp.m4513compareTo0680j_4(dp.value, Dp.m4514constructorimpl(0.0f)) > 0) {
            Canvas canvas = ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getCanvas();
            Paint Paint = AndroidPaint_androidKt.Paint();
            Paint.mo2916setStylek9PVt8s(PaintingStyle.Companion.m3113getStrokeTiuSbCo());
            Paint.setStrokeWidth(f);
            Paint.asFrameworkPaint().setMaskFilter(new BlurMaskFilter(f2, BlurMaskFilter.Blur.NORMAL));
            brushM2979linearGradientmHitzGk.mo2971applyToPq9zytI(drawScope.mo3230getSizeNHjbRc(), Paint, 0.2f * f6);
            canvas.drawRoundRect(0.0f, 0.0f, Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)), Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits2 & 4294967295L)), Paint);
        }
        float f7 = f3 / 2.0f;
        long jFloatToRawIntBits3 = (Float.floatToRawIntBits(f7) << 32) | (Float.floatToRawIntBits(f7) & 4294967295L);
        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) - f3;
        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) - f3;
        long jFloatToRawIntBits4 = (Float.floatToRawIntBits(fIntBitsToFloat5) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat6) & 4294967295L);
        Stroke stroke = new Stroke(f3, 0.0f, 0, 0, null, 30);
        DrawScope.m3254drawRoundRectZuiqVtQ$default(drawScope, brushM2979linearGradientmHitzGk, jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits2, f6, stroke, null, 0, 192);
        DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j4, jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits2, stroke, fFloatValue, 0, 192);
        return Unit.INSTANCE;
    }
}
