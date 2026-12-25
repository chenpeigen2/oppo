package androidx.compose.material3;

import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ Function1 f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        float fM4514constructorimpl = this.f$1;
        Function0 function0 = this.f$2;
        long j = this.f$3;
        long j2 = this.f$4;
        Function1 function1 = this.f$5;
        DrawScope drawScope = (DrawScope) obj;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L));
        if (i != StrokeCap.Companion.m3165getButtKaPHkGw() && Float.intBitsToFloat((int) (4294967295L & drawScope.mo3230getSizeNHjbRc())) <= Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))) {
            fM4514constructorimpl = Dp.m4514constructorimpl(drawScope.mo235toDpu2uoSUM(fIntBitsToFloat) + fM4514constructorimpl);
        }
        float fMo235toDpu2uoSUM = fM4514constructorimpl / drawScope.mo235toDpu2uoSUM(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)));
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        float fMin = Math.min(fFloatValue, fMo235toDpu2uoSUM) + fFloatValue;
        if (fMin <= 1.0f) {
            ProgressIndicatorKt.m1542drawLinearIndicatorqYKTg0g(drawScope, fMin, 1.0f, j, fIntBitsToFloat, i);
        }
        ProgressIndicatorKt.m1542drawLinearIndicatorqYKTg0g(drawScope, 0.0f, fFloatValue, j2, fIntBitsToFloat, i);
        function1.invoke(drawScope);
        return Unit.INSTANCE;
    }
}
