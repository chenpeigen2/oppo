package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import com.android.systemui.common.ui.compose.MeasurableExtKt;
import com.android.systemui.media.remedia.ui.compose.Media;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaKt$RevealedContent$2$1 implements MeasurePolicy {
    public /* synthetic */ float $horizontalPadding;
    public /* synthetic */ Function0 $revealAmount;

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Placeable placeableMo3825measureBRTryo0 = MeasurableExtKt.singleton(list, Media.LayoutId.CardRevealedContent).mo3825measureBRTryo0(j);
        int iMin = Math.min(placeableMo3825measureBRTryo0.getMeasuredWidth() + (measureScope.mo233roundToPx0680j_4(this.$horizontalPadding) * 2), Constraints.m4498getMaxWidthimpl(j));
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        Function0 function0 = this.$revealAmount;
        MediaKt$$ExternalSyntheticLambda8 mediaKt$$ExternalSyntheticLambda8 = new MediaKt$$ExternalSyntheticLambda8(1);
        mediaKt$$ExternalSyntheticLambda8.f$1 = function0;
        mediaKt$$ExternalSyntheticLambda8.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iMin, iM4497getMaxHeightimpl, null, mediaKt$$ExternalSyntheticLambda8, 4, null);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
