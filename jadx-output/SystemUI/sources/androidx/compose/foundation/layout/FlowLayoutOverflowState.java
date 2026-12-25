package androidx.compose.foundation.layout;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.collection.IntIntPair;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FlowLayoutOverflow;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class FlowLayoutOverflowState {
    private Measurable collapseMeasurable;
    private Placeable collapsePlaceable;
    private IntIntPair collapseSize;
    private Function2 getOverflowMeasurable;
    public int itemCount;
    public final int minCrossAxisSizeToShowCollapse;
    public final int minLinesToShowCollapse;
    private Measurable seeMoreMeasurable;
    private Placeable seeMorePlaceable;
    private IntIntPair seeMoreSize;
    private final FlowLayoutOverflow.OverflowType type;
    private final String shownItemLazyErrorMessage = "Accessing shownItemCount before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.";
    public int itemShown = -1;

    /* renamed from: $r8$lambda$-m2ROQiu9rBBdn8cJzD4xOgaBic, reason: not valid java name */
    public static Unit m412$r8$lambda$m2ROQiu9rBBdn8cJzD4xOgaBic(FlowLayoutOverflowState flowLayoutOverflowState, FlowLineMeasurePolicy flowLineMeasurePolicy, Placeable placeable) {
        int iMainAxisSize;
        int iCrossAxisSize;
        if (placeable != null) {
            FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) flowLineMeasurePolicy;
            iMainAxisSize = flowMeasurePolicy.mainAxisSize(placeable);
            iCrossAxisSize = flowMeasurePolicy.crossAxisSize(placeable);
        } else {
            iMainAxisSize = 0;
            iCrossAxisSize = 0;
        }
        flowLayoutOverflowState.collapseSize = IntIntPair.m27boximpl(IntIntPair.m28constructorimpl(iMainAxisSize, iCrossAxisSize));
        flowLayoutOverflowState.collapsePlaceable = placeable;
        return Unit.INSTANCE;
    }

    /* renamed from: $r8$lambda$VUtDCuPB218Uj3oOp5nD-CrJgyk, reason: not valid java name */
    public static Unit m413$r8$lambda$VUtDCuPB218Uj3oOp5nDCrJgyk(FlowLayoutOverflowState flowLayoutOverflowState, FlowLineMeasurePolicy flowLineMeasurePolicy, Placeable placeable) {
        int iMainAxisSize;
        int iCrossAxisSize;
        if (placeable != null) {
            FlowMeasurePolicy flowMeasurePolicy = (FlowMeasurePolicy) flowLineMeasurePolicy;
            iMainAxisSize = flowMeasurePolicy.mainAxisSize(placeable);
            iCrossAxisSize = flowMeasurePolicy.crossAxisSize(placeable);
        } else {
            iMainAxisSize = 0;
            iCrossAxisSize = 0;
        }
        flowLayoutOverflowState.seeMoreSize = IntIntPair.m27boximpl(IntIntPair.m28constructorimpl(iMainAxisSize, iCrossAxisSize));
        flowLayoutOverflowState.seeMorePlaceable = placeable;
        return Unit.INSTANCE;
    }

    public FlowLayoutOverflowState(FlowLayoutOverflow.OverflowType overflowType, int i, int i2) {
        this.type = overflowType;
        this.minLinesToShowCollapse = i;
        this.minCrossAxisSizeToShowCollapse = i2;
    }

    public final FlowLayoutOverflow.OverflowType component1$foundation_layout() {
        return this.type;
    }

    public final FlowLayoutOverflowState copy(FlowLayoutOverflow.OverflowType overflowType, int i, int i2) {
        return new FlowLayoutOverflowState(overflowType, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a A[PHI: r5 r6
  0x003a: PHI (r5v10 androidx.compose.ui.layout.Measurable) = (r5v4 androidx.compose.ui.layout.Measurable), (r5v14 androidx.compose.ui.layout.Measurable) binds: [B:34:0x0063, B:20:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x003a: PHI (r6v3 androidx.collection.IntIntPair) = (r6v1 androidx.collection.IntIntPair), (r6v5 androidx.collection.IntIntPair) binds: [B:34:0x0063, B:20:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapEllipsisInfo ellipsisInfo$foundation_layout(boolean r5, int r6, int r7) {
        /*
            r4 = this;
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r0 = r4.type
            int r0 = r0.ordinal()
            r1 = 0
            if (r0 == 0) goto L75
            r2 = 1
            if (r0 == r2) goto L75
            r3 = 2
            if (r0 == r3) goto L17
            r3 = 3
            if (r0 != r3) goto L13
            goto L17
        L13:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r1
        L17:
            if (r5 == 0) goto L3c
            kotlin.jvm.functions.Function2 r5 = r4.getOverflowMeasurable
            if (r5 == 0) goto L2f
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            int r7 = r4.getShownItemCount$foundation_layout()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r5 = r5.invoke(r6, r7)
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            if (r5 != 0) goto L31
        L2f:
            androidx.compose.ui.layout.Measurable r5 = r4.seeMoreMeasurable
        L31:
            androidx.collection.IntIntPair r6 = r4.seeMoreSize
            kotlin.jvm.functions.Function2 r7 = r4.getOverflowMeasurable
            if (r7 != 0) goto L3a
            androidx.compose.ui.layout.Placeable r4 = r4.seeMorePlaceable
            goto L67
        L3a:
            r4 = r1
            goto L67
        L3c:
            int r5 = r4.minLinesToShowCollapse
            int r5 = r5 - r2
            if (r6 < r5) goto L5e
            int r5 = r4.minCrossAxisSizeToShowCollapse
            if (r7 < r5) goto L5e
            kotlin.jvm.functions.Function2 r5 = r4.getOverflowMeasurable
            if (r5 == 0) goto L5b
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            int r7 = r4.getShownItemCount$foundation_layout()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Object r5 = r5.invoke(r6, r7)
            androidx.compose.ui.layout.Measurable r5 = (androidx.compose.ui.layout.Measurable) r5
            if (r5 != 0) goto L5f
        L5b:
            androidx.compose.ui.layout.Measurable r5 = r4.collapseMeasurable
            goto L5f
        L5e:
            r5 = r1
        L5f:
            androidx.collection.IntIntPair r6 = r4.collapseSize
            kotlin.jvm.functions.Function2 r7 = r4.getOverflowMeasurable
            if (r7 != 0) goto L3a
            androidx.compose.ui.layout.Placeable r4 = r4.collapsePlaceable
        L67:
            if (r5 != 0) goto L6a
            goto L75
        L6a:
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo r7 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo
            r6.getClass()
            long r0 = r6.packedValue
            r7.<init>(r5, r4, r0)
            return r7
        L75:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutOverflowState.ellipsisInfo$foundation_layout(boolean, int, int):androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo");
    }

    /* renamed from: ellipsisSize-F35zm-w$foundation_layout, reason: not valid java name */
    public final IntIntPair m414ellipsisSizeF35zmw$foundation_layout(boolean z, int i, int i2) {
        int iOrdinal = this.type.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                if (z) {
                    return this.seeMoreSize;
                }
                if (i + 1 < this.minLinesToShowCollapse || i2 < this.minCrossAxisSizeToShowCollapse) {
                    return null;
                }
                return this.collapseSize;
            }
            if (z) {
                return this.seeMoreSize;
            }
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlowLayoutOverflowState)) {
            return false;
        }
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) obj;
        return this.type == flowLayoutOverflowState.type && this.minLinesToShowCollapse == flowLayoutOverflowState.minLinesToShowCollapse && this.minCrossAxisSizeToShowCollapse == flowLayoutOverflowState.minCrossAxisSizeToShowCollapse;
    }

    public final int getItemCount$foundation_layout() {
        return this.itemCount;
    }

    public final int getItemShown$foundation_layout() {
        return this.itemShown;
    }

    public final int getMinCrossAxisSizeToShowCollapse$foundation_layout() {
        return this.minCrossAxisSizeToShowCollapse;
    }

    public final int getMinLinesToShowCollapse$foundation_layout() {
        return this.minLinesToShowCollapse;
    }

    public final int getShownItemCount$foundation_layout() {
        int i = this.itemShown;
        if (i != -1) {
            return i;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(this.shownItemLazyErrorMessage);
        return 0;
    }

    public final String getShownItemLazyErrorMessage$foundation_layout() {
        return this.shownItemLazyErrorMessage;
    }

    public final FlowLayoutOverflow.OverflowType getType$foundation_layout() {
        return this.type;
    }

    public final int hashCode() {
        return Integer.hashCode(this.minCrossAxisSizeToShowCollapse) + MonoSpline$$ExternalSyntheticOutline0.m(this.minLinesToShowCollapse, this.type.hashCode() * 31, 31);
    }

    public final void setItemCount$foundation_layout(int i) {
        this.itemCount = i;
    }

    public final void setItemShown$foundation_layout(int i) {
        this.itemShown = i;
    }

    /* renamed from: setOverflowMeasurables--hBUhpc$foundation_layout, reason: not valid java name */
    public final void m416setOverflowMeasurableshBUhpc$foundation_layout(IntrinsicMeasurable intrinsicMeasurable, IntrinsicMeasurable intrinsicMeasurable2, boolean z, long j) {
        long jM444constructorimpl = OrientationIndependentConstraints.m444constructorimpl(j, z ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical);
        if (intrinsicMeasurable != null) {
            int iMainAxisMin = FlowLayoutKt.mainAxisMin(intrinsicMeasurable, z, Constraints.m4497getMaxHeightimpl(jM444constructorimpl));
            this.seeMoreSize = IntIntPair.m27boximpl(IntIntPair.m28constructorimpl(iMainAxisMin, FlowLayoutKt.crossAxisMin(intrinsicMeasurable, z, iMainAxisMin)));
            this.seeMoreMeasurable = intrinsicMeasurable instanceof Measurable ? (Measurable) intrinsicMeasurable : null;
            this.seeMorePlaceable = null;
        }
        if (intrinsicMeasurable2 != null) {
            int iMainAxisMin2 = FlowLayoutKt.mainAxisMin(intrinsicMeasurable2, z, Constraints.m4497getMaxHeightimpl(jM444constructorimpl));
            this.collapseSize = IntIntPair.m27boximpl(IntIntPair.m28constructorimpl(iMainAxisMin2, FlowLayoutKt.crossAxisMin(intrinsicMeasurable2, z, iMainAxisMin2)));
            this.collapseMeasurable = intrinsicMeasurable2 instanceof Measurable ? (Measurable) intrinsicMeasurable2 : null;
            this.collapsePlaceable = null;
        }
    }

    /* renamed from: setOverflowMeasurables-VKLhPVY$foundation_layout, reason: not valid java name */
    public final void m417setOverflowMeasurablesVKLhPVY$foundation_layout(FlowLineMeasurePolicy flowLineMeasurePolicy, long j, Function2 function2) {
        this.itemShown = 0;
        this.getOverflowMeasurable = function2;
        m415setOverflowMeasurableshBUhpc$foundation_layout(flowLineMeasurePolicy, (Measurable) function2.invoke(Boolean.TRUE, 0), (Measurable) function2.invoke(Boolean.FALSE, 0), j);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FlowLayoutOverflowState(type=");
        sb.append(this.type);
        sb.append(", minLinesToShowCollapse=");
        sb.append(this.minLinesToShowCollapse);
        sb.append(", minCrossAxisSizeToShowCollapse=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.minCrossAxisSizeToShowCollapse, ')');
    }

    /* renamed from: setOverflowMeasurables--hBUhpc$foundation_layout, reason: not valid java name */
    public final void m415setOverflowMeasurableshBUhpc$foundation_layout(FlowLineMeasurePolicy flowLineMeasurePolicy, Measurable measurable, Measurable measurable2, long j) {
        LayoutOrientation layoutOrientation = ((FlowMeasurePolicy) flowLineMeasurePolicy).isHorizontal ? LayoutOrientation.Horizontal : LayoutOrientation.Vertical;
        long jM444constructorimpl = OrientationIndependentConstraints.m444constructorimpl(j, layoutOrientation);
        long jM448toBoxConstraintsOenEA2s = OrientationIndependentConstraints.m448toBoxConstraintsOenEA2s(ConstraintsKt.Constraints(0, Constraints.m4498getMaxWidthimpl(jM444constructorimpl), (14 & 4) != 0 ? Constraints.m4499getMinHeightimpl(jM444constructorimpl) : 0, Constraints.m4497getMaxHeightimpl(jM444constructorimpl)), layoutOrientation);
        if (measurable != null) {
            FlowLayoutOverflowState$$ExternalSyntheticLambda0 flowLayoutOverflowState$$ExternalSyntheticLambda0 = new FlowLayoutOverflowState$$ExternalSyntheticLambda0(0);
            flowLayoutOverflowState$$ExternalSyntheticLambda0.f$0 = this;
            flowLayoutOverflowState$$ExternalSyntheticLambda0.f$1 = flowLineMeasurePolicy;
            VarHandle.storeStoreFence();
            FlowLayoutKt.m410measureAndCacherqJ1uqs(measurable, flowLineMeasurePolicy, jM448toBoxConstraintsOenEA2s, flowLayoutOverflowState$$ExternalSyntheticLambda0);
            this.seeMoreMeasurable = measurable;
        }
        if (measurable2 != null) {
            FlowLayoutOverflowState$$ExternalSyntheticLambda0 flowLayoutOverflowState$$ExternalSyntheticLambda02 = new FlowLayoutOverflowState$$ExternalSyntheticLambda0(1);
            flowLayoutOverflowState$$ExternalSyntheticLambda02.f$0 = this;
            flowLayoutOverflowState$$ExternalSyntheticLambda02.f$1 = flowLineMeasurePolicy;
            VarHandle.storeStoreFence();
            FlowLayoutKt.m410measureAndCacherqJ1uqs(measurable2, flowLineMeasurePolicy, jM448toBoxConstraintsOenEA2s, flowLayoutOverflowState$$ExternalSyntheticLambda02);
            this.collapseMeasurable = measurable2;
        }
    }
}
