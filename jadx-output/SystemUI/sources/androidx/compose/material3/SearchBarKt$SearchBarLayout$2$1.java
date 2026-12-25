package androidx.compose.material3;

import androidx.activity.BackEventCompat;
import androidx.compose.animation.core.Animatable;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutableFloatStateImpl;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.util.MathHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarKt$SearchBarLayout$2$1 implements MeasurePolicy {
    public /* synthetic */ Animatable $animationProgress;
    public /* synthetic */ MutableState $currentBackEvent;
    public /* synthetic */ MutableFloatState $finalBackProgress;
    public /* synthetic */ MutableState $firstBackEvent;
    public /* synthetic */ MutableWindowInsets $unconsumedInsets;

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
        Object obj;
        Placeable placeableMo3825measureBRTryo0;
        int iM4497getMaxHeightimpl;
        MeasureScope measureScope2 = measureScope;
        MutableState mutableState = this.$currentBackEvent;
        float fFloatValue = ((Number) this.$animationProgress.getValue()).floatValue();
        int size = list.size();
        int i = 0;
        while (i < size) {
            Measurable measurable = (Measurable) list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "InputField")) {
                List list2 = list;
                int size2 = list2.size();
                int i2 = 0;
                while (i2 < size2) {
                    Measurable measurable2 = (Measurable) list.get(i2);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "Surface")) {
                        int size3 = list2.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= size3) {
                                obj = null;
                                break;
                            }
                            obj = list.get(i3);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId((Measurable) obj), "Content")) {
                                break;
                            }
                            i3++;
                        }
                        Measurable measurable3 = (Measurable) obj;
                        int iMo233roundToPx0680j_4 = measureScope2.mo233roundToPx0680j_4(SearchBarKt.getSearchBarVerticalPadding()) + this.$unconsumedInsets.getTop(measureScope2);
                        int iMo233roundToPx0680j_42 = measureScope2.mo233roundToPx0680j_4(SearchBarKt.getSearchBarVerticalPadding());
                        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(measurable.maxIntrinsicWidth(Constraints.m4497getMaxHeightimpl(j)), j);
                        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(measurable.minIntrinsicHeight(Constraints.m4498getMaxWidthimpl(j)), j);
                        int iRoundToInt = MathKt.roundToInt(Constraints.m4498getMaxWidthimpl(j) * 0.9f);
                        int iRoundToInt2 = MathKt.roundToInt(Constraints.m4497getMaxHeightimpl(j) * 0.9f);
                        BackEventCompat backEventCompat = (BackEventCompat) mutableState.getValue();
                        float floatValue = ((SnapshotMutableFloatStateImpl) this.$finalBackProgress).getFloatValue();
                        float f = 0.0f;
                        if (backEventCompat != null) {
                            if (Float.isNaN(floatValue)) {
                                f = 1.0f;
                            } else if (floatValue > 0.0f) {
                                f = fFloatValue / floatValue;
                            }
                        }
                        float f2 = f;
                        int iLerp = MathHelpersKt.lerp(f2, iM4509constrainWidthK40F9xA, iRoundToInt);
                        int i4 = iMo233roundToPx0680j_4 + iM4508constrainHeightK40F9xA;
                        int iLerp2 = MathHelpersKt.lerp(f2, i4, iRoundToInt2);
                        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
                        int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(j);
                        int iLerp3 = MathHelpersKt.lerp(fFloatValue, iLerp, iM4498getMaxWidthimpl);
                        int iLerp4 = MathHelpersKt.lerp(fFloatValue, iLerp2, iM4497getMaxHeightimpl2);
                        int iLerp5 = MathHelpersKt.lerp(fFloatValue, iMo233roundToPx0680j_4, 0);
                        int iLerp6 = MathHelpersKt.lerp(fFloatValue, 0, iMo233roundToPx0680j_42);
                        Placeable placeableMo3825measureBRTryo02 = measurable.mo3825measureBRTryo0(ConstraintsKt.Constraints(iLerp3, iM4498getMaxWidthimpl, iM4508constrainHeightK40F9xA, iM4508constrainHeightK40F9xA));
                        int width = placeableMo3825measureBRTryo02.getWidth();
                        Constraints.Companion.getClass();
                        Placeable placeableMo3825measureBRTryo03 = measurable2.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(width, iLerp4 - iLerp5));
                        if (measurable3 != null) {
                            if (Constraints.m4493getHasBoundedHeightimpl(j)) {
                                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j) - (i4 + iMo233roundToPx0680j_42);
                                if (iM4497getMaxHeightimpl < 0) {
                                    iM4497getMaxHeightimpl = 0;
                                }
                            } else {
                                iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
                            }
                            placeableMo3825measureBRTryo0 = measurable3.mo3825measureBRTryo0(ConstraintsKt.Constraints(width, width, 0, iM4497getMaxHeightimpl));
                        } else {
                            placeableMo3825measureBRTryo0 = null;
                        }
                        MutableState mutableState2 = this.$firstBackEvent;
                        SearchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0 searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0 = new SearchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0();
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$0 = j;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$1 = mutableState;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$2 = measureScope2;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$3 = fFloatValue;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$4 = f2;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$5 = mutableState2;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$6 = iLerp4;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$7 = placeableMo3825measureBRTryo03;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$8 = iLerp5;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$9 = placeableMo3825measureBRTryo02;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$10 = iMo233roundToPx0680j_4;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$11 = placeableMo3825measureBRTryo0;
                        searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0.f$12 = iLerp6;
                        VarHandle.storeStoreFence();
                        return MeasureScope.layout$default(measureScope2, width, iLerp4, null, searchBarKt$SearchBarLayout$2$1$$ExternalSyntheticLambda0, 4, null);
                    }
                    i2++;
                    measureScope2 = measureScope;
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            i++;
            measureScope2 = measureScope;
        }
        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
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
