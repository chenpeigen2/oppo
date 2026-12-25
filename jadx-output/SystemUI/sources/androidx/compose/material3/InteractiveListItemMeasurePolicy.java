package androidx.compose.material3;

import androidx.compose.material3.internal.LayoutUtilKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.MultiContentMeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class InteractiveListItemMeasurePolicy implements MultiContentMeasurePolicy {
    private final Alignment.Vertical verticalAlignment;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.InteractiveListItemMeasurePolicy$maxIntrinsicHeight$1, reason: invalid class name */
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
    /* renamed from: androidx.compose.material3.InteractiveListItemMeasurePolicy$maxIntrinsicWidth$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C10881 extends FunctionReferenceImpl implements Function2 {
        public static final C10881 INSTANCE = new C10881();

        public C10881() {
            super(2, IntrinsicMeasurable.class, "maxIntrinsicWidth", "maxIntrinsicWidth(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(((IntrinsicMeasurable) obj).maxIntrinsicWidth(((Number) obj2).intValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.InteractiveListItemMeasurePolicy$minIntrinsicHeight$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C10891 extends FunctionReferenceImpl implements Function2 {
        public static final C10891 INSTANCE = new C10891();

        public C10891() {
            super(2, IntrinsicMeasurable.class, "minIntrinsicHeight", "minIntrinsicHeight(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(((IntrinsicMeasurable) obj).minIntrinsicHeight(((Number) obj2).intValue()));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.compose.material3.InteractiveListItemMeasurePolicy$minIntrinsicWidth$1, reason: invalid class name and case insensitive filesystem */
    final /* synthetic */ class C10901 extends FunctionReferenceImpl implements Function2 {
        public static final C10901 INSTANCE = new C10901();

        public C10901() {
            super(2, IntrinsicMeasurable.class, "minIntrinsicWidth", "minIntrinsicWidth(I)I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Integer.valueOf(((IntrinsicMeasurable) obj).minIntrinsicWidth(((Number) obj2).intValue()));
        }
    }

    public static Unit $r8$lambda$6fwnue3CY4Xm3lYOZPNu4Qleovs(Placeable placeable, InteractiveListItemMeasurePolicy interactiveListItemMeasurePolicy, int i, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, int i2, Placeable.PlacementScope placementScope) {
        if (placeable != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, interactiveListItemMeasurePolicy.verticalAlignment.align(placeable.getHeight(), i), 0.0f, 4, null);
        }
        int widthOrZero = LayoutUtilKt.getWidthOrZero(placeable);
        int iAlign = interactiveListItemMeasurePolicy.verticalAlignment.align(LayoutUtilKt.getHeightOrZero(placeable4) + LayoutUtilKt.getHeightOrZero(placeable3) + LayoutUtilKt.getHeightOrZero(placeable2), i);
        if (placeable3 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, widthOrZero, iAlign, 0.0f, 4, null);
        }
        int heightOrZero = iAlign + LayoutUtilKt.getHeightOrZero(placeable3);
        if (placeable2 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, widthOrZero, heightOrZero, 0.0f, 4, null);
        }
        int heightOrZero2 = heightOrZero + LayoutUtilKt.getHeightOrZero(placeable2);
        if (placeable4 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable4, widthOrZero, heightOrZero2, 0.0f, 4, null);
        }
        if (placeable5 != null) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable5, i2 - placeable5.getWidth(), interactiveListItemMeasurePolicy.verticalAlignment.align(placeable5.getHeight(), i), 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }

    public InteractiveListItemMeasurePolicy(Alignment.Vertical vertical) {
        this.verticalAlignment = vertical;
    }

    public static int calculateIntrinsicHeight(List list, int i, Function2 function2) {
        int iIntValue;
        int iIntValue2;
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        List list4 = (List) list.get(2);
        List list5 = (List) list.get(3);
        List list6 = (List) list.get(4);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list2);
        if (intrinsicMeasurable != null) {
            iIntValue = ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue();
            i = LayoutUtilKt.subtractConstraintSafely(i, intrinsicMeasurable.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue = 0;
        }
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list3);
        if (intrinsicMeasurable2 != null) {
            iIntValue2 = ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue();
            i = LayoutUtilKt.subtractConstraintSafely(i, intrinsicMeasurable2.maxIntrinsicWidth(Integer.MAX_VALUE));
        } else {
            iIntValue2 = 0;
        }
        Object obj = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list4);
        int iIntValue3 = obj != null ? ((Number) function2.invoke(obj, Integer.valueOf(i))).intValue() : 0;
        Object obj2 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list5);
        int iIntValue4 = obj2 != null ? ((Number) function2.invoke(obj2, Integer.valueOf(i))).intValue() : 0;
        Object obj3 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list6);
        return ConstraintsKt.m4508constrainHeightK40F9xA(Math.max(iIntValue, Math.max((obj3 != null ? ((Number) function2.invoke(obj3, Integer.valueOf(i))).intValue() : 0) + iIntValue3 + iIntValue4, iIntValue2)), ConstraintsKt.Constraints$default(0, 0, 0, 0, 15));
    }

    public static int calculateIntrinsicWidth(List list, int i, Function2 function2) {
        List list2 = (List) list.get(0);
        List list3 = (List) list.get(1);
        List list4 = (List) list.get(2);
        List list5 = (List) list.get(3);
        List list6 = (List) list.get(4);
        IntrinsicMeasurable intrinsicMeasurable = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list2);
        int iIntValue = intrinsicMeasurable != null ? ((Number) function2.invoke(intrinsicMeasurable, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable2 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list3);
        int iIntValue2 = intrinsicMeasurable2 != null ? ((Number) function2.invoke(intrinsicMeasurable2, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable3 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list4);
        int iIntValue3 = intrinsicMeasurable3 != null ? ((Number) function2.invoke(intrinsicMeasurable3, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable4 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list5);
        int iIntValue4 = intrinsicMeasurable4 != null ? ((Number) function2.invoke(intrinsicMeasurable4, Integer.valueOf(i))).intValue() : 0;
        IntrinsicMeasurable intrinsicMeasurable5 = (IntrinsicMeasurable) CollectionsKt___CollectionsKt.firstOrNull(list6);
        int iIntValue5 = intrinsicMeasurable5 != null ? ((Number) function2.invoke(intrinsicMeasurable5, Integer.valueOf(i))).intValue() : 0;
        long jConstraints$default = ConstraintsKt.Constraints$default(0, 0, 0, 0, 15);
        return Constraints.m4494getHasBoundedWidthimpl(jConstraints$default) ? Constraints.m4498getMaxWidthimpl(jConstraints$default) : Math.max(iIntValue5, Math.max(iIntValue3, iIntValue4)) + iIntValue + iIntValue2;
    }

    public final Alignment.Vertical getVerticalAlignment() {
        return this.verticalAlignment;
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicHeight(list, i, AnonymousClass1.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicWidth(list, i, C10881.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo423measure3p2s80s(MeasureScope measureScope, List<? extends List<? extends Measurable>> list, long j) {
        List<? extends Measurable> list2 = list.get(0);
        List<? extends Measurable> list3 = list.get(1);
        List<? extends Measurable> list4 = list.get(2);
        List<? extends Measurable> list5 = list.get(3);
        List<? extends Measurable> list6 = list.get(4);
        long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        Measurable measurable = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list2);
        Placeable placeableMo3825measureBRTryo0 = measurable != null ? measurable.mo3825measureBRTryo0(jM4491copyZbe2FdA$default) : null;
        int widthOrZero = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo0);
        Measurable measurable2 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list3);
        Placeable placeableMo3825measureBRTryo02 = measurable2 != null ? measurable2.mo3825measureBRTryo0(ConstraintsKt.m4511offsetNN6EwU$default(-widthOrZero, 0, 2, jM4491copyZbe2FdA$default)) : null;
        int widthOrZero2 = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo02) + widthOrZero;
        Measurable measurable3 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list4);
        Placeable placeableMo3825measureBRTryo03 = measurable3 != null ? measurable3.mo3825measureBRTryo0(ConstraintsKt.m4511offsetNN6EwU$default(-widthOrZero2, 0, 2, jM4491copyZbe2FdA$default)) : null;
        int heightOrZero = LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo03);
        Measurable measurable4 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list6);
        Placeable placeableMo3825measureBRTryo04 = measurable4 != null ? measurable4.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-widthOrZero2, -heightOrZero, jM4491copyZbe2FdA$default)) : null;
        int heightOrZero2 = LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo04) + heightOrZero;
        Measurable measurable5 = (Measurable) CollectionsKt___CollectionsKt.firstOrNull((List) list5);
        Placeable placeableMo3825measureBRTryo05 = measurable5 != null ? measurable5.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-widthOrZero2, -heightOrZero2, jM4491copyZbe2FdA$default)) : null;
        int widthOrZero3 = LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo0);
        int iM4498getMaxWidthimpl = Constraints.m4494getHasBoundedWidthimpl(j) ? Constraints.m4498getMaxWidthimpl(j) : Math.max(LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo04), Math.max(LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo03), LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo05))) + widthOrZero3 + LayoutUtilKt.getWidthOrZero(placeableMo3825measureBRTryo02);
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(Math.max(LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo0), Math.max(LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo04) + LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo03) + LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo05), LayoutUtilKt.getHeightOrZero(placeableMo3825measureBRTryo02))), j);
        InteractiveListItemMeasurePolicy$$ExternalSyntheticLambda0 interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0 = new InteractiveListItemMeasurePolicy$$ExternalSyntheticLambda0();
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$1 = this;
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$2 = iM4508constrainHeightK40F9xA;
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$3 = placeableMo3825measureBRTryo04;
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$4 = placeableMo3825measureBRTryo03;
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$5 = placeableMo3825measureBRTryo05;
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$6 = placeableMo3825measureBRTryo02;
        interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0.f$7 = iM4498getMaxWidthimpl;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM4508constrainHeightK40F9xA, null, interactiveListItemMeasurePolicy$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicHeight(list, i, C10891.INSTANCE);
    }

    @Override // androidx.compose.ui.layout.MultiContentMeasurePolicy
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends List<? extends IntrinsicMeasurable>> list, int i) {
        return calculateIntrinsicWidth(list, i, C10901.INSTANCE);
    }
}
