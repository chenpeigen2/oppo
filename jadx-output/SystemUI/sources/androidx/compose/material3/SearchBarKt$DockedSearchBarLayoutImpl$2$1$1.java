package androidx.compose.material3;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarKt$DockedSearchBarLayoutImpl$2$1$1 implements MultiContentMeasurePolicy {
    public /* synthetic */ float $maxHeight;
    public /* synthetic */ float $minHeight;
    public /* synthetic */ SearchBarState $state;

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo423measure3p2s80s(MeasureScope measureScope, List list, long j) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        List list2 = (List) list.get(0);
        int i = 1;
        List list3 = (List) list.get(1);
        SearchBarState searchBarState = this.$state;
        int height = SearchBarKt.getCollapsedBounds(searchBarState).getHeight();
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(this.$maxHeight);
        float fFloatValue = ((Number) searchBarState.getAnimatable$material3().getValue()).floatValue();
        if (fFloatValue < 0.0f) {
            fFloatValue = 0.0f;
        }
        int iLerp = MathHelpersKt.lerp(fFloatValue, height, iMo233roundToPx0680j_4);
        LayoutCoordinates collapsedCoords = searchBarState.getCollapsedCoords();
        int iMo3828getSizeYbymL2g = collapsedCoords != null ? (int) (collapsedCoords.mo3828getSizeYbymL2g() >> 32) : Constraints.m4498getMaxWidthimpl(j);
        int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(this.$minHeight);
        if (iMo233roundToPx0680j_42 > iLerp) {
            iMo233roundToPx0680j_42 = iLerp;
        }
        long jM4507constrainN9IONVI = ConstraintsKt.m4507constrainN9IONVI(j, ConstraintsKt.Constraints$default(0, iMo3828getSizeYbymL2g, iMo233roundToPx0680j_42, iLerp, 1));
        long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(jM4507constrainN9IONVI, 0, 0, 0, 0, 10, null);
        ArrayList arrayList = new ArrayList(list2.size());
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((Measurable) list2.get(i2)).mo3825measureBRTryo0(jM4491copyZbe2FdA$default));
        }
        Integer num = null;
        if (arrayList.isEmpty()) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(((Placeable) arrayList.get(0)).getWidth());
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex) {
                int i3 = 1;
                while (true) {
                    Integer numValueOf4 = Integer.valueOf(((Placeable) arrayList.get(i3)).getWidth());
                    if (numValueOf4.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf4;
                    }
                    if (i3 == lastIndex) {
                        break;
                    }
                    i3++;
                }
            }
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        if (arrayList.isEmpty()) {
            numValueOf2 = null;
        } else {
            numValueOf2 = Integer.valueOf(((Placeable) arrayList.get(0)).getHeight());
            int lastIndex2 = CollectionsKt__CollectionsKt.getLastIndex(arrayList);
            if (1 <= lastIndex2) {
                int i4 = 1;
                while (true) {
                    Integer numValueOf5 = Integer.valueOf(((Placeable) arrayList.get(i4)).getHeight());
                    if (numValueOf5.compareTo(numValueOf2) > 0) {
                        numValueOf2 = numValueOf5;
                    }
                    if (i4 == lastIndex2) {
                        break;
                    }
                    i4++;
                }
            }
        }
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        long jM4491copyZbe2FdA$default2 = Constraints.m4491copyZbe2FdA$default(ConstraintsKt.m4511offsetNN6EwU$default(0, -iIntValue2, 1, jM4491copyZbe2FdA$default), 0, iIntValue, 0, 0, 13, null);
        ArrayList arrayList2 = new ArrayList(list3.size());
        int size2 = list3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            arrayList2.add(((Measurable) list3.get(i5)).mo3825measureBRTryo0(jM4491copyZbe2FdA$default2));
        }
        if (arrayList2.isEmpty()) {
            numValueOf3 = null;
        } else {
            numValueOf3 = Integer.valueOf(((Placeable) arrayList2.get(0)).getHeight());
            int lastIndex3 = CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
            if (1 <= lastIndex3) {
                int i6 = 1;
                while (true) {
                    Integer numValueOf6 = Integer.valueOf(((Placeable) arrayList2.get(i6)).getHeight());
                    if (numValueOf6.compareTo(numValueOf3) > 0) {
                        numValueOf3 = numValueOf6;
                    }
                    if (i6 == lastIndex3) {
                        break;
                    }
                    i6++;
                }
            }
        }
        int iIntValue3 = (numValueOf3 != null ? numValueOf3.intValue() : 0) + iIntValue2;
        if (!arrayList2.isEmpty()) {
            Integer numValueOf7 = Integer.valueOf(((Placeable) arrayList2.get(0)).getWidth());
            int lastIndex4 = CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
            if (1 <= lastIndex4) {
                while (true) {
                    Integer numValueOf8 = Integer.valueOf(((Placeable) arrayList2.get(i)).getWidth());
                    if (numValueOf8.compareTo(numValueOf7) > 0) {
                        numValueOf7 = numValueOf8;
                    }
                    if (i == lastIndex4) {
                        break;
                    }
                    i++;
                }
            }
            num = numValueOf7;
        }
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(Math.max(iIntValue, num != null ? num.intValue() : 0), jM4507constrainN9IONVI);
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(iIntValue3, jM4507constrainN9IONVI);
        SearchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0 searchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0 = new SearchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0();
        searchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0.f$0 = arrayList;
        searchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0.f$1 = arrayList2;
        searchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0.f$2 = iIntValue2;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA, null, searchBarKt$DockedSearchBarLayoutImpl$2$1$1$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }
}
