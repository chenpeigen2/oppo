package androidx.compose.foundation.layout;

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
/* loaded from: classes.dex */
public final class SizeNode extends Modifier.Node implements LayoutModifierNode {
    public boolean enforceIncoming;
    public float maxHeight;
    public float maxWidth;
    public float minHeight;
    public float minWidth;

    public final boolean getEnforceIncoming() {
        return this.enforceIncoming;
    }

    /* renamed from: getMaxHeight-D9Ej5fM, reason: not valid java name */
    public final float m512getMaxHeightD9Ej5fM() {
        return this.maxHeight;
    }

    /* renamed from: getMaxWidth-D9Ej5fM, reason: not valid java name */
    public final float m513getMaxWidthD9Ej5fM() {
        return this.maxWidth;
    }

    /* renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m514getMinHeightD9Ej5fM() {
        return this.minHeight;
    }

    /* renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m515getMinWidthD9Ej5fM() {
        return this.minWidth;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* renamed from: getTargetConstraints-OenEA2s$1, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m516getTargetConstraintsOenEA2s$1(androidx.compose.ui.layout.IntrinsicMeasureScope r7) {
        /*
            r6 = this;
            float r0 = r6.maxWidth
            boolean r0 = java.lang.Float.isNaN(r0)
            r1 = 2147483647(0x7fffffff, float:NaN)
            r2 = 0
            if (r0 != 0) goto L16
            float r0 = r6.maxWidth
            int r0 = r7.mo233roundToPx0680j_4(r0)
            if (r0 >= 0) goto L17
            r0 = r2
            goto L17
        L16:
            r0 = r1
        L17:
            float r3 = r6.maxHeight
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L29
            float r3 = r6.maxHeight
            int r3 = r7.mo233roundToPx0680j_4(r3)
            if (r3 >= 0) goto L2a
            r3 = r2
            goto L2a
        L29:
            r3 = r1
        L2a:
            float r4 = r6.minWidth
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 != 0) goto L41
            float r4 = r6.minWidth
            int r4 = r7.mo233roundToPx0680j_4(r4)
            if (r4 >= 0) goto L3b
            r4 = r2
        L3b:
            if (r4 <= r0) goto L3e
            r4 = r0
        L3e:
            if (r4 == r1) goto L41
            goto L42
        L41:
            r4 = r2
        L42:
            float r5 = r6.minHeight
            boolean r5 = java.lang.Float.isNaN(r5)
            if (r5 != 0) goto L59
            float r6 = r6.minHeight
            int r6 = r7.mo233roundToPx0680j_4(r6)
            if (r6 >= 0) goto L53
            r6 = r2
        L53:
            if (r6 <= r3) goto L56
            r6 = r3
        L56:
            if (r6 == r1) goto L59
            r2 = r6
        L59:
            long r6 = androidx.compose.ui.unit.ConstraintsKt.Constraints(r4, r0, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.SizeNode.m516getTargetConstraintsOenEA2s$1(androidx.compose.ui.layout.IntrinsicMeasureScope):long");
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM516getTargetConstraintsOenEA2s$1 = m516getTargetConstraintsOenEA2s$1(intrinsicMeasureScope);
        if (Constraints.m4495getHasFixedHeightimpl(jM516getTargetConstraintsOenEA2s$1)) {
            return Constraints.m4497getMaxHeightimpl(jM516getTargetConstraintsOenEA2s$1);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m4509constrainWidthK40F9xA(i, jM516getTargetConstraintsOenEA2s$1);
        }
        return ConstraintsKt.m4508constrainHeightK40F9xA(intrinsicMeasurable.maxIntrinsicHeight(i), jM516getTargetConstraintsOenEA2s$1);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM516getTargetConstraintsOenEA2s$1 = m516getTargetConstraintsOenEA2s$1(intrinsicMeasureScope);
        if (Constraints.m4496getHasFixedWidthimpl(jM516getTargetConstraintsOenEA2s$1)) {
            return Constraints.m4498getMaxWidthimpl(jM516getTargetConstraintsOenEA2s$1);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m4508constrainHeightK40F9xA(i, jM516getTargetConstraintsOenEA2s$1);
        }
        return ConstraintsKt.m4509constrainWidthK40F9xA(intrinsicMeasurable.maxIntrinsicWidth(i), jM516getTargetConstraintsOenEA2s$1);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        int iM4500getMinWidthimpl;
        int iM4498getMaxWidthimpl;
        int iM4499getMinHeightimpl;
        int iM4497getMaxHeightimpl;
        long jConstraints;
        long jM516getTargetConstraintsOenEA2s$1 = m516getTargetConstraintsOenEA2s$1(measureScope);
        if (this.enforceIncoming) {
            jConstraints = ConstraintsKt.m4507constrainN9IONVI(j, jM516getTargetConstraintsOenEA2s$1);
        } else {
            if (Float.isNaN(this.minWidth)) {
                iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
                int iM4498getMaxWidthimpl2 = Constraints.m4498getMaxWidthimpl(jM516getTargetConstraintsOenEA2s$1);
                if (iM4500getMinWidthimpl > iM4498getMaxWidthimpl2) {
                    iM4500getMinWidthimpl = iM4498getMaxWidthimpl2;
                }
            } else {
                iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(jM516getTargetConstraintsOenEA2s$1);
            }
            if (Float.isNaN(this.maxWidth)) {
                iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
                int iM4500getMinWidthimpl2 = Constraints.m4500getMinWidthimpl(jM516getTargetConstraintsOenEA2s$1);
                if (iM4498getMaxWidthimpl < iM4500getMinWidthimpl2) {
                    iM4498getMaxWidthimpl = iM4500getMinWidthimpl2;
                }
            } else {
                iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(jM516getTargetConstraintsOenEA2s$1);
            }
            if (Float.isNaN(this.minHeight)) {
                iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
                int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(jM516getTargetConstraintsOenEA2s$1);
                if (iM4499getMinHeightimpl > iM4497getMaxHeightimpl2) {
                    iM4499getMinHeightimpl = iM4497getMaxHeightimpl2;
                }
            } else {
                iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(jM516getTargetConstraintsOenEA2s$1);
            }
            if (Float.isNaN(this.maxHeight)) {
                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
                int iM4499getMinHeightimpl2 = Constraints.m4499getMinHeightimpl(jM516getTargetConstraintsOenEA2s$1);
                if (iM4497getMaxHeightimpl < iM4499getMinHeightimpl2) {
                    iM4497getMaxHeightimpl = iM4499getMinHeightimpl2;
                }
            } else {
                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(jM516getTargetConstraintsOenEA2s$1);
            }
            jConstraints = ConstraintsKt.Constraints(iM4500getMinWidthimpl, iM4498getMaxWidthimpl, iM4499getMinHeightimpl, iM4497getMaxHeightimpl);
        }
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(jConstraints);
        int width = placeableMo3825measureBRTryo0.getWidth();
        int height = placeableMo3825measureBRTryo0.getHeight();
        SizeNode$$ExternalSyntheticLambda0 sizeNode$$ExternalSyntheticLambda0 = new SizeNode$$ExternalSyntheticLambda0();
        sizeNode$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, sizeNode$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM516getTargetConstraintsOenEA2s$1 = m516getTargetConstraintsOenEA2s$1(intrinsicMeasureScope);
        if (Constraints.m4495getHasFixedHeightimpl(jM516getTargetConstraintsOenEA2s$1)) {
            return Constraints.m4497getMaxHeightimpl(jM516getTargetConstraintsOenEA2s$1);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m4509constrainWidthK40F9xA(i, jM516getTargetConstraintsOenEA2s$1);
        }
        return ConstraintsKt.m4508constrainHeightK40F9xA(intrinsicMeasurable.minIntrinsicHeight(i), jM516getTargetConstraintsOenEA2s$1);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        long jM516getTargetConstraintsOenEA2s$1 = m516getTargetConstraintsOenEA2s$1(intrinsicMeasureScope);
        if (Constraints.m4496getHasFixedWidthimpl(jM516getTargetConstraintsOenEA2s$1)) {
            return Constraints.m4498getMaxWidthimpl(jM516getTargetConstraintsOenEA2s$1);
        }
        if (!this.enforceIncoming) {
            i = ConstraintsKt.m4508constrainHeightK40F9xA(i, jM516getTargetConstraintsOenEA2s$1);
        }
        return ConstraintsKt.m4509constrainWidthK40F9xA(intrinsicMeasurable.minIntrinsicWidth(i), jM516getTargetConstraintsOenEA2s$1);
    }

    public final void setEnforceIncoming(boolean z) {
        this.enforceIncoming = z;
    }

    /* renamed from: setMaxHeight-0680j_4, reason: not valid java name */
    public final void m517setMaxHeight0680j_4(float f) {
        this.maxHeight = f;
    }

    /* renamed from: setMaxWidth-0680j_4, reason: not valid java name */
    public final void m518setMaxWidth0680j_4(float f) {
        this.maxWidth = f;
    }

    /* renamed from: setMinHeight-0680j_4, reason: not valid java name */
    public final void m519setMinHeight0680j_4(float f) {
        this.minHeight = f;
    }

    /* renamed from: setMinWidth-0680j_4, reason: not valid java name */
    public final void m520setMinWidth0680j_4(float f) {
        this.minWidth = f;
    }
}
