package com.android.systemui.statusbar.quickactions.ui.compose;

import android.graphics.RectF;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class QuickActionsOverlayKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ RectF f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RectF rectF = this.f$0;
        int i = this.f$1;
        MeasureScope measureScope = (MeasureScope) obj;
        long j = ((Constraints) obj3).value;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(j);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        if (rectF != null) {
            float f = rectF.left;
            ref$IntRef.element = RangesKt___RangesKt.coerceIn(MathKt.roundToInt(ChangeSize$$ExternalSyntheticOutline0.m(rectF.right, f, 2.0f, f) - (width / 2.0f)), i, Math.max(i, (Constraints.m4498getMaxWidthimpl(j) - i) - width));
            ref$IntRef2.element = RangesKt___RangesKt.coerceIn(MathKt.roundToInt(rectF.bottom), i, Math.max(i, (Constraints.m4497getMaxHeightimpl(j) - i) - height));
        }
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        QuickActionsOverlayKt$$ExternalSyntheticLambda4 quickActionsOverlayKt$$ExternalSyntheticLambda4 = new QuickActionsOverlayKt$$ExternalSyntheticLambda4();
        quickActionsOverlayKt$$ExternalSyntheticLambda4.f$0 = placeableMo3825measureBRTryo0;
        quickActionsOverlayKt$$ExternalSyntheticLambda4.f$1 = ref$IntRef;
        quickActionsOverlayKt$$ExternalSyntheticLambda4.f$2 = ref$IntRef2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, null, quickActionsOverlayKt$$ExternalSyntheticLambda4, 4, null);
    }
}
