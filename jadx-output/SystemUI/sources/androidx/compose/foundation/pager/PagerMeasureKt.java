package androidx.compose.foundation.pager;

import androidx.collection.MutableIntObjectMap;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
import androidx.compose.foundation.gestures.snapping.SnapPositionKt;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScopeImpl;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class PagerMeasureKt {
    /* renamed from: getAndMeasure-G5IdpRk, reason: not valid java name */
    public static final MeasuredPage m610getAndMeasureG5IdpRk(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, long j, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, long j2, Orientation orientation, Alignment.Horizontal horizontal, Alignment.Vertical vertical, LayoutDirection layoutDirection, boolean z, int i2, MutableIntObjectMap mutableIntObjectMap) {
        List list;
        Object key = pagerLazyLayoutItemProvider.getKey(i);
        List list2 = (List) mutableIntObjectMap.get(i);
        if (list2 != null) {
            list = list2;
        } else {
            List<Measurable> listCompose = lazyLayoutMeasureScope.compose(i);
            int size = listCompose.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(listCompose.get(i3).mo3825measureBRTryo0(j));
            }
            mutableIntObjectMap.set(i, arrayList);
            list = arrayList;
        }
        return new MeasuredPage(i, i2, list, j2, key, orientation, horizontal, vertical, layoutDirection, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* renamed from: measurePager-7L1iB3k, reason: not valid java name */
    public static final PagerMeasureResult m611measurePager7L1iB3k(LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider, int i2, int i3, int i4, int i5, int i6, int i7, long j, Orientation orientation, Alignment.Vertical vertical, Alignment.Horizontal horizontal, boolean z, long j2, int i8, int i9, List<Integer> list, SnapPosition snapPosition, MutableState mutableState, CoroutineScope coroutineScope, Density density, Function3 function3, MutableIntObjectMap mutableIntObjectMap) {
        int i10;
        int i11;
        ArrayDeque arrayDeque;
        int i12;
        int i13;
        int i14;
        int i15;
        MeasuredPage measuredPage;
        int i16;
        int i17;
        int i18;
        MeasuredPage measuredPage2;
        int i19;
        ArrayDeque arrayDeque2;
        int i20;
        List listEmptyList;
        int i21;
        int i22;
        int i23;
        List list2;
        List listEmptyList2;
        int i24;
        ArrayList arrayList;
        ArrayDeque arrayDeque3;
        boolean z2;
        int i25;
        List list3;
        ArrayList arrayList2;
        List arrayList3;
        List arrayList4;
        int i26;
        MeasuredPage measuredPage3;
        int i27;
        int i28;
        int index;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        ArrayDeque arrayDeque4;
        int i39;
        long j3;
        ArrayList arrayList5;
        int i40;
        int i41;
        int i42;
        ArrayList arrayList6;
        ArrayDeque arrayDeque5;
        if (i3 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("negative beforeContentPadding");
        }
        if (i4 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("negative afterContentPadding");
        }
        int i43 = i8 + i5;
        int i44 = 0;
        int i45 = i43 < 0 ? 0 : i43;
        int i46 = i9 > i ? i : i9;
        Orientation orientation2 = Orientation.Vertical;
        long jConstraints$default = ConstraintsKt.Constraints$default(0, orientation == orientation2 ? Constraints.m4498getMaxWidthimpl(j) : i8, 0, orientation != orientation2 ? Constraints.m4497getMaxHeightimpl(j) : i8, 5);
        if (i <= 0) {
            return new PagerMeasureResult(CollectionsKt__CollectionsKt.emptyList(), i8, i5, i4, orientation, -i3, i2 + i4, i46, snapPosition, (MeasureResult) function3.invoke(Integer.valueOf(Constraints.m4500getMinWidthimpl(j)), Integer.valueOf(Constraints.m4499getMinHeightimpl(j)), new PagerMeasureKt$$ExternalSyntheticLambda0()), coroutineScope, density, jConstraints$default);
        }
        int i47 = i6;
        int i48 = i7;
        while (i47 > 0 && i48 > 0) {
            i47--;
            i48 -= i45;
        }
        int i49 = i48 * (-1);
        if (i47 >= i) {
            i47 = i - 1;
            i49 = 0;
        }
        ArrayDeque arrayDeque6 = new ArrayDeque();
        int i50 = -i3;
        int i51 = (i5 < 0 ? i5 : 0) + i50;
        int i52 = i49 + i51;
        int iMax = 0;
        while (i52 < 0 && i47 > 0) {
            int i53 = i47 - 1;
            int i54 = iMax;
            int i55 = i44;
            int i56 = i45;
            ArrayDeque arrayDeque7 = arrayDeque6;
            MeasuredPage measuredPageM610getAndMeasureG5IdpRk = m610getAndMeasureG5IdpRk(lazyLayoutMeasureScope, i53, jConstraints$default, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8, mutableIntObjectMap);
            arrayDeque7.add(i55, measuredPageM610getAndMeasureG5IdpRk);
            iMax = Math.max(i54, measuredPageM610getAndMeasureG5IdpRk.getCrossAxisSize());
            i52 += i56;
            i45 = i56;
            i47 = i53;
            arrayDeque6 = arrayDeque7;
            i44 = i55;
            i51 = i51;
            i50 = i50;
            i46 = i46;
        }
        int i57 = i44;
        int i58 = i45;
        ArrayDeque arrayDeque8 = arrayDeque6;
        int i59 = i50;
        int i60 = i46;
        int i61 = iMax;
        int i62 = i51;
        int i63 = (i52 < i62 ? i62 : i52) - i62;
        int i64 = i2 + i4;
        int i65 = i64 < 0 ? i57 : i64;
        int i66 = -i63;
        int i67 = i47;
        int i68 = i57;
        int i69 = i68;
        while (i68 < arrayDeque8.getSize()) {
            if (i66 >= i65) {
                arrayDeque8.removeAt(i68);
                i69 = 1;
            } else {
                i67++;
                i66 += i58;
                i68++;
            }
        }
        int i70 = i47;
        int i71 = i63;
        int i72 = i61;
        boolean z3 = i69;
        while (true) {
            int i73 = i66;
            if (i67 >= i) {
                i10 = i73;
                break;
            }
            if (i73 >= i65 && i73 > 0 && !arrayDeque8.isEmpty()) {
                i10 = i73;
                break;
            }
            int i74 = i72;
            long j4 = jConstraints$default;
            int i75 = i65;
            int i76 = i67;
            ArrayDeque arrayDeque9 = arrayDeque8;
            int i77 = i62;
            MeasuredPage measuredPageM610getAndMeasureG5IdpRk2 = m610getAndMeasureG5IdpRk(lazyLayoutMeasureScope, i76, j4, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8, mutableIntObjectMap);
            int i78 = i - 1;
            i66 = i73 + (i76 == i78 ? i8 : i58);
            if (i66 > i77 || i76 == i78) {
                int iMax2 = Math.max(i74, measuredPageM610getAndMeasureG5IdpRk2.getCrossAxisSize());
                arrayDeque5 = arrayDeque9;
                arrayDeque5.addLast(measuredPageM610getAndMeasureG5IdpRk2);
                i72 = iMax2;
            } else {
                i71 -= i58;
                i70 = i76 + 1;
                i72 = i74;
                arrayDeque5 = arrayDeque9;
                z3 = 1;
            }
            i67 = i76 + 1;
            i62 = i77;
            i65 = i75;
            jConstraints$default = j4;
            arrayDeque8 = arrayDeque5;
            z3 = z3;
        }
        int i79 = i67;
        int i80 = i72;
        ArrayDeque arrayDeque10 = arrayDeque8;
        long j5 = jConstraints$default;
        if (i10 < i2) {
            int i81 = i2 - i10;
            int i82 = i10 + i81;
            int iMax3 = i80;
            int i83 = i71 - i81;
            while (i83 < i3 && i70 > 0) {
                i70--;
                int i84 = iMax3;
                int i85 = i83;
                ArrayDeque arrayDeque11 = arrayDeque10;
                MeasuredPage measuredPageM610getAndMeasureG5IdpRk3 = m610getAndMeasureG5IdpRk(lazyLayoutMeasureScope, i70, j5, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8, mutableIntObjectMap);
                arrayDeque11.add(0, measuredPageM610getAndMeasureG5IdpRk3);
                iMax3 = Math.max(i84, measuredPageM610getAndMeasureG5IdpRk3.getCrossAxisSize());
                arrayDeque10 = arrayDeque11;
                i83 = i85 + i58;
                i79 = i79;
            }
            i11 = i79;
            int i86 = iMax3;
            int i87 = i83;
            arrayDeque = arrayDeque10;
            if (i87 < 0) {
                int i88 = i82 + i87;
                i14 = i86;
                i12 = i88;
                i13 = 0;
            } else {
                i13 = i87;
                i14 = i86;
                i12 = i82;
            }
        } else {
            i11 = i79;
            arrayDeque = arrayDeque10;
            i12 = i10;
            i13 = i71;
            i14 = i80;
        }
        if (i13 < 0) {
            InlineClassHelperKt.throwIllegalArgumentException("invalid currentFirstPageScrollOffset");
        }
        int i89 = -i13;
        MeasuredPage measuredPage4 = (MeasuredPage) arrayDeque.first();
        if (i3 > 0 || i5 < 0) {
            int size = arrayDeque.getSize();
            MeasuredPage measuredPage5 = measuredPage4;
            int i90 = 0;
            while (i90 < size && i13 != 0) {
                i15 = i58;
                if (i15 > i13 || i90 == CollectionsKt__CollectionsKt.getLastIndex(arrayDeque)) {
                    break;
                }
                i13 -= i15;
                i90++;
                measuredPage5 = (MeasuredPage) arrayDeque.get(i90);
                i58 = i15;
            }
            i15 = i58;
            measuredPage = measuredPage5;
        } else {
            i15 = i58;
            measuredPage = measuredPage4;
        }
        int i91 = i13;
        int i92 = i60;
        int iMax4 = Math.max(0, i70 - i92);
        int i93 = i70 - 1;
        Object obj = null;
        if (iMax4 <= i93) {
            ArrayList arrayList7 = null;
            while (true) {
                if (arrayList7 == null) {
                    arrayList7 = new ArrayList();
                }
                i16 = i89;
                int i94 = i93;
                measuredPage2 = measuredPage;
                i17 = i15;
                i18 = i92;
                i19 = i12;
                arrayDeque2 = arrayDeque;
                i20 = iMax4;
                arrayList6 = arrayList7;
                arrayList6.add(m610getAndMeasureG5IdpRk(lazyLayoutMeasureScope, i94, j5, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8, mutableIntObjectMap));
                if (i94 == i20) {
                    break;
                }
                i93 = i94 - 1;
                i89 = i16;
                iMax4 = i20;
                arrayList7 = arrayList6;
                arrayDeque = arrayDeque2;
                i12 = i19;
                i92 = i18;
                i15 = i17;
                measuredPage = measuredPage2;
            }
            listEmptyList = arrayList6;
        } else {
            i16 = i89;
            i17 = i15;
            i18 = i92;
            measuredPage2 = measuredPage;
            i19 = i12;
            arrayDeque2 = arrayDeque;
            i20 = iMax4;
            listEmptyList = null;
        }
        List<Integer> list4 = list;
        int size2 = list4.size();
        int i95 = 0;
        while (i95 < size2) {
            int iIntValue = list.get(i95).intValue();
            if (iIntValue < i20) {
                if (listEmptyList == null) {
                    listEmptyList = new ArrayList();
                }
                i40 = size2;
                i41 = i95;
                i42 = i20;
                List list5 = listEmptyList;
                list5.add(m610getAndMeasureG5IdpRk(lazyLayoutMeasureScope, iIntValue, j5, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8, mutableIntObjectMap));
                listEmptyList = list5;
            } else {
                i40 = size2;
                i41 = i95;
                i42 = i20;
            }
            i95 = i41 + 1;
            i20 = i42;
            size2 = i40;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List list6 = listEmptyList;
        int size3 = list6.size();
        int iMax5 = i14;
        for (int i96 = 0; i96 < size3; i96++) {
            iMax5 = Math.max(iMax5, ((MeasuredPage) list6.get(i96)).getCrossAxisSize());
        }
        int index2 = ((MeasuredPage) arrayDeque2.last()).getIndex();
        int i97 = i18;
        int iMin = Math.min(i97, (i - index2) - 1) + index2;
        int i98 = index2 + 1;
        if (i98 <= iMin) {
            ArrayList arrayList8 = null;
            while (true) {
                if (arrayList8 == null) {
                    arrayList8 = new ArrayList();
                }
                i21 = iMin;
                i22 = iMax5;
                i23 = i97;
                list2 = list6;
                int i99 = i98;
                arrayList5 = arrayList8;
                arrayList5.add(m610getAndMeasureG5IdpRk(lazyLayoutMeasureScope, i99, j5, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8, mutableIntObjectMap));
                if (i99 == i21) {
                    break;
                }
                i98 = i99 + 1;
                arrayList8 = arrayList5;
                iMin = i21;
                iMax5 = i22;
                i97 = i23;
                list6 = list2;
            }
            listEmptyList2 = arrayList5;
        } else {
            i21 = iMin;
            i22 = iMax5;
            i23 = i97;
            list2 = list6;
            listEmptyList2 = null;
        }
        int size4 = list4.size();
        int i100 = 0;
        while (i100 < size4) {
            int iIntValue2 = list.get(i100).intValue();
            if (i21 + 1 > iIntValue2 || iIntValue2 >= i) {
                i36 = size4;
                i37 = i21;
                i38 = i91;
                arrayDeque4 = arrayDeque2;
                i39 = i100;
                j3 = j5;
            } else {
                if (listEmptyList2 == null) {
                    listEmptyList2 = new ArrayList();
                }
                i36 = size4;
                i37 = i21;
                i39 = i100;
                List list7 = listEmptyList2;
                i38 = i91;
                arrayDeque4 = arrayDeque2;
                j3 = j5;
                list7.add(m610getAndMeasureG5IdpRk(lazyLayoutMeasureScope, iIntValue2, j5, pagerLazyLayoutItemProvider, j2, orientation, horizontal, vertical, lazyLayoutMeasureScope.getLayoutDirection(), z, i8, mutableIntObjectMap));
                listEmptyList2 = list7;
            }
            size4 = i36;
            i100 = i39 + 1;
            j5 = j3;
            i21 = i37;
            arrayDeque2 = arrayDeque4;
            i91 = i38;
        }
        int i101 = i91;
        ArrayDeque arrayDeque12 = arrayDeque2;
        long j6 = j5;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        int size5 = listEmptyList2.size();
        int iMax6 = i22;
        for (int i102 = 0; i102 < size5; i102++) {
            iMax6 = Math.max(iMax6, ((MeasuredPage) listEmptyList2.get(i102)).getCrossAxisSize());
        }
        MeasuredPage measuredPage6 = measuredPage2;
        boolean z4 = Intrinsics.areEqual(measuredPage6, arrayDeque12.first()) && list2.isEmpty() && listEmptyList2.isEmpty();
        Orientation orientation3 = Orientation.Vertical;
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(orientation == orientation3 ? iMax6 : i19, j);
        if (orientation == orientation3) {
            iMax6 = i19;
        }
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(iMax6, j);
        int i103 = orientation == orientation3 ? iM4508constrainHeightK40F9xA : iM4509constrainWidthK40F9xA;
        int i104 = i19;
        boolean z5 = i104 < Math.min(i103, i2);
        if (!z5 || i16 == 0) {
            i24 = i16;
        } else {
            StringBuilder sb = new StringBuilder("non-zero pagesScrollOffset=");
            i24 = i16;
            sb.append(i24);
            InlineClassHelperKt.throwIllegalStateException(sb.toString());
        }
        boolean z6 = true;
        ArrayList arrayList9 = new ArrayList(listEmptyList2.size() + list2.size() + arrayDeque12.getSize());
        if (z5) {
            if (!list2.isEmpty() || !listEmptyList2.isEmpty()) {
                InlineClassHelperKt.throwIllegalArgumentException("No extra pages");
            }
            int size6 = arrayDeque12.getSize();
            int[] iArr = new int[size6];
            for (int i105 = 0; i105 < size6; i105++) {
                iArr[i105] = i8;
            }
            int[] iArr2 = new int[size6];
            z2 = z4;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM387spacedBy0680j_4 = Arrangement.Absolute.INSTANCE.m387spacedBy0680j_4(((LazyLayoutMeasureScopeImpl) lazyLayoutMeasureScope).mo236toDpu2uoSUM(i5));
            if (orientation == Orientation.Vertical) {
                horizontalOrVerticalM387spacedBy0680j_4.arrange(lazyLayoutMeasureScope, i103, iArr, iArr2);
                arrayList = arrayList9;
                i25 = i104;
            } else {
                arrayList = arrayList9;
                i25 = i104;
                horizontalOrVerticalM387spacedBy0680j_4.arrange(lazyLayoutMeasureScope, i103, iArr, LayoutDirection.Ltr, iArr2);
            }
            IntProgression indices = ArraysKt___ArraysKt.getIndices(iArr2);
            if (z) {
                indices = RangesKt___RangesKt.reversed(indices);
            }
            int first = indices.getFirst();
            int last = indices.getLast();
            int step = indices.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    int size7 = iArr2[first];
                    if (z) {
                        i34 = step;
                        arrayDeque3 = arrayDeque12;
                        i35 = (size6 - first) - 1;
                    } else {
                        i34 = step;
                        arrayDeque3 = arrayDeque12;
                        i35 = first;
                    }
                    MeasuredPage measuredPage7 = (MeasuredPage) arrayDeque3.get(i35);
                    if (z) {
                        size7 = (i103 - size7) - measuredPage7.getSize();
                    }
                    measuredPage7.position(size7, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA);
                    arrayList.add(measuredPage7);
                    if (first == last) {
                        break;
                    }
                    first += i34;
                    arrayDeque12 = arrayDeque3;
                    step = i34;
                }
            } else {
                arrayDeque3 = arrayDeque12;
            }
            list3 = list2;
        } else {
            arrayList = arrayList9;
            arrayDeque3 = arrayDeque12;
            z2 = z4;
            i25 = i104;
            int size8 = list2.size();
            int i106 = i24;
            for (int i107 = 0; i107 < size8; i107++) {
                MeasuredPage measuredPage8 = (MeasuredPage) list2.get(i107);
                i106 -= i43;
                measuredPage8.position(i106, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA);
                arrayList.add(measuredPage8);
            }
            list3 = list2;
            int size9 = arrayDeque3.getSize();
            for (int i108 = 0; i108 < size9; i108++) {
                MeasuredPage measuredPage9 = (MeasuredPage) arrayDeque3.get(i108);
                measuredPage9.position(i24, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA);
                arrayList.add(measuredPage9);
                i24 += i43;
            }
            int size10 = listEmptyList2.size();
            for (int i109 = 0; i109 < size10; i109++) {
                MeasuredPage measuredPage10 = (MeasuredPage) listEmptyList2.get(i109);
                measuredPage10.position(i24, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA);
                arrayList.add(measuredPage10);
                i24 += i43;
            }
        }
        if (z2) {
            arrayList2 = arrayList;
        } else {
            ArrayList arrayList10 = new ArrayList(arrayList.size());
            int size11 = arrayList.size();
            int i110 = 0;
            while (i110 < size11) {
                Object obj2 = arrayList.get(i110);
                MeasuredPage measuredPage11 = (MeasuredPage) obj2;
                ArrayDeque arrayDeque13 = arrayDeque3;
                if (measuredPage11.getIndex() >= ((MeasuredPage) arrayDeque3.first()).getIndex() && measuredPage11.getIndex() <= ((MeasuredPage) arrayDeque13.last()).getIndex()) {
                    arrayList10.add(obj2);
                }
                i110++;
                arrayDeque3 = arrayDeque13;
            }
            arrayList2 = arrayList10;
        }
        ArrayDeque arrayDeque14 = arrayDeque3;
        if (list3.isEmpty()) {
            arrayList3 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            arrayList3 = new ArrayList(arrayList.size());
            int size12 = arrayList.size();
            for (int i111 = 0; i111 < size12; i111++) {
                Object obj3 = arrayList.get(i111);
                if (((MeasuredPage) obj3).getIndex() < ((MeasuredPage) arrayDeque14.first()).getIndex()) {
                    arrayList3.add(obj3);
                }
            }
        }
        List list8 = arrayList3;
        if (listEmptyList2.isEmpty()) {
            arrayList4 = CollectionsKt__CollectionsKt.emptyList();
        } else {
            arrayList4 = new ArrayList(arrayList.size());
            int size13 = arrayList.size();
            for (int i112 = 0; i112 < size13; i112++) {
                Object obj4 = arrayList.get(i112);
                if (((MeasuredPage) obj4).getIndex() > ((MeasuredPage) arrayDeque14.last()).getIndex()) {
                    arrayList4.add(obj4);
                }
            }
        }
        List list9 = arrayList4;
        int i113 = i2 + i3 + i4;
        if (arrayList2.isEmpty()) {
            measuredPage3 = measuredPage6;
            i27 = iM4509constrainWidthK40F9xA;
            i28 = iM4508constrainHeightK40F9xA;
            i26 = 0;
        } else {
            obj = arrayList2.get(0);
            MeasuredPage measuredPage12 = (MeasuredPage) obj;
            i26 = 0;
            float f = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(i113, i3, i4, i8, measuredPage12.getOffset(), measuredPage12.getIndex(), snapPosition, i));
            int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(arrayList2);
            boolean z7 = true;
            if (1 <= lastIndex) {
                int i114 = 1;
                while (true) {
                    Object obj5 = arrayList2.get(i114);
                    MeasuredPage measuredPage13 = (MeasuredPage) obj5;
                    int i115 = i114;
                    z6 = z7;
                    measuredPage3 = measuredPage6;
                    i27 = iM4509constrainWidthK40F9xA;
                    i28 = iM4508constrainHeightK40F9xA;
                    float f2 = f;
                    int i116 = lastIndex;
                    f = -Math.abs(SnapPositionKt.calculateDistanceToDesiredSnapPosition(i113, i3, i4, i8, measuredPage13.getOffset(), measuredPage13.getIndex(), snapPosition, i));
                    if (Float.compare(f2, f) < 0) {
                        obj = obj5;
                    } else {
                        f = f2;
                    }
                    if (i115 == i116) {
                        break;
                    }
                    i114 = i115 + 1;
                    iM4509constrainWidthK40F9xA = i27;
                    iM4508constrainHeightK40F9xA = i28;
                    lastIndex = i116;
                    measuredPage6 = measuredPage3;
                    z7 = z6;
                }
            } else {
                z6 = true;
                measuredPage3 = measuredPage6;
                i27 = iM4509constrainWidthK40F9xA;
                i28 = iM4508constrainHeightK40F9xA;
            }
        }
        MeasuredPage measuredPage14 = (MeasuredPage) obj;
        if (measuredPage14 != null) {
            index = measuredPage14.getIndex();
            i29 = i;
            i30 = i3;
            i31 = i4;
            i33 = i113;
            i32 = i8;
        } else {
            index = i26;
            i29 = i;
            i30 = i3;
            i31 = i4;
            i32 = i8;
            i33 = i113;
        }
        int i117 = i29;
        int i118 = i17;
        float fCoerceIn = i118 == 0 ? 0.0f : RangesKt___RangesKt.coerceIn((snapPosition.position(i33, i32, i30, i31, index, i29) - (measuredPage14 != null ? measuredPage14.getOffset() : i26)) / i118, -0.5f, 0.5f);
        Object objValueOf = Integer.valueOf(i27);
        Object objValueOf2 = Integer.valueOf(i28);
        PagerMeasureKt$$ExternalSyntheticLambda1 pagerMeasureKt$$ExternalSyntheticLambda1 = new PagerMeasureKt$$ExternalSyntheticLambda1();
        pagerMeasureKt$$ExternalSyntheticLambda1.f$0 = mutableState;
        pagerMeasureKt$$ExternalSyntheticLambda1.f$1 = arrayList;
        VarHandle.storeStoreFence();
        return new PagerMeasureResult(arrayList2, i8, i5, i4, orientation, i59, i64, z, i23, measuredPage3, measuredPage14, fCoerceIn, i101, (i11 < i117 || i25 > i2) ? z6 : i26, snapPosition, (MeasureResult) function3.invoke(objValueOf, objValueOf2, pagerMeasureKt$$ExternalSyntheticLambda1), z3, list8, list9, coroutineScope, density, j6);
    }
}
