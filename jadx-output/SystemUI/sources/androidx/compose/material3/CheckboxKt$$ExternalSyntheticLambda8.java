package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.util.MathHelpersKt;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CheckboxKt$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ State f$1;
    public /* synthetic */ Stroke f$2;
    public /* synthetic */ State f$3;
    public /* synthetic */ State f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ Stroke f$6;
    public /* synthetic */ CheckDrawingCache f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state;
        Stroke stroke;
        State state2;
        State state3;
        State state4 = this.f$0;
        State state5 = this.f$1;
        Stroke stroke2 = this.f$2;
        State state6 = this.f$3;
        State state7 = this.f$4;
        State state8 = this.f$5;
        Stroke stroke3 = this.f$6;
        CheckDrawingCache checkDrawingCache = this.f$7;
        DrawScope drawScope = (DrawScope) obj;
        long j = ((Color) state4.getValue()).value;
        long j2 = ((Color) state5.getValue()).value;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(CheckboxKt.RadiusSize);
        float width = stroke2.getWidth() / 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32));
        Color.Companion companion = Color.Companion;
        if (ULong.m10838equalsimpl0(j, j2)) {
            DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j, 0L, (Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(fMo239toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_4) & 4294967295L), Fill.INSTANCE, 0.0f, 0, 226);
            state = state6;
            state2 = state7;
            state3 = state8;
            stroke = stroke3;
        } else {
            float width2 = stroke2.getWidth();
            float width3 = stroke2.getWidth();
            float width4 = fIntBitsToFloat - (stroke2.getWidth() * 2.0f);
            float width5 = fIntBitsToFloat - (stroke2.getWidth() * 2.0f);
            long jFloatToRawIntBits = (Float.floatToRawIntBits(width4) << 32) | (Float.floatToRawIntBits(width5) & 4294967295L);
            float fMax = Math.max(0.0f, fMo239toPx0680j_4 - stroke2.getWidth());
            DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j, (Float.floatToRawIntBits(width2) << 32) | (Float.floatToRawIntBits(width3) & 4294967295L), jFloatToRawIntBits, (Float.floatToRawIntBits(fMax) << 32) | (Float.floatToRawIntBits(fMax) & 4294967295L), Fill.INSTANCE, 0.0f, 0, 224);
            float width6 = fIntBitsToFloat - stroke2.getWidth();
            float width7 = fIntBitsToFloat - stroke2.getWidth();
            state = state6;
            stroke = stroke3;
            state2 = state7;
            state3 = state8;
            DrawScope.m3255drawRoundRectuAw5IA$default(drawScope, j2, (Float.floatToRawIntBits(width) << 32) | (Float.floatToRawIntBits(width) & 4294967295L), (Float.floatToRawIntBits(width6) << 32) | (Float.floatToRawIntBits(width7) & 4294967295L), (Float.floatToRawIntBits(r7) & 4294967295L) | (Float.floatToRawIntBits(fMo239toPx0680j_4 - width) << 32), stroke2, 0.0f, 0, 224);
            drawScope = drawScope;
        }
        long j3 = ((Color) state.getValue()).value;
        float fFloatValue = ((Number) state2.getValue()).floatValue();
        float fFloatValue2 = ((Number) state3.getValue()).floatValue();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32));
        float fLerp = MathHelpersKt.lerp(0.4f, 0.5f, fFloatValue2);
        float fLerp2 = MathHelpersKt.lerp(0.7f, 0.5f, fFloatValue2);
        float fLerp3 = MathHelpersKt.lerp(0.5f, 0.5f, fFloatValue2);
        float fLerp4 = MathHelpersKt.lerp(0.3f, 0.5f, fFloatValue2);
        ((AndroidPath) checkDrawingCache.getCheckPath()).rewind();
        ((AndroidPath) checkDrawingCache.getCheckPath()).moveTo(0.2f * fIntBitsToFloat2, fLerp3 * fIntBitsToFloat2);
        ((AndroidPath) checkDrawingCache.getCheckPath()).lineTo(fLerp * fIntBitsToFloat2, fLerp2 * fIntBitsToFloat2);
        ((AndroidPath) checkDrawingCache.getCheckPath()).lineTo(0.8f * fIntBitsToFloat2, fIntBitsToFloat2 * fLerp4);
        checkDrawingCache.getPathMeasure().setPath(checkDrawingCache.getCheckPath(), false);
        ((AndroidPath) checkDrawingCache.getPathToDraw()).rewind();
        checkDrawingCache.getPathMeasure().getSegment(0.0f, checkDrawingCache.getPathMeasure().getLength() * fFloatValue, checkDrawingCache.getPathToDraw(), true);
        DrawScope.m3251drawPathLG529CI$default(drawScope, checkDrawingCache.getPathToDraw(), j3, stroke, 0, 52);
        return Unit.INSTANCE;
    }
}
