package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda12 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ State f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ State f$4;
    public /* synthetic */ long f$5;
    public /* synthetic */ State f$6;
    public /* synthetic */ State f$7;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        float fM4514constructorimpl = this.f$1;
        State state = this.f$2;
        long j = this.f$3;
        State state2 = this.f$4;
        long j2 = this.f$5;
        State state3 = this.f$6;
        State state4 = this.f$7;
        DrawScope drawScope = (DrawScope) obj;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L));
        if (i != StrokeCap.Companion.m3165getButtKaPHkGw() && Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) <= Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))) {
            fM4514constructorimpl = Dp.m4514constructorimpl(drawScope.mo235toDpu2uoSUM(fIntBitsToFloat) + fM4514constructorimpl);
        }
        float fMo235toDpu2uoSUM = fM4514constructorimpl / drawScope.mo235toDpu2uoSUM(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)));
        if (((Number) state.getValue()).floatValue() < 1.0f - fMo235toDpu2uoSUM) {
            ProgressIndicatorKt.m1542drawLinearIndicatorqYKTg0g(drawScope, ((Number) state.getValue()).floatValue() > 0.0f ? ((Number) state.getValue()).floatValue() + fMo235toDpu2uoSUM : 0.0f, 1.0f, j, fIntBitsToFloat, i);
        }
        long j3 = j;
        if (((Number) state.getValue()).floatValue() - ((Number) state2.getValue()).floatValue() > 0.0f) {
            ProgressIndicatorKt.m1542drawLinearIndicatorqYKTg0g(drawScope, ((Number) state.getValue()).floatValue(), ((Number) state2.getValue()).floatValue(), j2, fIntBitsToFloat, i);
        }
        if (((Number) state2.getValue()).floatValue() > fMo235toDpu2uoSUM) {
            ProgressIndicatorKt.m1542drawLinearIndicatorqYKTg0g(drawScope, ((Number) state3.getValue()).floatValue() > 0.0f ? ((Number) state3.getValue()).floatValue() + fMo235toDpu2uoSUM : 0.0f, ((Number) state2.getValue()).floatValue() < 1.0f ? ((Number) state2.getValue()).floatValue() - fMo235toDpu2uoSUM : 1.0f, j3, fIntBitsToFloat, i);
            j3 = j3;
        }
        if (((Number) state3.getValue()).floatValue() - ((Number) state4.getValue()).floatValue() > 0.0f) {
            ProgressIndicatorKt.m1542drawLinearIndicatorqYKTg0g(drawScope, ((Number) state3.getValue()).floatValue(), ((Number) state4.getValue()).floatValue(), j2, fIntBitsToFloat, i);
        }
        if (((Number) state4.getValue()).floatValue() > fMo235toDpu2uoSUM) {
            ProgressIndicatorKt.m1542drawLinearIndicatorqYKTg0g(drawScope, 0.0f, ((Number) state4.getValue()).floatValue() < 1.0f ? ((Number) state4.getValue()).floatValue() - fMo235toDpu2uoSUM : 1.0f, j3, fIntBitsToFloat, i);
        }
        return Unit.INSTANCE;
    }
}
