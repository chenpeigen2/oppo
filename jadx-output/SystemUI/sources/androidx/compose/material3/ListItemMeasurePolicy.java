package androidx.compose.material3;

import androidx.compose.material3.ListItemType;
import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ListItemMeasurePolicy implements MultiContentMeasurePolicy {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicHeight$1, reason: invalid class name */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2, IntrinsicMeasurable.class, "maxIntrinsicHeight", "maxIntrinsicHeight(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(((IntrinsicMeasurable) obj).maxIntrinsicHeight(((Number) obj2).intValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.ListItemMeasurePolicy$maxIntrinsicWidth$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C10911 extends FunctionReferenceImpl implements Function2 {
        public static final C10911 INSTANCE = new C10911();

        public C10911() {
            super(2, IntrinsicMeasurable.class, "maxIntrinsicWidth", "maxIntrinsicWidth(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(((IntrinsicMeasurable) obj).maxIntrinsicWidth(((Number) obj2).intValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicHeight$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C10921 extends FunctionReferenceImpl implements Function2 {
        public static final C10921 INSTANCE = new C10921();

        public C10921() {
            super(2, IntrinsicMeasurable.class, "minIntrinsicHeight", "minIntrinsicHeight(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(((IntrinsicMeasurable) obj).minIntrinsicHeight(((Number) obj2).intValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.ListItemMeasurePolicy$minIntrinsicWidth$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C10931 extends FunctionReferenceImpl implements Function2 {
        public static final C10931 INSTANCE = new C10931();

        public C10931() {
            super(2, IntrinsicMeasurable.class, "minIntrinsicWidth", "minIntrinsicWidth(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(((IntrinsicMeasurable) obj).minIntrinsicWidth(((Number) obj2).intValue()));
        }
    }

    public static int calculateIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        int iIntValue;
        int iIntValue2;
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        List list4 = (List) list.get(2);
        List list5 = (List) list.get(3);
        List list6 = (List) list.get(4);
        int iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(i, intrinsicMeasureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(ListItemKt.getListItemEndPadding() + ListItemKt.getListItemStartPadding())));
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list5);
        if (intrinsicMeasurable != null) {
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue = 0;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list6);
        if (intrinsicMeasurable2 != null) {
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(iSubtractConstraintSafely))).intValue();
            iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(iSubtractConstraintSafely, intrinsicMeasurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue2 = 0;
        }
        Object obj = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list3);
        int iIntValue3 = obj != null ? ((Number) function2.invoke(obj, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        Object obj2 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list2);
        int iIntValue4 = obj2 != null ? ((Number) function2.invoke(obj2, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        Object obj3 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list4);
        int iIntValue5 = obj3 != null ? ((Number) function2.invoke(obj3, Integer.valueOf(iSubtractConstraintSafely))).intValue() : 0;
        boolean z = iIntValue5 > intrinsicMeasureScope.mo232roundToPxR2X_6o(TextUnitKt.getSp(30));
        ListItemType.Companion companion = ListItemType.Companion;
        int iM1461invokeZLSjz4$material3 = companion.m1461invokeZLSjz4$material3(iIntValue3 > 0, iIntValue5 > 0, z);
        return ListItemKt.m1454access$calculateHeightN4Jib3Y(intrinsicMeasureScope, iIntValue, iIntValue2, iIntValue4, iIntValue3, iIntValue5, iM1461invokeZLSjz4$material3, intrinsicMeasureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl((iM1461invokeZLSjz4$material3 == companion.m1459getThreeLineAlXitO8() ? ListItemKt.ListItemThreeLineVerticalPadding : ListItemKt.ListItemVerticalPadding) * 2.0f)), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
    }

    public static int calculateIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i, Function2 function2) {
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        List list4 = (List) list.get(2);
        List list5 = (List) list.get(3);
        List list6 = (List) list.get(4);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list5);
        int iIntValue = intrinsicMeasurable != null ? ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list6);
        int iIntValue2 = intrinsicMeasurable2 != null ? ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list2);
        int iIntValue3 = intrinsicMeasurable3 != null ? ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list3);
        int iIntValue4 = intrinsicMeasurable4 != null ? ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list4);
        int iIntValue5 = intrinsicMeasurable5 != null ? ((Number) function2.invoke(intrinsicMeasurable5, Integer.valueOf(i))).intValue() : 0;
        int iMo233roundToPx0680j_4 = intrinsicMeasureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(ListItemKt.getListItemEndPadding() + ListItemKt.getListItemStartPadding()));
        long jConstraints$default = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        if (Constraints.m4494getHasBoundedWidthimpl(jConstraints$default)) {
            return Constraints.m4498getMaxWidthimpl(jConstraints$default);
        }
        return iMo233roundToPx0680j_4 + iIntValue + Math.max(iIntValue3, Math.max(iIntValue4, iIntValue5)) + iIntValue2;
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicHeight(intrinsicMeasureScope, list, i, AnonymousClass1.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicWidth(intrinsicMeasureScope, list, i, C10911.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo423measure3p2s80s(MeasureScope measureScope, List<? extends List<? extends Measurable>> list, long j) {
        List<? extends Measurable> list2;
        List<? extends Measurable> list3;
        float f;
        int i;
        Placeable placeableMo3825measureBRTryo0;
        List<? extends Measurable> list4;
        Placeable placeableMo3825measureBRTryo02;
        List<? extends Measurable> list5 = list.get(0);
        List<? extends Measurable> list6 = list.get(1);
        List<? extends Measurable> list7 = list.get(2);
        List<? extends Measurable> list8 = list.get(3);
        List<? extends Measurable> list9 = list.get(4);
        long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        float listItemStartPadding = ListItemKt.getListItemStartPadding();
        float listItemEndPadding = ListItemKt.getListItemEndPadding();
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl(listItemStartPadding + listItemEndPadding));
        Measurable measurable = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list8);
        int iMinIntrinsicWidth = measurable != null ? measurable.minIntrinsicWidth(Constraints.m4497getMaxHeightimpl(j)) : 0;
        Measurable measurable2 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list9);
        int iSubtractConstraintSafely = LayoutUtilKt.subtractConstraintSafely(Constraints.m4498getMaxWidthimpl(jM4491copyZbe2FdA$default), iMinIntrinsicWidth + (measurable2 != null ? measurable2.minIntrinsicWidth(Constraints.m4497getMaxHeightimpl(j)) : 0) + iMo233roundToPx0680j_4);
        Measurable measurable3 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list7);
        boolean z = (measurable3 != null ? measurable3.minIntrinsicHeight(iSubtractConstraintSafely) : 0) > measureScope.mo232roundToPxR2X_6o(TextUnitKt.getSp(30));
        ListItemType.Companion companion = ListItemType.Companion;
        long jM4510offsetNN6EwU = ConstraintsKt.m4510offsetNN6EwU(-iMo233roundToPx0680j_4, -measureScope.mo233roundToPx0680j_4(Dp.m4514constructorimpl((companion.m1461invokeZLSjz4$material3(CollectionsKt___CollectionsKt.firstOrNull((List) list6) != null, CollectionsKt___CollectionsKt.firstOrNull((List) list7) != null, z) == companion.m1459getThreeLineAlXitO8() ? ListItemKt.ListItemThreeLineVerticalPadding : ListItemKt.ListItemVerticalPadding) * 2.0f)), jM4491copyZbe2FdA$default);
        Measurable measurable4 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list8);
        Placeable placeableMo3825measureBRTryo03 = measurable4 != null ? measurable4.mo3825measureBRTryo0(jM4510offsetNN6EwU) : null;
        int widthOrZero = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo03);
        Measurable measurable5 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list9);
        if (measurable5 != null) {
            list2 = list5;
            list3 = list6;
            f = 2.0f;
            i = 2;
            placeableMo3825measureBRTryo0 = measurable5.mo3825measureBRTryo0(ConstraintsKt.m4511offsetNN6EwU$default(-widthOrZero, 0, 2, jM4510offsetNN6EwU));
        } else {
            list2 = list5;
            list3 = list6;
            f = 2.0f;
            i = 2;
            placeableMo3825measureBRTryo0 = null;
        }
        int widthOrZero2 = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo0) + widthOrZero;
        Measurable measurable6 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
        if (measurable6 != null) {
            list4 = list7;
            placeableMo3825measureBRTryo02 = measurable6.mo3825measureBRTryo0(ConstraintsKt.m4511offsetNN6EwU$default(-widthOrZero2, 0, i, jM4510offsetNN6EwU));
        } else {
            list4 = list7;
            placeableMo3825measureBRTryo02 = null;
        }
        int heightOrZero = LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo02);
        Measurable measurable7 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list4);
        Placeable placeableMo3825measureBRTryo04 = measurable7 != null ? measurable7.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-widthOrZero2, -heightOrZero, jM4510offsetNN6EwU)) : null;
        int heightOrZero2 = LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo04) + heightOrZero;
        boolean z2 = (placeableMo3825measureBRTryo04 == null || placeableMo3825measureBRTryo04.get(AlignmentLineKt.getFirstBaseline()) == placeableMo3825measureBRTryo04.get(AlignmentLineKt.getLastBaseline())) ? false : true;
        Measurable measurable8 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list3);
        Placeable placeableMo3825measureBRTryo05 = measurable8 != null ? measurable8.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-widthOrZero2, -heightOrZero2, jM4510offsetNN6EwU)) : null;
        int iM1461invokeZLSjz4$material3 = companion.m1461invokeZLSjz4$material3(placeableMo3825measureBRTryo05 != null, placeableMo3825measureBRTryo04 != null, z2);
        float f2 = iM1461invokeZLSjz4$material3 == companion.m1459getThreeLineAlXitO8() ? ListItemKt.ListItemThreeLineVerticalPadding : ListItemKt.ListItemVerticalPadding;
        float fM4514constructorimpl = Dp.m4514constructorimpl(f2 * f);
        Placeable placeable = placeableMo3825measureBRTryo0;
        int iM4498getMaxWidthimpl = Constraints.m4494getHasBoundedWidthimpl(j) ? Constraints.m4498getMaxWidthimpl(j) : iMo233roundToPx0680j_4 + LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo03) + Math.max(LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo02), Math.max(LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo05), LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo04))) + LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo0);
        float f3 = f2;
        Placeable placeable2 = placeableMo3825measureBRTryo04;
        Placeable placeable3 = placeableMo3825measureBRTryo05;
        int iM1454access$calculateHeightN4Jib3Y = ListItemKt.m1454access$calculateHeightN4Jib3Y(measureScope, LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo03), LayoutUtilKt.getHeightOrZero(placeable), LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo02), LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo05), LayoutUtilKt.getHeightOrZero(placeable2), iM1461invokeZLSjz4$material3, measureScope.mo233roundToPx0680j_4(fM4514constructorimpl), j);
        boolean z3 = iM1461invokeZLSjz4$material3 == companion.m1459getThreeLineAlXitO8();
        int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(listItemStartPadding);
        int iMo233roundToPx0680j_43 = measureScope.mo233roundToPx0680j_4(listItemEndPadding);
        int iMo233roundToPx0680j_44 = measureScope.mo233roundToPx0680j_4(f3);
        ListItemKt$$ExternalSyntheticLambda33 listItemKt$$ExternalSyntheticLambda33 = new ListItemKt$$ExternalSyntheticLambda33();
        listItemKt$$ExternalSyntheticLambda33.f$0 = placeableMo3825measureBRTryo03;
        listItemKt$$ExternalSyntheticLambda33.f$1 = iMo233roundToPx0680j_42;
        listItemKt$$ExternalSyntheticLambda33.f$2 = z3;
        listItemKt$$ExternalSyntheticLambda33.f$3 = iMo233roundToPx0680j_44;
        listItemKt$$ExternalSyntheticLambda33.f$4 = placeableMo3825measureBRTryo02;
        listItemKt$$ExternalSyntheticLambda33.f$5 = placeable3;
        listItemKt$$ExternalSyntheticLambda33.f$6 = placeable2;
        listItemKt$$ExternalSyntheticLambda33.f$7 = iM1454access$calculateHeightN4Jib3Y;
        listItemKt$$ExternalSyntheticLambda33.f$8 = placeable;
        listItemKt$$ExternalSyntheticLambda33.f$9 = iM4498getMaxWidthimpl;
        listItemKt$$ExternalSyntheticLambda33.f$10 = iMo233roundToPx0680j_43;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM1454access$calculateHeightN4Jib3Y, null, listItemKt$$ExternalSyntheticLambda33, 4, null);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicHeight(intrinsicMeasureScope, list, i, C10921.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicWidth(intrinsicMeasureScope, list, i, C10931.INSTANCE);
    }
}
