package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaKt$$ExternalSyntheticLambda41 implements Function3 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Constraints constraints = (Constraints) obj3;
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) obj2).mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(constraints.value, 0, Math.min(Math.round(this.f$0 * this.f$1), Constraints.m4498getMaxWidthimpl(constraints.value)), 0, 0, 13, null));
        int measuredWidth = placeableMo3825measureBRTryo0.getMeasuredWidth();
        int measuredHeight = placeableMo3825measureBRTryo0.getMeasuredHeight();
        MediaKt$$ExternalSyntheticLambda38 mediaKt$$ExternalSyntheticLambda38 = new MediaKt$$ExternalSyntheticLambda38(1);
        mediaKt$$ExternalSyntheticLambda38.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, measuredWidth, measuredHeight, null, mediaKt$$ExternalSyntheticLambda38, 4, null);
    }
}
