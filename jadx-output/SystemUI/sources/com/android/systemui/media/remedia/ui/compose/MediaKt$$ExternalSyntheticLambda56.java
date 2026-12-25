package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.SliderColors;
import androidx.compose.material3.SliderState;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda56 implements Function1 {
    public /* synthetic */ SliderState f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Animatable f$3;
    public /* synthetic */ Path f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ SliderColors f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j;
        float f;
        AndroidPath androidPath;
        char c;
        SliderState sliderState = this.f$0;
        float f2 = this.f$1;
        float f3 = this.f$2;
        Animatable animatable = this.f$3;
        Path path = this.f$4;
        State state = this.f$5;
        boolean z = this.f$6;
        SliderColors sliderColors = this.f$7;
        DrawScope drawScope = (DrawScope) obj;
        char c2 = ' ';
        float value = sliderState.getValue() * Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32));
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(f2);
        float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(((Dp) state.getValue()).value);
        float fMo239toPx0680j_43 = drawScope.mo239toPx0680j_4(f3);
        float f4 = fMo239toPx0680j_43 / 2.0f;
        float fFloatValue = ((Number) animatable.getValue()).floatValue() * fMo239toPx0680j_43;
        int iIntBitsToFloat = (int) ((Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) + fMo239toPx0680j_43) / f4);
        AndroidPath androidPath2 = (AndroidPath) path;
        androidPath2.reset();
        int i = iIntBitsToFloat + 3;
        int i2 = 0;
        float f5 = 0.0f;
        while (i2 < i) {
            float f6 = f4 / 2.0f;
            float f7 = (f5 + f6) - (fFloatValue + value);
            float f8 = 1.0f;
            if (f7 <= 0.0f) {
                c = c2;
            } else if (f7 < fMo239toPx0680j_43) {
                f8 = 1.0f - (f7 / fMo239toPx0680j_43);
                c = c2;
            } else {
                c = c2;
                f8 = 0.0f;
            }
            float f9 = fMo239toPx0680j_42 * f8;
            if (i2 % 2 == 0) {
                f9 = -f9;
            }
            androidPath2.relativeQuadraticTo(f6, f9, f4, 0.0f);
            f5 += f4;
            i2++;
            c2 = c;
        }
        char c3 = c2;
        float f10 = -fFloatValue;
        ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(f10, 0.0f);
        try {
            if (z) {
                drawScope.mo3218drawLineNGM6Ib0(sliderColors.m1607getInactiveTrackColor0d7_KjU(), (Float.floatToRawIntBits(0.0f) & 4294967295L) | (Float.floatToRawIntBits(value + fFloatValue) << c3), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> c3)) + fFloatValue) << c3) | (Float.floatToRawIntBits(0.0f) & 4294967295L), drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(2.0f)), (496 & 16) != 0 ? Stroke.Companion.m3262getDefaultCapKaPHkGw() : StrokeCap.Companion.m3166getRoundKaPHkGw(), null, (496 & 64) != 0 ? 1.0f : 0.0f, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
                f = fFloatValue;
                androidPath = androidPath2;
            } else {
                float f11 = (-fMo239toPx0680j_4) * 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> c3)) + fFloatValue;
                float f12 = fMo239toPx0680j_4 * 2.0f;
                int iM2993getIntersectrtfAjoo = ClipOp.Companion.m2993getIntersectrtfAjoo();
                CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
                long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
                canvasDrawScope$drawContext$1.getCanvas().save();
                try {
                    ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3238clipRectN_I0leg(fFloatValue, f11, fIntBitsToFloat, f12, iM2993getIntersectrtfAjoo);
                    try {
                        f = fFloatValue;
                        androidPath = androidPath2;
                        j = jMo3235getSizeNHjbRc;
                        try {
                            DrawScope.m3251drawPathLG529CI$default(drawScope, androidPath, sliderColors.m1607getInactiveTrackColor0d7_KjU(), new Stroke(drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(2.0f)), 0.0f, StrokeCap.Companion.m3166getRoundKaPHkGw(), 0, null, 26), 0, 52);
                            canvasDrawScope$drawContext$1.getCanvas().restore();
                            canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(j);
                        } catch (Throwable th) {
                            th = th;
                            canvasDrawScope$drawContext$1.getCanvas().restore();
                            canvasDrawScope$drawContext$1.mo3236setSizeuvyYCjk(j);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = jMo3235getSizeNHjbRc;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = jMo3235getSizeNHjbRc;
                }
            }
            float f13 = (-fMo239toPx0680j_4) * 2.0f;
            float f14 = value + f;
            float f15 = fMo239toPx0680j_4 * 2.0f;
            int iM2993getIntersectrtfAjoo2 = ClipOp.Companion.m2993getIntersectrtfAjoo();
            CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$12 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
            long jMo3235getSizeNHjbRc2 = canvasDrawScope$drawContext$12.mo3235getSizeNHjbRc();
            canvasDrawScope$drawContext$12.getCanvas().save();
            try {
                ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$12.getTransform()).m3238clipRectN_I0leg(f, f13, f14, f15, iM2993getIntersectrtfAjoo2);
                DrawScope.m3251drawPathLG529CI$default(drawScope, androidPath, sliderColors.m1600getActiveTrackColor0d7_KjU(), new Stroke(drawScope.mo239toPx0680j_4(Dp.m4514constructorimpl(2.0f)), 0.0f, StrokeCap.Companion.m3166getRoundKaPHkGw(), 0, null, 26), 0, 52);
                ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-f10, -0.0f);
                return Unit.INSTANCE;
            } finally {
                canvasDrawScope$drawContext$12.getCanvas().restore();
                canvasDrawScope$drawContext$12.mo3236setSizeuvyYCjk(jMo3235getSizeNHjbRc2);
            }
        } catch (Throwable th4) {
            ((CanvasDrawScopeKt$asDrawTransform$1) ((CanvasDrawScope$drawContext$1) drawScope.getDrawContext()).getTransform()).translate(-f10, -0.0f);
            throw th4;
        }
    }
}
