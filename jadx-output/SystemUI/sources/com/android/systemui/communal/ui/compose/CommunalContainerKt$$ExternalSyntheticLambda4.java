package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.TileMode;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ State f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        State state = this.f$3;
        DrawScope drawScope = (DrawScope) obj;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) / 2.0f) + f;
        float fIntBitsToFloat2 = (2.0f * f) + Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L));
        float fFloatValue = (((Number) state.getValue()).floatValue() * fIntBitsToFloat2) - f;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(-f) << 32) | (Float.floatToRawIntBits(fFloatValue) & 4294967295L);
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) + f;
        float fFloatValue2 = ((1.0f - ((Number) state.getValue()).floatValue()) * fIntBitsToFloat2) - f;
        long jFloatToRawIntBits2 = (Float.floatToRawIntBits(fIntBitsToFloat3) << 32) | (Float.floatToRawIntBits(fFloatValue2) & 4294967295L);
        Brush.Companion companion = Brush.Companion;
        Brush brushM2980radialGradientP_VxKs = companion.m2980radialGradientP_VxKs((List<Color>) CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{Color.m2994boximpl(j), Color.m2994boximpl(j2)}), jFloatToRawIntBits2, fIntBitsToFloat, TileMode.Companion.m3174getClamp3opZhB0());
        BlendMode.Companion companion2 = BlendMode.Companion;
        DrawScope.m3244drawCircleV9BoPsw$default(drawScope, brushM2980radialGradientP_VxKs, fIntBitsToFloat, jFloatToRawIntBits2, companion2.m2963getSrcAtop0nO6VwU(), 56);
        DrawScope.m3244drawCircleV9BoPsw$default(drawScope, companion.m2980radialGradientP_VxKs((List<Color>) CollectionsKt__CollectionsKt.listOf((Object[]) new Color[]{Color.m2994boximpl(j), Color.m2994boximpl(j2)}), jFloatToRawIntBits, fIntBitsToFloat, TileMode.Companion.m3174getClamp3opZhB0()), fIntBitsToFloat, jFloatToRawIntBits, companion2.m2963getSrcAtop0nO6VwU(), 56);
        return Unit.INSTANCE;
    }
}
