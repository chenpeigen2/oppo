package com.android.systemui.biometrics.ui.view;

import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CredentialPinPadKt$CredentialPinPad$1$1 implements MeasurePolicy {
    public static final CredentialPinPadKt$CredentialPinPad$1$1 INSTANCE = new CredentialPinPadKt$CredentialPinPad$1$1();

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
        Placeable placeableMo3825measureBRTryo0 = ((Measurable) CollectionsKt___CollectionsKt.first(list)).mo3825measureBRTryo0(ConstraintsKt.Constraints(0, Integer.MAX_VALUE, 0, Integer.MAX_VALUE));
        float fMin = Float.min(placeableMo3825measureBRTryo0.getWidth() > Constraints.m4498getMaxWidthimpl(j) ? Constraints.m4498getMaxWidthimpl(j) / placeableMo3825measureBRTryo0.getWidth() : 1.0f, placeableMo3825measureBRTryo0.getHeight() > Constraints.m4497getMaxHeightimpl(j) ? Constraints.m4497getMaxHeightimpl(j) / placeableMo3825measureBRTryo0.getHeight() : 1.0f);
        int width = (int) (placeableMo3825measureBRTryo0.getWidth() * fMin);
        int height = (int) (placeableMo3825measureBRTryo0.getHeight() * fMin);
        CredentialPinPadKt$CredentialPinPad$1$1$$ExternalSyntheticLambda1 credentialPinPadKt$CredentialPinPad$1$1$$ExternalSyntheticLambda1 = new CredentialPinPadKt$CredentialPinPad$1$1$$ExternalSyntheticLambda1();
        credentialPinPadKt$CredentialPinPad$1$1$$ExternalSyntheticLambda1.f$0 = placeableMo3825measureBRTryo0;
        credentialPinPadKt$CredentialPinPad$1$1$$ExternalSyntheticLambda1.f$1 = fMin;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, width, height, null, credentialPinPadKt$CredentialPinPad$1$1$$ExternalSyntheticLambda1, 4, null);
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
