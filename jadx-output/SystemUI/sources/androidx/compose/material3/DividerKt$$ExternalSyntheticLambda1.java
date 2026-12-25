package androidx.compose.material3;

import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class DividerKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ float f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                float f = this.f$0;
                long j = this.f$1;
                DrawScope drawScope = (DrawScope) obj;
                float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(f);
                long jFloatToRawIntBits = (Float.floatToRawIntBits(drawScope.mo239toPx0680j_4(f) / 2.0f) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L);
                float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(f) / 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L));
                drawScope.mo3218drawLineNGM6Ib0(j, jFloatToRawIntBits, (Float.floatToRawIntBits(fMo239toPx0680j_42) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & 4294967295L), fMo239toPx0680j_4, (496 & 16) != 0 ? Stroke.Companion.m3262getDefaultCapKaPHkGw() : 0, null, (496 & 64) != 0 ? 1.0f : 0.0f, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
                break;
            default:
                float f2 = this.f$0;
                long j2 = this.f$1;
                DrawScope drawScope2 = (DrawScope) obj;
                float fMo239toPx0680j_43 = drawScope2.mo239toPx0680j_4(f2);
                float fMo239toPx0680j_44 = drawScope2.mo239toPx0680j_4(f2) / 2.0f;
                long jFloatToRawIntBits2 = (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_44) & 4294967295L);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope2.mo3230getSizeNHjbRc() >> 32));
                float fMo239toPx0680j_45 = drawScope2.mo239toPx0680j_4(f2) / 2.0f;
                drawScope2.mo3218drawLineNGM6Ib0(j2, jFloatToRawIntBits2, (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_45) & 4294967295L), fMo239toPx0680j_43, (496 & 16) != 0 ? Stroke.Companion.m3262getDefaultCapKaPHkGw() : 0, null, (496 & 64) != 0 ? 1.0f : 0.0f, null, DrawScope.Companion.m3258getDefaultBlendMode0nO6VwU());
                break;
        }
        return Unit.INSTANCE;
    }
}
