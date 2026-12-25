package androidx.compose.material3;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DropdownMenuItemMeasurePolicy implements MeasurePolicy {
    public boolean hasLeadingIcon;
    public boolean hasTrailingIcon;

    /* renamed from: DefaultMeasureResult-3p2s80s, reason: not valid java name */
    public final MeasureResult m1250DefaultMeasureResult3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        long jM4491copyZbe2FdA$default;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "leadingIcon")) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                List<? extends Measurable> list2 = list;
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = list.get(i2);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "trailingIcon")) {
                        Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                        int size3 = list2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            Measurable measurable3 = list.get(i3);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "ghostLeadingIcon")) {
                                Placeable placeableMo3825measureBRTryo03 = measurable3.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                                if (Constraints.m4494getHasBoundedWidthimpl(j)) {
                                    int iM4498getMaxWidthimpl = (Constraints.m4498getMaxWidthimpl(j) - placeableMo3825measureBRTryo03.getWidth()) - placeableMo3825measureBRTryo02.getWidth();
                                    if (iM4498getMaxWidthimpl < 0) {
                                        iM4498getMaxWidthimpl = 0;
                                    }
                                    Constraints.Companion.getClass();
                                    jM4491copyZbe2FdA$default = Constraints.Companion.m4505fixedWidthOenEA2s(iM4498getMaxWidthimpl);
                                } else {
                                    jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null);
                                }
                                int size4 = list2.size();
                                for (int i4 = 0; i4 < size4; i4++) {
                                    Measurable measurable4 = list.get(i4);
                                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable4), "text")) {
                                        Placeable placeableMo3825measureBRTryo04 = measurable4.mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
                                        int iM4498getMaxWidthimpl2 = Constraints.m4494getHasBoundedWidthimpl(j) ? Constraints.m4498getMaxWidthimpl(j) : placeableMo3825measureBRTryo02.getWidth() + placeableMo3825measureBRTryo04.getWidth() + placeableMo3825measureBRTryo03.getWidth();
                                        int iMax = Math.max(Constraints.m4499getMinHeightimpl(j), Math.max(placeableMo3825measureBRTryo0.getHeight(), Math.max(placeableMo3825measureBRTryo04.getHeight(), placeableMo3825measureBRTryo02.getHeight())));
                                        DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3 dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3 = new DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3();
                                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3.f$0 = placeableMo3825measureBRTryo0;
                                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3.f$1 = iMax;
                                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3.f$2 = placeableMo3825measureBRTryo04;
                                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3.f$3 = placeableMo3825measureBRTryo02;
                                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3.f$4 = iM4498getMaxWidthimpl2;
                                        VarHandle.storeStoreFence();
                                        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl2, iMax, null, dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda3, 4, null);
                                    }
                                }
                                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                            }
                        }
                        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                    }
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    /* renamed from: JustTextMeasureResult-3p2s80s, reason: not valid java name */
    public final MeasureResult m1251JustTextMeasureResult3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "text")) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                int iM4498getMaxWidthimpl = Constraints.m4494getHasBoundedWidthimpl(j) ? Constraints.m4498getMaxWidthimpl(j) : placeableMo3825measureBRTryo0.getWidth();
                int iMax = Math.max(Constraints.m4499getMinHeightimpl(j), placeableMo3825measureBRTryo0.getHeight());
                DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda4 dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda4 = new DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda4();
                dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda4.f$0 = placeableMo3825measureBRTryo0;
                dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda4.f$1 = iMax;
                VarHandle.storeStoreFence();
                return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iMax, null, dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda4, 4, null);
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    /* renamed from: NoLeadingIconMeasureResult-3p2s80s, reason: not valid java name */
    public final MeasureResult m1252NoLeadingIconMeasureResult3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        long jM4491copyZbe2FdA$default;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "trailingIcon")) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                if (Constraints.m4494getHasBoundedWidthimpl(j)) {
                    int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j) - placeableMo3825measureBRTryo0.getWidth();
                    if (iM4498getMaxWidthimpl < 0) {
                        iM4498getMaxWidthimpl = 0;
                    }
                    Constraints.Companion.getClass();
                    jM4491copyZbe2FdA$default = Constraints.Companion.m4505fixedWidthOenEA2s(iM4498getMaxWidthimpl);
                } else {
                    jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null);
                }
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = list.get(i2);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "text")) {
                        Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
                        int iM4498getMaxWidthimpl2 = Constraints.m4494getHasBoundedWidthimpl(j) ? Constraints.m4498getMaxWidthimpl(j) : placeableMo3825measureBRTryo0.getWidth() + placeableMo3825measureBRTryo02.getWidth();
                        int iMax = Math.max(Constraints.m4499getMinHeightimpl(j), Math.max(placeableMo3825measureBRTryo0.getHeight(), placeableMo3825measureBRTryo02.getHeight()));
                        DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1 dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1 = new DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1();
                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo02;
                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1.f$1 = iMax;
                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1.f$2 = placeableMo3825measureBRTryo0;
                        dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1.f$3 = iM4498getMaxWidthimpl2;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl2, iMax, null, dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda1, 4, null);
                    }
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    /* renamed from: NoTrailingIconMeasureResult-3p2s80s, reason: not valid java name */
    public final MeasureResult m1253NoTrailingIconMeasureResult3p2s80s(MeasureScope measureScope, List<? extends Measurable> list, long j) {
        long jM4491copyZbe2FdA$default;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "leadingIcon")) {
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                List<? extends Measurable> list2 = list;
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = list.get(i2);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "ghostLeadingIcon")) {
                        Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null));
                        if (Constraints.m4494getHasBoundedWidthimpl(j)) {
                            int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j) - placeableMo3825measureBRTryo02.getWidth();
                            if (iM4498getMaxWidthimpl < 0) {
                                iM4498getMaxWidthimpl = 0;
                            }
                            Constraints.Companion.getClass();
                            jM4491copyZbe2FdA$default = Constraints.Companion.m4505fixedWidthOenEA2s(iM4498getMaxWidthimpl);
                        } else {
                            jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 14, null);
                        }
                        int size3 = list2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            Measurable measurable3 = list.get(i3);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "text")) {
                                Placeable placeableMo3825measureBRTryo03 = measurable3.mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
                                int iM4498getMaxWidthimpl2 = Constraints.m4494getHasBoundedWidthimpl(j) ? Constraints.m4498getMaxWidthimpl(j) : placeableMo3825measureBRTryo02.getWidth() + placeableMo3825measureBRTryo03.getWidth();
                                int iMax = Math.max(Constraints.m4499getMinHeightimpl(j), Math.max(placeableMo3825measureBRTryo0.getHeight(), placeableMo3825measureBRTryo03.getHeight()));
                                DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda2 dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda2 = new DropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda2();
                                dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda2.f$0 = placeableMo3825measureBRTryo0;
                                dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda2.f$1 = iMax;
                                dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda2.f$2 = placeableMo3825measureBRTryo03;
                                VarHandle.storeStoreFence();
                                return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl2, iMax, null, dropdownMenuItemMeasurePolicy$$ExternalSyntheticLambda2, 4, null);
                            }
                        }
                        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                    }
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
    }

    public final boolean getHasLeadingIcon() {
        return this.hasLeadingIcon;
    }

    public final boolean getHasTrailingIcon() {
        return this.hasTrailingIcon;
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
        boolean z = this.hasTrailingIcon;
        boolean z2 = this.hasLeadingIcon;
        return (z2 || z) ? !z ? m1253NoTrailingIconMeasureResult3p2s80s(measureScope, list, j) : !z2 ? m1252NoLeadingIconMeasureResult3p2s80s(measureScope, list, j) : m1250DefaultMeasureResult3p2s80s(measureScope, list, j) : m1251JustTextMeasureResult3p2s80s(measureScope, list, j);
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
