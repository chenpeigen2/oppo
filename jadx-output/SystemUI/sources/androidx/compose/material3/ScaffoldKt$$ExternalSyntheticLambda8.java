package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.material3.FabPosition;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScaffoldKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ WindowInsets f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ ScaffoldKt$ScaffoldLayout$contentPadding$1$1 f$6;
    public /* synthetic */ Function2 f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMo233roundToPx0680j_4;
        int iMo233roundToPx0680j_42;
        int i;
        FabPlacement fabPlacement;
        WindowInsets windowInsets;
        Integer numValueOf;
        int iIntValue;
        int iMo233roundToPx0680j_43;
        WindowInsets windowInsets2 = this.f$0;
        Function2 function2 = this.f$1;
        Function2 function22 = this.f$2;
        Function2 function23 = this.f$3;
        int i2 = this.f$4;
        Function2 function24 = this.f$5;
        ScaffoldKt$ScaffoldLayout$contentPadding$1$1 scaffoldKt$ScaffoldLayout$contentPadding$1$1 = this.f$6;
        Function2 function25 = this.f$7;
        SubcomposeMeasureScope subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
        Constraints constraints = (Constraints) obj2;
        float f = ScaffoldKt.FabSpacing;
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(constraints.value);
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(constraints.value);
        long jM4491copyZbe2FdA$default = Constraints.m4491copyZbe2FdA$default(constraints.value, 0, 0, 0, 0, 10, null);
        int left = windowInsets2.getLeft(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection());
        int right = windowInsets2.getRight(subcomposeMeasureScope, subcomposeMeasureScope.getLayoutDirection());
        int bottom = windowInsets2.getBottom(subcomposeMeasureScope);
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.TopBar, function2))).mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
        int i3 = (-left) - right;
        int i4 = -bottom;
        Placeable placeableMo3825measureBRTryo02 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Snackbar, function22))).mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(i3, i4, jM4491copyZbe2FdA$default));
        Placeable placeableMo3825measureBRTryo03 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.Fab, function23))).mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(i3, i4, jM4491copyZbe2FdA$default));
        if (placeableMo3825measureBRTryo03.getWidth() == 0 && placeableMo3825measureBRTryo03.getHeight() == 0) {
            fabPlacement = null;
        } else {
            int width = placeableMo3825measureBRTryo03.getWidth();
            int height = placeableMo3825measureBRTryo03.getHeight();
            FabPosition.Companion companion = FabPosition.Companion;
            if (i2 == companion.m1261getStartERTFSPs()) {
                if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                    iMo233roundToPx0680j_4 = subcomposeMeasureScope.mo233roundToPx0680j_4(f);
                    i = iMo233roundToPx0680j_4 + left;
                } else {
                    iMo233roundToPx0680j_42 = subcomposeMeasureScope.mo233roundToPx0680j_4(f);
                    i = ((iM4498getMaxWidthimpl - iMo233roundToPx0680j_42) - width) - right;
                }
            } else if (i2 != companion.m1259getEndERTFSPs() && i2 != companion.m1260getEndOverlayERTFSPs()) {
                i = (((iM4498getMaxWidthimpl - width) + left) - right) / 2;
            } else if (subcomposeMeasureScope.getLayoutDirection() == LayoutDirection.Ltr) {
                iMo233roundToPx0680j_42 = subcomposeMeasureScope.mo233roundToPx0680j_4(f);
                i = ((iM4498getMaxWidthimpl - iMo233roundToPx0680j_42) - width) - right;
            } else {
                iMo233roundToPx0680j_4 = subcomposeMeasureScope.mo233roundToPx0680j_4(f);
                i = iMo233roundToPx0680j_4 + left;
            }
            fabPlacement = new FabPlacement();
            fabPlacement.left = i;
            fabPlacement.width = width;
            fabPlacement.height = height;
            VarHandle.storeStoreFence();
        }
        Placeable placeableMo3825measureBRTryo04 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.BottomBar, function24))).mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
        int i5 = 0;
        boolean z = placeableMo3825measureBRTryo04.getWidth() == 0 && placeableMo3825measureBRTryo04.getHeight() == 0;
        if (fabPlacement != null) {
            if (z || i2 == FabPosition.Companion.m1260getEndOverlayERTFSPs()) {
                windowInsets = windowInsets2;
                iMo233roundToPx0680j_43 = subcomposeMeasureScope.mo233roundToPx0680j_4(f) + fabPlacement.getHeight() + windowInsets.getBottom(subcomposeMeasureScope);
            } else {
                iMo233roundToPx0680j_43 = subcomposeMeasureScope.mo233roundToPx0680j_4(f) + fabPlacement.getHeight() + placeableMo3825measureBRTryo04.getHeight();
                windowInsets = windowInsets2;
            }
            numValueOf = Integer.valueOf(iMo233roundToPx0680j_43);
        } else {
            windowInsets = windowInsets2;
            numValueOf = null;
        }
        int height2 = placeableMo3825measureBRTryo02.getHeight();
        if (height2 != 0) {
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                Integer numValueOf2 = Integer.valueOf(placeableMo3825measureBRTryo04.getHeight());
                if (z) {
                    numValueOf2 = null;
                }
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : windowInsets.getBottom(subcomposeMeasureScope);
            }
            i5 = iIntValue + height2;
        }
        PaddingValues paddingValuesAsPaddingValues = WindowInsetsKt.asPaddingValues(windowInsets, subcomposeMeasureScope);
        Integer num = numValueOf;
        scaffoldKt$ScaffoldLayout$contentPadding$1$1.setPaddingHolder(PaddingKt.m461PaddingValuesa9UjIt4(PaddingKt.calculateStartPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), (placeableMo3825measureBRTryo0.getWidth() == 0 && placeableMo3825measureBRTryo0.getHeight() == 0) ? paddingValuesAsPaddingValues.mo431calculateTopPaddingD9Ej5fM() : subcomposeMeasureScope.mo236toDpu2uoSUM(placeableMo3825measureBRTryo0.getHeight()), PaddingKt.calculateEndPadding(paddingValuesAsPaddingValues, subcomposeMeasureScope.getLayoutDirection()), z ? paddingValuesAsPaddingValues.mo428calculateBottomPaddingD9Ej5fM() : subcomposeMeasureScope.mo236toDpu2uoSUM(placeableMo3825measureBRTryo04.getHeight())));
        Placeable placeableMo3825measureBRTryo05 = ((Measurable) CollectionsKt___CollectionsKt.first((List) subcomposeMeasureScope.subcompose(ScaffoldLayoutContent.MainContent, function25))).mo3825measureBRTryo0(jM4491copyZbe2FdA$default);
        ScaffoldKt$$ExternalSyntheticLambda10 scaffoldKt$$ExternalSyntheticLambda10 = new ScaffoldKt$$ExternalSyntheticLambda10();
        scaffoldKt$$ExternalSyntheticLambda10.f$0 = placeableMo3825measureBRTryo05;
        scaffoldKt$$ExternalSyntheticLambda10.f$1 = placeableMo3825measureBRTryo0;
        scaffoldKt$$ExternalSyntheticLambda10.f$2 = placeableMo3825measureBRTryo02;
        scaffoldKt$$ExternalSyntheticLambda10.f$3 = iM4498getMaxWidthimpl;
        scaffoldKt$$ExternalSyntheticLambda10.f$4 = windowInsets;
        scaffoldKt$$ExternalSyntheticLambda10.f$5 = subcomposeMeasureScope;
        scaffoldKt$$ExternalSyntheticLambda10.f$6 = iM4497getMaxHeightimpl;
        scaffoldKt$$ExternalSyntheticLambda10.f$7 = i5;
        scaffoldKt$$ExternalSyntheticLambda10.f$8 = placeableMo3825measureBRTryo04;
        scaffoldKt$$ExternalSyntheticLambda10.f$9 = fabPlacement;
        scaffoldKt$$ExternalSyntheticLambda10.f$10 = placeableMo3825measureBRTryo03;
        scaffoldKt$$ExternalSyntheticLambda10.f$11 = num;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(subcomposeMeasureScope, iM4498getMaxWidthimpl, iM4497getMaxHeightimpl, null, scaffoldKt$$ExternalSyntheticLambda10, 4, null);
    }
}
