package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntRect;
import java.lang.invoke.VarHandle;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenRootElementProviderKt$LockscreenSceneLayout$3$1 implements MeasurePolicy {
    public /* synthetic */ boolean $isUdfpsSupported;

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
        boolean z = this.$isUdfpsSupported;
        if (list.size() != 6) {
            Path$$ExternalSyntheticBUOutline0.m$1("Check failed.");
            return null;
        }
        Measurable measurable = (Measurable) list.get(0);
        Measurable measurable2 = (Measurable) list.get(1);
        Measurable measurable3 = (Measurable) list.get(2);
        Measurable measurable4 = (Measurable) list.get(3);
        Measurable measurable5 = (Measurable) list.get(4);
        Measurable measurable6 = (Measurable) list.get(5);
        Constraints.Companion companion = Constraints.Companion;
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        companion.getClass();
        Placeable placeableMo3825measureBRTryo0 = measurable.mo3825measureBRTryo0(Constraints.Companion.m4505fixedWidthOenEA2s(iM4498getMaxWidthimpl));
        Placeable placeableMo3825measureBRTryo02 = measurable3.mo3825measureBRTryo0(Constraints.m4491copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null));
        LockIconAlignmentLines lockIconAlignmentLines = LockIconAlignmentLines.INSTANCE;
        IntRect intRect = new IntRect(placeableMo3825measureBRTryo02.get(lockIconAlignmentLines.getLeft()), placeableMo3825measureBRTryo02.get(lockIconAlignmentLines.getTop()), placeableMo3825measureBRTryo02.get(lockIconAlignmentLines.getRight()), placeableMo3825measureBRTryo02.get(lockIconAlignmentLines.getBottom()));
        Placeable placeableMo3825measureBRTryo03 = measurable4.mo3825measureBRTryo0(Constraints.Companion.m4505fixedWidthOenEA2s(Constraints.m4498getMaxWidthimpl(j)));
        int top = intRect.getTop() - placeableMo3825measureBRTryo0.getMeasuredHeight();
        int iM4497getMaxHeightimpl = Constraints.m4497getMaxHeightimpl(j) - intRect.getBottom();
        if (z) {
            iM4497getMaxHeightimpl -= placeableMo3825measureBRTryo03.getMeasuredHeight();
        } else {
            top -= placeableMo3825measureBRTryo03.getMeasuredHeight();
        }
        int iM4498getMaxWidthimpl2 = Constraints.m4498getMaxWidthimpl(j);
        if (iM4498getMaxWidthimpl2 < 0) {
            iM4498getMaxWidthimpl2 = 0;
        }
        if (top < 0) {
            top = 0;
        }
        Placeable placeableMo3825measureBRTryo04 = measurable2.mo3825measureBRTryo0(ConstraintsKt.Constraints(0, iM4498getMaxWidthimpl2, 0, top));
        int iM4498getMaxWidthimpl3 = Constraints.m4498getMaxWidthimpl(j);
        if (iM4498getMaxWidthimpl3 < 0) {
            iM4498getMaxWidthimpl3 = 0;
        }
        if (iM4497getMaxHeightimpl < 0) {
            iM4497getMaxHeightimpl = 0;
        }
        Placeable placeableMo3825measureBRTryo05 = measurable5.mo3825measureBRTryo0(ConstraintsKt.Constraints(0, iM4498getMaxWidthimpl3, 0, iM4497getMaxHeightimpl));
        Placeable placeableMo3825measureBRTryo06 = measurable6.mo3825measureBRTryo0(j);
        int iM4498getMaxWidthimpl4 = Constraints.m4498getMaxWidthimpl(j);
        int iM4497getMaxHeightimpl2 = Constraints.m4497getMaxHeightimpl(j);
        LockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0 lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0 = new LockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0();
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$0 = placeableMo3825measureBRTryo0;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$1 = placeableMo3825measureBRTryo04;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$2 = placeableMo3825measureBRTryo02;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$3 = intRect;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$4 = z;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$5 = placeableMo3825measureBRTryo03;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$6 = placeableMo3825measureBRTryo05;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$7 = j;
        lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0.f$8 = placeableMo3825measureBRTryo06;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl4, iM4497getMaxHeightimpl2, null, lockscreenRootElementProviderKt$LockscreenSceneLayout$3$1$$ExternalSyntheticLambda0, 4, null);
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
