package com.oplus.systemui.plugins.qs.customize.view.deformation;

import android.widget.FrameLayout;
import com.oplus.systemui.plugins.qs.CellCalculatorManager;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class DeformationFrameLayout$$ExternalSyntheticLambda8 implements Function1 {
    public /* synthetic */ DeformationFrameLayout f$0;
    public /* synthetic */ CellCalculatorManager.LayoutConstraint f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DeformationFrameLayout deformationFrameLayout = this.f$0;
        CellCalculatorManager.LayoutConstraint layoutConstraint = this.f$1;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) obj;
        DeformationFrameLayout.Companion companion = DeformationFrameLayout.Companion;
        int i = layoutParams.topMargin;
        int layoutMarginTop = layoutConstraint.getLayoutMarginTop() + deformationFrameLayout.removeMarginTop;
        layoutParams.topMargin = layoutMarginTop;
        return Boolean.valueOf(i != layoutMarginTop);
    }
}
