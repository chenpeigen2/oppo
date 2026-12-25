package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SkipToLookaheadSizeNode extends Modifier.Node implements LayoutModifierNode {
    private Constraints lookaheadConstraints;
    public long lookaheadSize;

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || IntSize.m4575equalsimpl0(this.lookaheadSize, -9223372034707292160L)) ? intrinsicMeasurable.maxIntrinsicHeight(i) : (int) (this.lookaheadSize & 4294967295L);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || IntSize.m4575equalsimpl0(this.lookaheadSize, -9223372034707292160L)) ? intrinsicMeasurable.maxIntrinsicWidth(i) : (int) (this.lookaheadSize >> 32);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        if (measureScope.isLookingAhead()) {
            this.lookaheadConstraints = Constraints.m4489boximpl(j);
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j);
            this.lookaheadSize = (placeableMo3825measureBRTryo0.getHeight() & 4294967295L) | (placeableMo3825measureBRTryo0.getWidth() << 32);
            int width = placeableMo3825measureBRTryo0.getWidth();
            int height = placeableMo3825measureBRTryo0.getHeight();
            SkipToLookaheadSizeNode$$ExternalSyntheticLambda0 skipToLookaheadSizeNode$$ExternalSyntheticLambda0 = new SkipToLookaheadSizeNode$$ExternalSyntheticLambda0(0);
            skipToLookaheadSizeNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, width, height, null, skipToLookaheadSizeNode$$ExternalSyntheticLambda0, 4, null);
        }
        Constraints constraints = this.lookaheadConstraints;
        if (constraints == null || IntSize.m4575equalsimpl0(this.lookaheadSize, -9223372034707292160L)) {
            Path$$ExternalSyntheticBUOutline0.m$1("skipToLookaheadSize() must be used in a LookaheadScope");
            return null;
        }
        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(constraints.value);
        long j2 = this.lookaheadSize;
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        SkipToLookaheadSizeNode$$ExternalSyntheticLambda0 skipToLookaheadSizeNode$$ExternalSyntheticLambda02 = new SkipToLookaheadSizeNode$$ExternalSyntheticLambda0(1);
        skipToLookaheadSizeNode$$ExternalSyntheticLambda02.f$0 = placeableMo3825measureBRTryo02;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, skipToLookaheadSizeNode$$ExternalSyntheticLambda02, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || IntSize.m4575equalsimpl0(this.lookaheadSize, -9223372034707292160L)) ? intrinsicMeasurable.minIntrinsicHeight(i) : (int) (this.lookaheadSize & 4294967295L);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return (intrinsicMeasureScope.isLookingAhead() || IntSize.m4575equalsimpl0(this.lookaheadSize, -9223372034707292160L)) ? intrinsicMeasurable.minIntrinsicWidth(i) : (int) (this.lookaheadSize >> 32);
    }
}
