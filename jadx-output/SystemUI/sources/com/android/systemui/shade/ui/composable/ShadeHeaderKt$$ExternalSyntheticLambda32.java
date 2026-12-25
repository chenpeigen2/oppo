package com.android.systemui.shade.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda32 implements Function2 {
    public /* synthetic */ ShadeHeaderViewModel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$0;
        int i = this.f$1;
        long j = this.f$2;
        long j2 = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).intValue();
        ShadeHeaderKt.m6677CarrierTextWithSubscriptionId9z6LAg8(shadeHeaderViewModel, i, j, j2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
