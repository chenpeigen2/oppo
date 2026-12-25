package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    public float aspectRatio;
    public boolean matchHeightConstraintsFirst;

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.aspectRatio) : intrinsicMeasurable.maxIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.aspectRatio) : intrinsicMeasurable.maxIntrinsicWidth(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.compose.ui.layout.MeasureResult mo50measure3p2s80s(androidx.compose.ui.layout.MeasureScope r8, androidx.compose.ui.layout.Measurable r9, long r10) {
        /*
            Method dump skipped, instructions count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.AspectRatioNode.mo50measure3p2s80s(androidx.compose.ui.layout.MeasureScope, androidx.compose.ui.layout.Measurable, long):androidx.compose.ui.layout.MeasureResult");
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i / this.aspectRatio) : intrinsicMeasurable.minIntrinsicHeight(i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return i != Integer.MAX_VALUE ? Math.round(i * this.aspectRatio) : intrinsicMeasurable.minIntrinsicWidth(i);
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }

    /* renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    public final long m394tryMaxHeightJN0ABg(long j, boolean z) {
        int iRound;
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
        return (iM4497getMaxHeightimpl == Integer.MAX_VALUE || (iRound = Math.round(((float) iM4497getMaxHeightimpl) * this.aspectRatio)) <= 0 || (z && !AspectRatioKt.m393isSatisfiedByNN6EwU(iRound, iM4497getMaxHeightimpl, j))) ? IntSize.Companion.m4577getZeroYbymL2g() : (iRound << 32) | (iM4497getMaxHeightimpl & 4294967295L);
    }

    /* renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    public final long m395tryMaxWidthJN0ABg(long j, boolean z) {
        int iRound;
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        return (iM4498getMaxWidthimpl == Integer.MAX_VALUE || (iRound = Math.round(((float) iM4498getMaxWidthimpl) / this.aspectRatio)) <= 0 || (z && !AspectRatioKt.m393isSatisfiedByNN6EwU(iM4498getMaxWidthimpl, iRound, j))) ? IntSize.Companion.m4577getZeroYbymL2g() : (iM4498getMaxWidthimpl << 32) | (iRound & 4294967295L);
    }

    /* renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    public final long m396tryMinHeightJN0ABg(long j, boolean z) {
        int iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
        int iRound = Math.round(iM4499getMinHeightimpl * this.aspectRatio);
        return (iRound <= 0 || (z && !AspectRatioKt.m393isSatisfiedByNN6EwU(iRound, iM4499getMinHeightimpl, j))) ? IntSize.Companion.m4577getZeroYbymL2g() : (iRound << 32) | (iM4499getMinHeightimpl & 4294967295L);
    }

    /* renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    public final long m397tryMinWidthJN0ABg(long j, boolean z) {
        int iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
        int iRound = Math.round(iM4500getMinWidthimpl / this.aspectRatio);
        return (iRound <= 0 || (z && !AspectRatioKt.m393isSatisfiedByNN6EwU(iM4500getMinWidthimpl, iRound, j))) ? IntSize.Companion.m4577getZeroYbymL2g() : (iM4500getMinWidthimpl << 32) | (iRound & 4294967295L);
    }
}
