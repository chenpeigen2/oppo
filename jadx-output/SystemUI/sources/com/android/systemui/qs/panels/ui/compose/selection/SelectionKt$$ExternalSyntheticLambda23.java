package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda23 implements Function1 {
    public /* synthetic */ Constraints f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Placeable f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Constraints constraints = this.f$0;
        Function0 function0 = this.f$1;
        Function0 function02 = this.f$2;
        Placeable placeable = this.f$3;
        float fM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(constraints.value) / 2.0f;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(Constraints.m4498getMaxWidthimpl(constraints.value) - fM4497getMaxHeightimpl) << 32) | (Float.floatToRawIntBits(fM4497getMaxHeightimpl) & 4294967295L);
        double dFloatValue = ((Number) function0.invoke()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) + (((float) Math.cos(dFloatValue)) * fM4497getMaxHeightimpl);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)) + (fM4497getMaxHeightimpl * ((float) Math.sin(dFloatValue)));
        long jM2835plusMKHz9U = Offset.m2835plusMKHz9U((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), ((Offset) function02.invoke()).packedValue);
        Placeable.PlacementScope.placeRelative$default((Placeable.PlacementScope) obj, placeable, MathKt.roundToInt(Float.intBitsToFloat((int) (jM2835plusMKHz9U >> 32))) - (placeable.getWidth() / 2), MathKt.roundToInt(Float.intBitsToFloat((int) (jM2835plusMKHz9U & 4294967295L))) - (placeable.getHeight() / 2), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
