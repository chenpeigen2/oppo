package com.android.compose.dialog;

import androidx.compose.runtime.tooling.ComposeStackTraceBuilder$$ExternalSyntheticOutline0;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AlertDialogContentKt$AlertDialogButtons$2$1 implements MeasurePolicy {
    public static final AlertDialogContentKt$AlertDialogButtons$2$1 INSTANCE = new AlertDialogContentKt$AlertDialogButtons$2$1();

    public static final int measure_3p2s80s$height(Placeable placeable) {
        if (placeable != null) {
            return placeable.getHeight();
        }
        return 0;
    }

    public static final void measure_3p2s80s$lambda$4$place(Placeable placeable, Placeable.PlacementScope placementScope, int i, Ref$IntRef ref$IntRef) {
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, i - placeable.getWidth(), ref$IntRef.element, 0.0f, 4, null);
        ref$IntRef.element = placeable.getHeight() + ref$IntRef.element;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ /* synthetic */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [T, androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r7v5, types: [T, androidx.compose.ui.layout.Placeable] */
    /* JADX WARN: Type inference failed for: r7v6, types: [T, androidx.compose.ui.layout.Placeable] */
    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* renamed from: measure-3p2s80s */
    public final MeasureResult mo33measure3p2s80s(MeasureScope measureScope, List list, long j) {
        if (!Constraints.m4494getHasBoundedWidthimpl(j)) {
            Path$$ExternalSyntheticBUOutline0.m$1("AlertDialogButtons should not be composed in an horizontally scrollable layout");
            return null;
        }
        int iM4498getMaxWidthimpl = Constraints.m4498getMaxWidthimpl(j);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = (Measurable) list.get(i);
            Object layoutId = LayoutIdKt.getLayoutId(measurable);
            if (Intrinsics.areEqual(layoutId, "positive")) {
                ref$ObjectRef.element = measurable.mo3825measureBRTryo0(j);
            } else if (Intrinsics.areEqual(layoutId, "negative")) {
                ref$ObjectRef2.element = measurable.mo3825measureBRTryo0(j);
            } else {
                if (!Intrinsics.areEqual(layoutId, "neutral")) {
                    Path$$ExternalSyntheticBUOutline0.m$1(ComposeStackTraceBuilder$$ExternalSyntheticOutline0.m(layoutId, "Unexpected layoutId="));
                    return null;
                }
                ref$ObjectRef3.element = measurable.mo3825measureBRTryo0(j);
            }
        }
        float fMo239toPx0680j_4 = measureScope.mo239toPx0680j_4(Dp.m4514constructorimpl(8.0f));
        float size2 = (list.size() - 1) * fMo239toPx0680j_4;
        Placeable placeable = (Placeable) ref$ObjectRef.element;
        int width = placeable != null ? placeable.getWidth() : 0;
        Placeable placeable2 = (Placeable) ref$ObjectRef2.element;
        int width2 = (placeable2 != null ? placeable2.getWidth() : 0) + width;
        float width3 = (((Placeable) ref$ObjectRef3.element) != null ? r15.getWidth() : 0) + width2 + size2;
        float f = iM4498getMaxWidthimpl;
        T t = ref$ObjectRef.element;
        if (width3 > f) {
            int iMeasure_3p2s80s$height = measure_3p2s80s$height((Placeable) ref$ObjectRef3.element) + measure_3p2s80s$height((Placeable) ref$ObjectRef2.element) + measure_3p2s80s$height((Placeable) t);
            AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1 alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1 = new AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1();
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$0 = ref$ObjectRef;
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$1 = ref$ObjectRef2;
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$2 = ref$ObjectRef3;
            alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1.f$3 = iM4498getMaxWidthimpl;
            VarHandle.storeStoreFence();
            return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iMeasure_3p2s80s$height, null, alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda1, 4, null);
        }
        int iMax = Math.max(measure_3p2s80s$height((Placeable) t), Math.max(measure_3p2s80s$height((Placeable) ref$ObjectRef2.element), measure_3p2s80s$height((Placeable) ref$ObjectRef3.element)));
        AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0 alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0 = new AlertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0();
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef2;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$2 = ref$ObjectRef3;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$3 = iM4498getMaxWidthimpl;
        alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0.f$4 = fMo239toPx0680j_4;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, iM4498getMaxWidthimpl, iMax, null, alertDialogContentKt$AlertDialogButtons$2$1$$ExternalSyntheticLambda0, 4, null);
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
