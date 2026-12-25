package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.pager.PagerMeasureResult;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ CarouselState f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ CarouselItemDrawInfoImpl f$3;
    public /* synthetic */ Shape f$4;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jM4490copyZbe2FdA;
        Function0 function0 = this.f$0;
        CarouselState carouselState = this.f$1;
        int i = this.f$2;
        CarouselItemDrawInfoImpl carouselItemDrawInfoImpl = this.f$3;
        Shape shape = this.f$4;
        MeasureScope measureScope = (MeasureScope) obj;
        Measurable measurable = (Measurable) obj2;
        Constraints constraints = (Constraints) obj3;
        Strategy strategy = (Strategy) function0.invoke();
        if (!strategy.isValid) {
            return MeasureScope.layout$default(measureScope, 0, 0, null, new CarouselKt$$ExternalSyntheticLambda7(1), 4, null);
        }
        boolean z = ((PagerMeasureResult) carouselState.getPagerState$material3().getLayoutInfo()).getOrientation() == Orientation.Vertical;
        boolean z2 = measureScope.getLayoutDirection() == LayoutDirection.Rtl;
        float itemMainAxisSize = strategy.getItemMainAxisSize();
        if (z) {
            jM4490copyZbe2FdA = Constraints.m4490copyZbe2FdA(Constraints.m4500getMinWidthimpl(constraints.value), Constraints.m4498getMaxWidthimpl(constraints.value), MathKt.roundToInt(itemMainAxisSize), MathKt.roundToInt(itemMainAxisSize));
        } else {
            long j = constraints.value;
            jM4490copyZbe2FdA = Constraints.m4490copyZbe2FdA(MathKt.roundToInt(itemMainAxisSize), MathKt.roundToInt(itemMainAxisSize), Constraints.m4499getMinHeightimpl(j), Constraints.m4497getMaxHeightimpl(j));
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(jM4490copyZbe2FdA);
        float f = i != carouselState.getPagerState$material3().getCurrentPage() ? i == 0 ? 0.0f : 1.0f / i : 1.0f;
        boolean z3 = z2;
        int width = placeableMo3825measureBRTryo0.getWidth();
        float f2 = f;
        int height = placeableMo3825measureBRTryo0.getHeight();
        CarouselKt$$ExternalSyntheticLambda14 carouselKt$$ExternalSyntheticLambda14 = new CarouselKt$$ExternalSyntheticLambda14();
        carouselKt$$ExternalSyntheticLambda14.f$0 = placeableMo3825measureBRTryo0;
        carouselKt$$ExternalSyntheticLambda14.f$1 = f2;
        carouselKt$$ExternalSyntheticLambda14.f$2 = carouselState;
        carouselKt$$ExternalSyntheticLambda14.f$3 = strategy;
        carouselKt$$ExternalSyntheticLambda14.f$4 = i;
        carouselKt$$ExternalSyntheticLambda14.f$5 = z;
        carouselKt$$ExternalSyntheticLambda14.f$6 = carouselItemDrawInfoImpl;
        carouselKt$$ExternalSyntheticLambda14.f$7 = shape;
        carouselKt$$ExternalSyntheticLambda14.f$8 = z3;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, carouselKt$$ExternalSyntheticLambda14, 4, null);
    }
}
