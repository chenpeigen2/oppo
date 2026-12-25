package com.android.compose.layout;

import android.graphics.Point;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ContainerizeKt$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ WindowInsets f$0;
    public /* synthetic */ ContainerConfig f$1;
    public /* synthetic */ ContainerLayout f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        WindowInsets windowInsets = this.f$0;
        MeasureScope measureScope = (MeasureScope) obj;
        ContainerPlacement containerPlacementM4962calculateContainerPlacementm8Kt_7k = this.f$1.m4962calculateContainerPlacementm8Kt_7k(measureScope, ((Constraints) obj3).value, this.f$2, windowInsets.getBottom(measureScope), windowInsets.getTop(measureScope));
        long j = containerPlacementM4962calculateContainerPlacementm8Kt_7k.size;
        Point pointComponent2 = containerPlacementM4962calculateContainerPlacementm8Kt_7k.component2();
        Constraints.Companion.getClass();
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo((int) (j >> 32), (int) (j & 4294967295L)));
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        ContainerizeKt$$ExternalSyntheticLambda1 containerizeKt$$ExternalSyntheticLambda1 = new ContainerizeKt$$ExternalSyntheticLambda1();
        containerizeKt$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo0;
        containerizeKt$$ExternalSyntheticLambda1.f$1 = pointComponent2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, containerizeKt$$ExternalSyntheticLambda1, 4, null);
    }
}
