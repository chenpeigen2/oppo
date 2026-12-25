package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.BackEventProgress;
import androidx.compose.material3.internal.BackHandlerKt;
import androidx.compose.material3.internal.MutableWindowInsets;
import androidx.compose.material3.internal.PredictiveBack;
import androidx.compose.runtime.MutableState;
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
public final class SearchBarKt$FullScreenSearchBarLayout$2$1 implements MeasurePolicy {
    public /* synthetic */ MutableState $firstInProgressValue;
    public /* synthetic */ PaddingValues $inputFieldPadding;
    public /* synthetic */ boolean $isContained;
    public /* synthetic */ MutableState $lastInProgressValue;
    public /* synthetic */ SearchBarState $state;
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
        float fTransform;
        int i;
        MeasureScope measureScope2 = measureScope;
        List list2 = list;
        PaddingValues paddingValues = this.$inputFieldPadding;
        boolean z = this.$isContained;
        MutableState mutableState = this.$lastInProgressValue;
        BackEventProgress.InProgress inProgress = (BackEventProgress.InProgress) mutableState.getValue();
        if (inProgress == null) {
            fTransform = 0.0f;
        } else {
            PredictiveBack predictiveBack = PredictiveBack.INSTANCE;
            float progress = inProgress.getProgress();
            predictiveBack.getClass();
            fTransform = BackHandlerKt.PredictiveBackEasing.transform(progress);
        }
        SearchBarState searchBarState = this.$state;
        int width = SearchBarKt.getCollapsedBounds(searchBarState).getWidth();
        Integer numValueOf = Integer.valueOf(width);
        if (width == 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : measureScope2.mo233roundToPx0680j_4(SearchBarKt.getSearchBarMinWidth());
        int height = SearchBarKt.getCollapsedBounds(searchBarState).getHeight();
        Integer numValueOf2 = height != 0 ? Integer.valueOf(height) : null;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : measureScope2.mo233roundToPx0680j_4(SearchBarDefaults.INSTANCE.m1570getInputFieldHeightD9Ej5fM());
        int iRoundToInt = MathKt.roundToInt(Constraints.m4498getMaxWidthimpl(j) * 0.9f);
        if (iRoundToInt < iIntValue) {
            iRoundToInt = iIntValue;
        }
        int iRoundToInt2 = MathKt.roundToInt(Constraints.m4497getMaxHeightimpl(j) * 0.9f);
        if (iRoundToInt2 < iIntValue2) {
            iRoundToInt2 = iIntValue2;
        }
        int iLerp = MathHelpersKt.lerp(fTransform, Constraints.m4498getMaxWidthimpl(j), iRoundToInt);
        int iLerp2 = MathHelpersKt.lerp(fTransform, Constraints.m4497getMaxHeightimpl(j), iRoundToInt2);
        if (z) {
            i = iRoundToInt2;
        } else {
            i = iRoundToInt2;
            iLerp = ConstraintsKt.m4509constrainWidthK40F9xA(MathHelpersKt.lerp(searchBarState.getProgress(), iIntValue, iLerp), j);
            iLerp2 = ConstraintsKt.m4508constrainHeightK40F9xA(MathHelpersKt.lerp(searchBarState.getProgress(), iIntValue2, iLerp2), j);
        }
        int size = list2.size();
        int i2 = iRoundToInt;
        int i3 = 0;
        while (i3 < size) {
            int i4 = i3;
            Measurable measurable = (Measurable) list2.get(i3);
            int i5 = size;
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "Surface")) {
                Constraints.Companion.getClass();
                Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(iLerp, iLerp2));
                int iLerp3 = MathHelpersKt.lerp(((Number) searchBarState.getAnimatable$material3().getValue()).floatValue(), iIntValue, (iLerp - measureScope2.mo233roundToPx0680j_4(PaddingKt.calculateStartPadding(paddingValues, measureScope2.getLayoutDirection()))) - measureScope2.mo233roundToPx0680j_4(PaddingKt.calculateEndPadding(paddingValues, measureScope2.getLayoutDirection())));
                List list3 = list2;
                int size2 = list3.size();
                int i6 = 0;
                while (i6 < size2) {
                    Measurable measurable2 = (Measurable) list2.get(i6);
                    List list4 = list3;
                    int i7 = size2;
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "InputField")) {
                        Constraints.Companion.getClass();
                        Placeable placeableMo3825measureBRTryo02 = measurable2.mo3825measureBRTryo0(Constraints.Companion.m4504fixedJhjzzOo(iLerp3, iIntValue2));
                        int top = this.$unconsumedInsets.getTop(measureScope2) + (z ? measureScope2.mo233roundToPx0680j_4(SearchBarKt.getAppBarWithSearchVerticalPadding()) : measureScope2.mo233roundToPx0680j_4(SearchBarKt.getSearchBarVerticalPadding()));
                        int iLerp4 = MathHelpersKt.lerp(Math.min(searchBarState.getProgress(), 1.0f - fTransform), 0, top);
                        int iMo233roundToPx0680j_4 = z ? measureScope2.mo233roundToPx0680j_4(SearchBarKt.getSearchBarVerticalPadding()) : MathHelpersKt.lerp(searchBarState.getProgress(), 0, measureScope2.mo233roundToPx0680j_4(SearchBarKt.getSearchBarVerticalPadding()));
                        int height2 = placeableMo3825measureBRTryo02.getHeight() + iLerp4 + iMo233roundToPx0680j_4;
                        int size3 = list4.size();
                        int i8 = 0;
                        while (i8 < size3) {
                            int i9 = i8;
                            Measurable measurable3 = (Measurable) list2.get(i8);
                            int i10 = height2;
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "Content")) {
                                int i11 = iLerp2 - i10;
                                if (i11 < 0) {
                                    i11 = 0;
                                }
                                int i12 = iMo233roundToPx0680j_4;
                                Placeable placeableMo3825measureBRTryo03 = measurable3.mo3825measureBRTryo0(ConstraintsKt.Constraints(iLerp, iLerp, 0, i11));
                                int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
                                int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j);
                                MutableState mutableState2 = this.$firstInProgressValue;
                                SearchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0 searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0 = new SearchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0();
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$0 = mutableState;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$1 = fTransform;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$2 = z;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$3 = searchBarState;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$4 = iLerp;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$5 = placeableMo3825measureBRTryo0;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$6 = placeableMo3825measureBRTryo02;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$7 = iLerp4;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$8 = placeableMo3825measureBRTryo03;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$9 = i12;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$10 = j;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$11 = i2;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$12 = mutableState2;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$13 = i;
                                searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0.f$14 = top;
                                VarHandle.storeStoreFence();
                                return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, null, searchBarKt$FullScreenSearchBarLayout$2$1$$ExternalSyntheticLambda0, 4, null);
                            }
                            list2 = list;
                            i8 = i9 + 1;
                            height2 = i10;
                        }
                        throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
                    }
                    i6++;
                    measureScope2 = measureScope;
                    list2 = list;
                    list3 = list4;
                    size2 = i7;
                }
                throw DropdownMenuItemMeasurePolicy$$ExternalSyntheticOutline0.m("Collection contains no element matching the predicate.");
            }
            i3 = i4 + 1;
            measureScope2 = measureScope;
            list2 = list;
            size = i5;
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
