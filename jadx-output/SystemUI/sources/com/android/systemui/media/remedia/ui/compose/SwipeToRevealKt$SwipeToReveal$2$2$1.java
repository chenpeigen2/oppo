package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import com.android.compose.gesture.effect.OffsetOverscrollEffect;
import java.lang.invoke.VarHandle;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SwipeToRevealKt$SwipeToReveal$2$2$1 implements MeasurePolicy {
    public /* synthetic */ Density $density;
    public /* synthetic */ OffsetOverscrollEffect $foregroundContentEffect;
    public /* synthetic */ SwipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 $revealedContentBoxWidth;
    public /* synthetic */ RevealedContentDragController $revealedContentDragController;
    public /* synthetic */ OffsetOverscrollEffect $revealedContentEffect;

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
        SwipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1 = this.$revealedContentBoxWidth;
        if (list.size() != 1) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) list.get(0)).mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null));
        swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1.setValue(placeableMo3825measureBRTryo0.getMeasuredWidth());
        boolean z = SwipeToRevealKt.SwipeToReveal$lambda$11$revealAmount(swipeToRevealKt$SwipeToReveal$revealedContentBoxWidth$1$1, this.$revealedContentDragController, this.$density, this.$foregroundContentEffect, this.$revealedContentEffect) >= 0.0f;
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        SwipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0 swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0 = new SwipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0();
        swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, null, swipeToRevealKt$SwipeToReveal$2$2$1$$ExternalSyntheticLambda0, 4, null);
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
