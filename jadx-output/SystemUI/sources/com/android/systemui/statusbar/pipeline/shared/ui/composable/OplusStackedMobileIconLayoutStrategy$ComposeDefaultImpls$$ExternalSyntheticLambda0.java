package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import com.android.systemui.statusbar.pipeline.shared.ui.composable.OplusStackedMobileIconLayoutStrategy;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusStackedMobileIconLayoutStrategy$ComposeDefaultImpls$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ DualSim f$0;
    public /* synthetic */ OplusStackedMobileIconViewModel f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ OplusStackedMobileIconLayoutStrategy f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        DualSim dualSim = this.f$0;
        OplusStackedMobileIconViewModel oplusStackedMobileIconViewModel = this.f$1;
        long j = this.f$2;
        String str = this.f$3;
        Modifier modifier = this.f$4;
        OplusStackedMobileIconLayoutStrategy oplusStackedMobileIconLayoutStrategy = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).intValue();
        OplusStackedMobileIconLayoutStrategy.ComposeDefaultImpls.m6839SignalIcon$defaultFU0evQE(dualSim, oplusStackedMobileIconViewModel, j, str, modifier, oplusStackedMobileIconLayoutStrategy, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
