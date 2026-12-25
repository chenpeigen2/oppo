package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BundleHeaderKt$HalfOverlappingReversedRow$1$1 implements MeasurePolicy {
    public static final BundleHeaderKt$HalfOverlappingReversedRow$1$1 INSTANCE = new BundleHeaderKt$HalfOverlappingReversedRow$1$1();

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
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((Measurable) list.get(i2)).mo3825measureBRTryo0(j));
        }
        if (arrayList.isEmpty()) {
            return MeasureScope.layout$default(measureScope, Constraints.m4500getMinWidthimpl(j), Constraints.m4499getMinHeightimpl(j), null, new BundleHeaderKt$$ExternalSyntheticLambda0(11), 4, null);
        }
        int size2 = arrayList.size();
        int width = 0;
        for (int i3 = 0; i3 < size2; i3++) {
            width += ((Placeable) arrayList.get(i3)).getWidth() / 2;
        }
        int width2 = (((Placeable) CollectionsKt___CollectionsKt.first((List) arrayList)).getWidth() / 2) + width;
        if (!arrayList.isEmpty()) {
            int height = ((Placeable) arrayList.get(0)).getHeight();
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
            int i4 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    int height2 = ((Placeable) arrayList.get(i4)).getHeight();
                    if (height2 > height) {
                        height = height2;
                    }
                    if (i4 == lastIndex) {
                        break;
                    }
                    i4++;
                }
            }
            i = height;
        }
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(width2, j);
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(i, j);
        BundleHeaderKt$$ExternalSyntheticLambda4 bundleHeaderKt$$ExternalSyntheticLambda4 = new BundleHeaderKt$$ExternalSyntheticLambda4(2);
        bundleHeaderKt$$ExternalSyntheticLambda4.f$0 = arrayList;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA, null, bundleHeaderKt$$ExternalSyntheticLambda4, 4, null);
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
