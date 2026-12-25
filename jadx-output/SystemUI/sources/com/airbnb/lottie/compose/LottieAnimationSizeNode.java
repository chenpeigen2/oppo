package com.airbnb.lottie.compose;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LottieAnimationSizeNode extends Modifier.Node implements LayoutModifierNode {
    public int height;
    public int width;

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long jConstraints;
        long jM4506constrain4WqzIAM = ConstraintsKt.m4506constrain4WqzIAM(j, (this.width << 32) | (this.height & 4294967295L));
        if (Constraints.m4497getMaxHeightimpl(j) == Integer.MAX_VALUE && Constraints.m4498getMaxWidthimpl(j) != Integer.MAX_VALUE) {
            int i = (int) (jM4506constrain4WqzIAM >> 32);
            int i2 = this.height;
            int i3 = this.width;
            jConstraints = ConstraintsKt.Constraints(i, i, (i * i2) / i3, (i2 * i) / i3);
        } else if (Constraints.m4498getMaxWidthimpl(j) != Integer.MAX_VALUE || Constraints.m4497getMaxHeightimpl(j) == Integer.MAX_VALUE) {
            int i4 = (int) (jM4506constrain4WqzIAM >> 32);
            int i5 = (int) (jM4506constrain4WqzIAM & 4294967295L);
            jConstraints = ConstraintsKt.Constraints(i4, i4, i5, i5);
        } else {
            int i6 = (int) (jM4506constrain4WqzIAM & 4294967295L);
            int i7 = this.width;
            int i8 = this.height;
            jConstraints = ConstraintsKt.Constraints((i6 * i7) / i8, (i7 * i6) / i8, i6, i6);
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(jConstraints);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        LottieAnimationSizeNode$$ExternalSyntheticLambda0 lottieAnimationSizeNode$$ExternalSyntheticLambda0 = new LottieAnimationSizeNode$$ExternalSyntheticLambda0();
        lottieAnimationSizeNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, lottieAnimationSizeNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
