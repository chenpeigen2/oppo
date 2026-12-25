package com.android.systemui.statusbar.pipeline.battery.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class BatteryWithEstimateKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ BatteryViewModel.Factory f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BatteryViewModel.Factory factory = this.f$0;
        Function0 function0 = this.f$1;
        long j = this.f$2;
        boolean z = this.f$3;
        Modifier modifier = this.f$4;
        boolean z2 = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).intValue();
        BatteryWithEstimateKt.m6790BatteryWithEstimateFU0evQE(factory, function0, j, z, modifier, z2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
