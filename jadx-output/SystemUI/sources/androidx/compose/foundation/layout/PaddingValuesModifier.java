package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.internal.InlineClassHelperKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PaddingValuesModifier extends Modifier.Node implements LayoutModifierNode {
    private PaddingValues paddingValues;

    public PaddingValuesModifier(PaddingValues paddingValues) {
        this.paddingValues = paddingValues;
    }

    public final PaddingValues getPaddingValues() {
        return this.paddingValues;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public MeasureResult mo50measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        float fMo429calculateLeftPaddingu2uoSUM = this.paddingValues.mo429calculateLeftPaddingu2uoSUM(measureScope.getLayoutDirection());
        float fMo431calculateTopPaddingD9Ej5fM = this.paddingValues.mo431calculateTopPaddingD9Ej5fM();
        float fMo430calculateRightPaddingu2uoSUM = this.paddingValues.mo430calculateRightPaddingu2uoSUM(measureScope.getLayoutDirection());
        float fMo428calculateBottomPaddingD9Ej5fM = this.paddingValues.mo428calculateBottomPaddingD9Ej5fM();
        if (!((Dp.m4513compareTo0680j_4(fMo429calculateLeftPaddingu2uoSUM, Dp.m4514constructorimpl(0.0f)) >= 0) & (Dp.m4513compareTo0680j_4(fMo431calculateTopPaddingD9Ej5fM, Dp.m4514constructorimpl(0.0f)) >= 0) & (Dp.m4513compareTo0680j_4(fMo430calculateRightPaddingu2uoSUM, Dp.m4514constructorimpl(0.0f)) >= 0) & (Dp.m4513compareTo0680j_4(fMo428calculateBottomPaddingD9Ej5fM, Dp.m4514constructorimpl(0.0f)) >= 0))) {
            InlineClassHelperKt.throwIllegalArgumentException("Padding must be non-negative");
        }
        int iMo233roundToPx0680j_4 = measureScope.mo233roundToPx0680j_4(fMo429calculateLeftPaddingu2uoSUM);
        int iMo233roundToPx0680j_42 = measureScope.mo233roundToPx0680j_4(fMo430calculateRightPaddingu2uoSUM) + iMo233roundToPx0680j_4;
        int iMo233roundToPx0680j_43 = measureScope.mo233roundToPx0680j_4(fMo431calculateTopPaddingD9Ej5fM);
        int iMo233roundToPx0680j_44 = measureScope.mo233roundToPx0680j_4(fMo428calculateBottomPaddingD9Ej5fM) + iMo233roundToPx0680j_43;
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(ConstraintsKt.m4510offsetNN6EwU(-iMo233roundToPx0680j_42, -iMo233roundToPx0680j_44, j));
        int iM4509constrainWidthK40F9xA = ConstraintsKt.m4509constrainWidthK40F9xA(placeableMo3825measureBRTryo0.getWidth() + iMo233roundToPx0680j_42, j);
        int iM4508constrainHeightK40F9xA = ConstraintsKt.m4508constrainHeightK40F9xA(placeableMo3825measureBRTryo0.getHeight() + iMo233roundToPx0680j_44, j);
        PaddingValuesModifier$$ExternalSyntheticLambda0 paddingValuesModifier$$ExternalSyntheticLambda0 = new PaddingValuesModifier$$ExternalSyntheticLambda0();
        paddingValuesModifier$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        paddingValuesModifier$$ExternalSyntheticLambda0.f$1 = iMo233roundToPx0680j_4;
        paddingValuesModifier$$ExternalSyntheticLambda0.f$2 = iMo233roundToPx0680j_43;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4509constrainWidthK40F9xA, iM4508constrainHeightK40F9xA, null, paddingValuesModifier$$ExternalSyntheticLambda0, 4, null);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public /* bridge */ /* synthetic */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, intrinsicMeasurable, i);
    }

    public final void setPaddingValues(PaddingValues paddingValues) {
        this.paddingValues = paddingValues;
    }
}
