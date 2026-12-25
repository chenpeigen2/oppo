package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ResizeableItemFrameKt$$ExternalSyntheticLambda20 implements Function1 {
    public /* synthetic */ float f$0;
    public /* synthetic */ ResizeableItemFrameViewModel f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ float f$3;
    public /* synthetic */ float f$4;
    public /* synthetic */ SolidColor f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f = this.f$0;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel = this.f$1;
        Function0 function0 = this.f$2;
        float f2 = this.f$3;
        float f3 = this.f$4;
        SolidColor solidColor = this.f$5;
        DrawScope drawScope = (DrawScope) obj;
        float fMo239toPx0680j_4 = drawScope.mo239toPx0680j_4(f);
        float offset = resizeableItemFrameViewModel.getTopDragState().getOffset();
        Float fValueOf = Float.valueOf(offset);
        if ((Float.floatToRawIntBits(offset) & Integer.MAX_VALUE) >= 2139095040) {
            fValueOf = null;
        }
        float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 0.0f;
        float offset2 = resizeableItemFrameViewModel.getBottomDragState().getOffset();
        Float fValueOf2 = (Float.floatToRawIntBits(offset2) & Integer.MAX_VALUE) < 2139095040 ? Float.valueOf(offset2) : null;
        float fFloatValue2 = fValueOf2 != null ? fValueOf2.floatValue() : 0.0f;
        float fFloatValue3 = ((Number) function0.invoke()).floatValue();
        float f4 = -fMo239toPx0680j_4;
        float f5 = fMo239toPx0680j_4 * 2.0f;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32)) + f5) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L)) + (-fFloatValue) + fFloatValue2 + f5) & 4294967295L);
        float fMo239toPx0680j_42 = drawScope.mo239toPx0680j_4(f2);
        DrawScope.m3254drawRoundRectZuiqVtQ$default(drawScope, solidColor, (Float.floatToRawIntBits(fFloatValue + f4) & 4294967295L) | (Float.floatToRawIntBits(f4) << 32), jFloatToRawIntBits, (Float.floatToRawIntBits(fMo239toPx0680j_42) << 32) | (Float.floatToRawIntBits(fMo239toPx0680j_42) & 4294967295L), fFloatValue3, new Stroke(drawScope.mo239toPx0680j_4(f3), 0.0f, 0, 0, null, 30), null, 0, 192);
        return Unit.INSTANCE;
    }
}
