package androidx.compose.material3;

import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ProgressIndicatorKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ long f$4;
    public /* synthetic */ Stroke f$5;
    public /* synthetic */ long f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function0 function0 = this.f$0;
        int i = this.f$1;
        float fM4514constructorimpl = this.f$2;
        float f = this.f$3;
        long j = this.f$4;
        Stroke stroke = this.f$5;
        long j2 = this.f$6;
        DrawScope drawScope = (DrawScope) obj;
        float fFloatValue = ((Number) function0.invoke()).floatValue() * 360.0f;
        if (i != StrokeCap.Companion.m3165getButtKaPHkGw() && Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) <= Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))) {
            fM4514constructorimpl = Dp.m4514constructorimpl(fM4514constructorimpl + f);
        }
        float fMo235toDpu2uoSUM = (fM4514constructorimpl / ((float) (drawScope.mo235toDpu2uoSUM(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))) * 3.141592653589793d))) * 360.0f;
        ProgressIndicatorKt.m1541drawCircularIndicator42QJj7c(drawScope, Math.min(fFloatValue, fMo235toDpu2uoSUM) + 270.0f + fFloatValue, (360.0f - fFloatValue) - (Math.min(fFloatValue, fMo235toDpu2uoSUM) * 2.0f), j, stroke);
        ProgressIndicatorKt.m1541drawCircularIndicator42QJj7c(drawScope, 270.0f, fFloatValue, j2, stroke);
        return Unit.INSTANCE;
    }
}
