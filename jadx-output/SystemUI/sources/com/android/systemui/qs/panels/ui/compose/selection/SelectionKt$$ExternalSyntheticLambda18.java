package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        long j = this.f$1;
        float f2 = this.f$2;
        Function0 function0 = this.f$3;
        LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) ((ContentDrawScope) obj);
        layoutNodeDrawScope.drawContent();
        float fMo239toPx0680j_4 = layoutNodeDrawScope.mo239toPx0680j_4(f);
        SolidColor solidColor = new SolidColor(j);
        float fMo239toPx0680j_42 = layoutNodeDrawScope.mo239toPx0680j_4(f2);
        float f3 = fMo239toPx0680j_4 / 2.0f;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() >> 32)) - fMo239toPx0680j_4;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (layoutNodeDrawScope.mo3230getSizeNHjbRc() & 4294967295L)) - fMo239toPx0680j_4;
        long jFloatToRawIntBits2 = Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L;
        DrawScope.m3254drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, solidColor, jFloatToRawIntBits, jFloatToRawIntBits2 | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (Float.floatToRawIntBits(fMo239toPx0680j_42) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_42) & 4294967295L), ((Number) function0.invoke()).floatValue(), new Stroke(fMo239toPx0680j_4, 0.0f, 0, 0, null, 30), null, 0, 192);
        return Unit.INSTANCE;
    }
}
