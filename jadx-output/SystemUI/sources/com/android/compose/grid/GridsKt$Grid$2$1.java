package com.android.compose.grid;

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
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class GridsKt$Grid$2$1 implements MeasurePolicy {
    public /* synthetic */ float $horizontalSpacing;
    public /* synthetic */ boolean $isVertical;
    public /* synthetic */ boolean $placeRelative;
    public /* synthetic */ int $primarySpaces;
    public /* synthetic */ GridsKt$Grid$sizeCache$1$1 $sizeCache;
    public /* synthetic */ float $verticalSpacing;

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
        int iCeil;
        int i;
        int i2;
        int i3;
        List list2 = list;
        float f = this.$verticalSpacing;
        float f2 = this.$horizontalSpacing;
        GridsKt$Grid$sizeCache$1$1 gridsKt$Grid$sizeCache$1$1 = this.$sizeCache;
        int size = list2.size();
        boolean z = this.$isVertical;
        int iCeil2 = this.$primarySpaces;
        if (z) {
            iCeil = iCeil2;
            iCeil2 = (int) Math.ceil(size / iCeil2);
        } else {
            iCeil = (int) Math.ceil(size / iCeil2);
        }
        if (gridsKt$Grid$sizeCache$1$1.getRowHeights().length != iCeil2) {
            int[] iArr = new int[iCeil2];
            for (int i4 = 0; i4 < iCeil2; i4++) {
                iArr[i4] = 0;
            }
            gridsKt$Grid$sizeCache$1$1.setRowHeights(iArr);
        } else {
            for (int i5 = 0; i5 < iCeil2; i5++) {
                gridsKt$Grid$sizeCache$1$1.getRowHeights()[i5] = 0;
            }
        }
        if (gridsKt$Grid$sizeCache$1$1.getColumnWidths().length != iCeil) {
            int[] iArr2 = new int[iCeil];
            for (int i6 = 0; i6 < iCeil; i6++) {
                iArr2[i6] = 0;
            }
            gridsKt$Grid$sizeCache$1$1.setColumnWidths(iArr2);
        } else {
            for (int i7 = 0; i7 < iCeil; i7++) {
                gridsKt$Grid$sizeCache$1$1.getColumnWidths()[i7] = 0;
            }
        }
        int iRoundToInt = MathKt.roundToInt(measureScope.mo239toPx0680j_4(f2) * (iCeil - 1));
        int iRoundToInt2 = MathKt.roundToInt(measureScope.mo239toPx0680j_4(f) * (iCeil2 - 1));
        int i8 = Integer.MAX_VALUE;
        if (Constraints.m4498getMaxWidthimpl(j) != Integer.MAX_VALUE) {
            int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j) - iRoundToInt;
            if (iM4498getMaxWidthimpl < 0) {
                iM4498getMaxWidthimpl = 0;
            }
            i = iM4498getMaxWidthimpl / iCeil;
        } else {
            i = Integer.MAX_VALUE;
        }
        if (Constraints.m4497getMaxHeightimpl(j) != Integer.MAX_VALUE) {
            int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j) - iRoundToInt2;
            if (iM4497getMaxHeightimpl < 0) {
                iM4497getMaxHeightimpl = 0;
            }
            i8 = iM4497getMaxHeightimpl / iCeil2;
        }
        long jConstraints$default = ConstraintsKt.Constraints$default(0, i, 0, i8, 5);
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size2 = list2.size();
        int i9 = 0;
        while (i9 < size2) {
            if (z) {
                i2 = i9 % iCeil;
                i3 = i9 / iCeil;
            } else {
                i2 = i9 / iCeil2;
                i3 = i9 % iCeil2;
            }
            int i10 = i9;
            Placeable placeableMo3825measureBRTryo0 = ((Measurable) list2.get(i9)).mo3825measureBRTryo0(jConstraints$default);
            GridsKt$Grid$sizeCache$1$1 gridsKt$Grid$sizeCache$1$12 = gridsKt$Grid$sizeCache$1$1;
            gridsKt$Grid$sizeCache$1$1.getRowHeights()[i3] = Math.max(gridsKt$Grid$sizeCache$1$1.getRowHeights()[i3], placeableMo3825measureBRTryo0.getHeight());
            gridsKt$Grid$sizeCache$1$12.getColumnWidths()[i2] = Math.max(gridsKt$Grid$sizeCache$1$12.getColumnWidths()[i2], placeableMo3825measureBRTryo0.getWidth());
            listCreateListBuilder.add(placeableMo3825measureBRTryo0);
            i9 = i10 + 1;
            list2 = list;
            gridsKt$Grid$sizeCache$1$1 = gridsKt$Grid$sizeCache$1$12;
        }
        GridsKt$Grid$sizeCache$1$1 gridsKt$Grid$sizeCache$1$13 = gridsKt$Grid$sizeCache$1$1;
        List listBuild = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
        int length = gridsKt$Grid$sizeCache$1$13.getColumnWidths().length;
        for (int i11 = 0; i11 < length; i11++) {
            iRoundToInt += gridsKt$Grid$sizeCache$1$13.getColumnWidths()[i11];
        }
        int length2 = gridsKt$Grid$sizeCache$1$13.getRowHeights().length;
        for (int i12 = 0; i12 < length2; i12++) {
            iRoundToInt2 += gridsKt$Grid$sizeCache$1$13.getRowHeights()[i12];
        }
        boolean z2 = this.$placeRelative;
        GridsKt$Grid$2$1$$ExternalSyntheticLambda0 gridsKt$Grid$2$1$$ExternalSyntheticLambda0 = new GridsKt$Grid$2$1$$ExternalSyntheticLambda0();
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$0 = iCeil2;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$1 = iCeil;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$2 = f;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$3 = size;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$4 = listBuild;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$5 = z2;
        gridsKt$Grid$2$1$$ExternalSyntheticLambda0.f$6 = f2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iRoundToInt, iRoundToInt2, null, gridsKt$Grid$2$1$$ExternalSyntheticLambda0, 4, null);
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
