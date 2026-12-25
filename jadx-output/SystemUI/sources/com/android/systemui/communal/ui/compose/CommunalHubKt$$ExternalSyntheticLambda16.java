package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.android.systemui.communal.util.DensityUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda16 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ SolidColor f$1;
    public /* synthetic */ float f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        SolidColor solidColor = this.f$1;
        float f2 = this.f$2;
        DrawScope drawScope = (DrawScope) obj;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(Dimensions.Companion.m5638getWidgetOutlinePaddingD9Ej5fM());
        float f3 = -fMo239toPx0680j_4;
        float f4 = fMo239toPx0680j_4 * 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) + f4;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) + f4;
        DrawScope.m3254drawRoundRectZuiqVtQ$default(drawScope, solidColor, (Float.floatToRawIntBits(f3) << 32) | (Float.floatToRawIntBits(f3) & 4294967295L), (Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), (Float.floatToRawIntBits(r0) & 4294967295L) | (Float.floatToRawIntBits(drawScope.mo239toPx0680j_4(f)) << 32), f2, new Stroke(drawScope.mo239toPx0680j_4(DensityUtils.Companion.m5671getAdjustedDpu2uoSUM(3)), 0.0f, 0, 0, null, 30), null, 0, 192);
        return Unit.INSTANCE;
    }
}
