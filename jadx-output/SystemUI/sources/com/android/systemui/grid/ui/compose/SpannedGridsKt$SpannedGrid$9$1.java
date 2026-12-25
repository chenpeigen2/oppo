package com.android.systemui.grid.ui.compose;

import androidx.collection.IntIntPair;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.IntIterator;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SpannedGridsKt$SpannedGrid$9$1 implements MeasurePolicy {
    public /* synthetic */ Arrangement.HorizontalOrVertical $crossAxisArrangement;
    public /* synthetic */ float $crossAxisSpacing;
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ float $mainAxisSpacing;
    public /* synthetic */ IntIntPair[] $positions;
    public /* synthetic */ int $primarySpaces;
    public /* synthetic */ SpannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1 $slotPositionsAndSizesCache;
    public /* synthetic */ List $spans;
    public /* synthetic */ int $totalMainAxisGroups;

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
        int i;
        IntIntPair[] intIntPairArr = this.$positions;
        int i2 = this.$totalMainAxisGroups;
        int i3 = this.$primarySpaces;
        boolean z = this.$isVertical;
        SpannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1 spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1 = this.$slotPositionsAndSizesCache;
        if (list.size() != this.$spans.size()) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        int iM4498getMaxWidthimpl = z ? Constraints.m4498getMaxWidthimpl(j) : Constraints.m4497getMaxHeightimpl(j);
        if (iM4498getMaxWidthimpl == Integer.MAX_VALUE) {
            Path$$ExternalSyntheticBUOutline0.m$1("Width must be constrained");
            return null;
        }
        if (spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.getSizes().length != i3) {
            spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.setSizes(new int[i3]);
            spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.setPositions(new int[i3]);
        }
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(this.$crossAxisSpacing);
        int[] sizes = spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.getSizes();
        if (sizes.length != i3) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        int i4 = iM4498getMaxWidthimpl - ((i3 - 1) * iMo233roundToPx0680j_4);
        int i5 = i4 / i3;
        int i6 = i4 % i3;
        IntIterator it = ArraysKt___ArraysKt.getIndices(sizes).iterator();
        while (it.hasNext()) {
            int iNextInt = it.nextInt();
            sizes[iNextInt] = (iNextInt < i6 ? 1 : 0) + i5;
        }
        int[] sizes2 = spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.getSizes();
        this.$crossAxisArrangement.arrange(measureScope, iM4498getMaxWidthimpl, spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.getSizes(), LayoutDirection.Ltr, spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.getPositions());
        int[] positions = spannedGridsKt$SpannedGrid$slotPositionsAndSizesCache$1$1.getPositions();
        int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(this.$mainAxisSpacing);
        int i7 = (i2 - 1) * iMo233roundToPx0680j_42;
        int iM4497getMaxHeightimpl = z ? Constraints.m4497getMaxHeightimpl(j) : Constraints.m4498getMaxWidthimpl(j);
        int iMax = iM4497getMaxHeightimpl != Integer.MAX_VALUE ? Math.max(0, (iM4497getMaxHeightimpl - i7) / i2) : Integer.MAX_VALUE;
        List list2 = this.$spans;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < size) {
            Measurable measurable = (Measurable) list.get(i8);
            int iIntValue = ((Number) list2.get(i8)).intValue();
            List list3 = list2;
            int i11 = iM4498getMaxWidthimpl;
            long j2 = intIntPairArr[i8].packedValue;
            int i12 = (int) (j2 & 4294967295L);
            if (iIntValue == 1) {
                i = sizes2[i12];
            } else {
                int i13 = (iIntValue + i12) - 1;
                i = (positions[i13] + sizes2[i13]) - positions[i12];
            }
            if (i < 0) {
                i = 0;
            }
            Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(z ? ConstraintsKt.Constraints$default(i, i, 0, iMax, 4) : ConstraintsKt.Constraints$default(0, iMax, i, i, 1));
            int height = z ? placeableMo3825measureBRTryo0.getHeight() : placeableMo3825measureBRTryo0.getWidth();
            int i14 = (int) (j2 >> 32);
            int i15 = i10;
            if (i14 != i15) {
                i7 += i9;
                i10 = i14;
            } else {
                height = Math.max(i9, height);
                i10 = i15;
            }
            i9 = height;
            arrayList.add(placeableMo3825measureBRTryo0);
            i8++;
            list2 = list3;
            iM4498getMaxWidthimpl = i11;
        }
        int i16 = iM4498getMaxWidthimpl;
        int i17 = i7 + i9;
        int i18 = z ? i17 : i16;
        if (z) {
            i17 = i16;
        }
        SpannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0 spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0 = new SpannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0();
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$0 = arrayList;
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$1 = intIntPairArr;
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$2 = z;
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$3 = iMo233roundToPx0680j_42;
        spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0.f$4 = positions;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i17, i18, null, spannedGridsKt$SpannedGrid$9$1$$ExternalSyntheticLambda0, 4, null);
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
