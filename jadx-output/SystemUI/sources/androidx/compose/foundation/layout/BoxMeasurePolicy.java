package androidx.compose.foundation.layout;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BoxMeasurePolicy implements MeasurePolicy {
    private final Alignment alignment;
    public final boolean propagateMinConstraints;

    public static Unit $r8$lambda$hT6UVlCKTUVUNWQ96dR4KGI9wkw(Placeable placeable, Measurable measurable, MeasureScope measureScope, int i, int i2, BoxMeasurePolicy boxMeasurePolicy, Placeable.PlacementScope placementScope) {
        BoxKt.access$placeInBox(placementScope, placeable, measurable, measureScope.getLayoutDirection(), i, i2, boxMeasurePolicy.alignment);
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$porpClLbrtWQNiQQoqFAHP6PePU(Placeable[] placeableArr, List list, MeasureScope measureScope, Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, BoxMeasurePolicy boxMeasurePolicy, Placeable.PlacementScope placementScope) {
        int length = placeableArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            BoxKt.access$placeInBox(placementScope, placeableArr[i], (Measurable) list.get(i2), measureScope.getLayoutDirection(), ref$IntRef.element, ref$IntRef2.element, boxMeasurePolicy.alignment);
            i++;
            i2++;
        }
        return Unit.INSTANCE;
    }

    public BoxMeasurePolicy(Alignment alignment, boolean z) {
        this.alignment = alignment;
        this.propagateMinConstraints = z;
    }

    public final BoxMeasurePolicy copy(Alignment alignment, boolean z) {
        return new BoxMeasurePolicy(alignment, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxMeasurePolicy)) {
            return false;
        }
        BoxMeasurePolicy boxMeasurePolicy = (BoxMeasurePolicy) obj;
        return Intrinsics.areEqual(this.alignment, boxMeasurePolicy.alignment) && this.propagateMinConstraints == boxMeasurePolicy.propagateMinConstraints;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.propagateMinConstraints) + (this.alignment.hashCode() * 31);
    }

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
    public MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        int iM4500getMinWidthimpl;
        int iM4499getMinHeightimpl;
        Placeable placeableMo3825measureBRTryo0;
        if (list.isEmpty()) {
            return MeasureScope.layout$default(measureScope, Constraints.m4500getMinWidthimpl(j), Constraints.m4499getMinHeightimpl(j), null, new BoxMeasurePolicy$$ExternalSyntheticLambda0(), 4, null);
        }
        long j2 = this.propagateMinConstraints ? j : j & (-8589934589L);
        if (list.size() == 1) {
            Measurable measurable = list.get(0);
            int i = BoxKt.$r8$clinit;
            Object parentData = measurable.getParentData();
            BoxChildDataNode boxChildDataNode = parentData instanceof BoxChildDataNode ? (BoxChildDataNode) parentData : null;
            if (boxChildDataNode != null ? boxChildDataNode.getMatchParentSize() : false) {
                iM4500getMinWidthimpl = Constraints.m4500getMinWidthimpl(j);
                iM4499getMinHeightimpl = Constraints.m4499getMinHeightimpl(j);
                Constraints.Companion companion = Constraints.Companion;
                int iM4500getMinWidthimpl2 = Constraints.m4500getMinWidthimpl(j);
                int iM4499getMinHeightimpl2 = Constraints.m4499getMinHeightimpl(j);
                companion.getClass();
                placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(iM4500getMinWidthimpl2, iM4499getMinHeightimpl2));
            } else {
                placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(j2);
                iM4500getMinWidthimpl = Math.max(Constraints.m4500getMinWidthimpl(j), placeableMo3825measureBRTryo0.getWidth());
                iM4499getMinHeightimpl = Math.max(Constraints.m4499getMinHeightimpl(j), placeableMo3825measureBRTryo0.getHeight());
            }
            BoxMeasurePolicy$$ExternalSyntheticLambda1 boxMeasurePolicy$$ExternalSyntheticLambda1 = new BoxMeasurePolicy$$ExternalSyntheticLambda1();
            boxMeasurePolicy$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo0;
            boxMeasurePolicy$$ExternalSyntheticLambda1.f$1 = measurable;
            boxMeasurePolicy$$ExternalSyntheticLambda1.f$2 = measureScope;
            boxMeasurePolicy$$ExternalSyntheticLambda1.f$3 = iM4500getMinWidthimpl;
            boxMeasurePolicy$$ExternalSyntheticLambda1.f$4 = iM4499getMinHeightimpl;
            boxMeasurePolicy$$ExternalSyntheticLambda1.f$5 = this;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, iM4500getMinWidthimpl, iM4499getMinHeightimpl, null, boxMeasurePolicy$$ExternalSyntheticLambda1, 4, null);
        }
        Placeable[] placeableArr = new Placeable[list.size()];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = Constraints.m4500getMinWidthimpl(j);
        Ref$IntRef ref$IntRef2 = new Ref$IntRef();
        ref$IntRef2.element = Constraints.m4499getMinHeightimpl(j);
        List<? extends Measurable> list2 = list;
        int size = list2.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            Measurable measurable2 = list.get(i2);
            int i3 = BoxKt.$r8$clinit;
            Object parentData2 = measurable2.getParentData();
            BoxChildDataNode boxChildDataNode2 = parentData2 instanceof BoxChildDataNode ? (BoxChildDataNode) parentData2 : null;
            if (boxChildDataNode2 != null ? boxChildDataNode2.getMatchParentSize() : false) {
                z = true;
            } else {
                Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(j2);
                placeableArr[i2] = placeableMo3825measureBRTryo02;
                ref$IntRef.element = Math.max(ref$IntRef.element, placeableMo3825measureBRTryo02.getWidth());
                ref$IntRef2.element = Math.max(ref$IntRef2.element, placeableMo3825measureBRTryo02.getHeight());
            }
        }
        if (z) {
            int i4 = ref$IntRef.element;
            int i5 = i4 != Integer.MAX_VALUE ? i4 : 0;
            int i6 = ref$IntRef2.element;
            long jConstraints = ConstraintsKt.Constraints(i5, i4, i6 != Integer.MAX_VALUE ? i6 : 0, i6);
            int size2 = list2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                Measurable measurable3 = list.get(i7);
                int i8 = BoxKt.$r8$clinit;
                Object parentData3 = measurable3.getParentData();
                BoxChildDataNode boxChildDataNode3 = parentData3 instanceof BoxChildDataNode ? (BoxChildDataNode) parentData3 : null;
                if (boxChildDataNode3 != null ? boxChildDataNode3.getMatchParentSize() : false) {
                    placeableArr[i7] = measurable3.mo3825measureBRTryo0(jConstraints);
                }
            }
        }
        int i9 = ref$IntRef.element;
        int i10 = ref$IntRef2.element;
        BoxMeasurePolicy$$ExternalSyntheticLambda2 boxMeasurePolicy$$ExternalSyntheticLambda2 = new BoxMeasurePolicy$$ExternalSyntheticLambda2();
        boxMeasurePolicy$$ExternalSyntheticLambda2.f$0 = placeableArr;
        boxMeasurePolicy$$ExternalSyntheticLambda2.f$1 = list;
        boxMeasurePolicy$$ExternalSyntheticLambda2.f$2 = measureScope;
        boxMeasurePolicy$$ExternalSyntheticLambda2.f$3 = ref$IntRef;
        boxMeasurePolicy$$ExternalSyntheticLambda2.f$4 = ref$IntRef2;
        boxMeasurePolicy$$ExternalSyntheticLambda2.f$5 = this;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i9, i10, null, boxMeasurePolicy$$ExternalSyntheticLambda2, 4, null);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb.append(this.alignment);
        sb.append(", propagateMinConstraints=");
        return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.propagateMinConstraints, ')');
    }
}
