package androidx.compose.material3;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ State f$4;
    public /* synthetic */ State f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ Stroke f$7;
    public /* synthetic */ long f$8;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        float f;
        long j;
        char c;
        long j2;
        State state = this.f$0;
        int i = this.f$1;
        float fM4514constructorimpl = this.f$2;
        float f2 = this.f$3;
        State state2 = this.f$4;
        State state3 = this.f$5;
        long j3 = this.f$6;
        Stroke stroke = this.f$7;
        long j4 = this.f$8;
        DrawScope drawScope = (DrawScope) obj;
        float fFloatValue = ((Number) state.getValue()).floatValue() * 360.0f;
        if (i == StrokeCap.Companion.m3165getButtKaPHkGw()) {
            f = 360.0f;
            j = j3;
            c = ' ';
        } else {
            f = 360.0f;
            j = j3;
            c = ' ';
            if (Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) <= Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))) {
                fM4514constructorimpl = Dp.m4514constructorimpl(fM4514constructorimpl + f2);
            }
        }
        float fMo235toDpu2uoSUM = (fM4514constructorimpl / ((float) (drawScope.mo235toDpu2uoSUM(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> c))) * 3.141592653589793d))) * f;
        float fFloatValue2 = ((Number) state3.getValue()).floatValue() + ((Number) state2.getValue()).floatValue();
        long jMo3229getCenterF1C5BW0 = drawScope.mo3229getCenterF1C5BW0();
        CanvasDrawScope$drawContext$1 canvasDrawScope$drawContext$1 = (CanvasDrawScope$drawContext$1) drawScope.getDrawContext();
        long jMo3235getSizeNHjbRc = canvasDrawScope$drawContext$1.mo3235getSizeNHjbRc();
        canvasDrawScope$drawContext$1.getCanvas().save();
        try {
            ((CanvasDrawScopeKt$asDrawTransform$1) canvasDrawScope$drawContext$1.getTransform()).m3241rotateUv8p0NA(fFloatValue2, jMo3229getCenterF1C5BW0);
            j2 = jMo3235getSizeNHjbRc;
            try {
                ProgressIndicatorKt.m1541drawCircularIndicator42QJj7c(drawScope, Math.min(fFloatValue, fMo235toDpu2uoSUM) + fFloatValue, (f - fFloatValue) - (Math.min(fFloatValue, fMo235toDpu2uoSUM) * 2.0f), j, stroke);
                ProgressIndicatorKt.m1541drawCircularIndicator42QJj7c(drawScope, 0.0f, fFloatValue, j4, stroke);
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j2);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                ChangeSize$$ExternalSyntheticOutline0.m(canvasDrawScope$drawContext$1, j2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j2 = jMo3235getSizeNHjbRc;
        }
    }
}
