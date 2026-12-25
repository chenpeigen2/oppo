package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusStackedMobileIconKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ StackedMobileIconViewModel f$0;
    public /* synthetic */ OplusStackedMobileIconViewModel f$1;
    public /* synthetic */ OplusStackedMobileIconLayoutStrategyFactory f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ FontFamily f$4;
    public /* synthetic */ FontWeight f$5;
    public /* synthetic */ FontFamily f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        StackedMobileIconViewModel stackedMobileIconViewModel = this.f$0;
        OplusStackedMobileIconViewModel oplusStackedMobileIconViewModel = this.f$1;
        OplusStackedMobileIconLayoutStrategyFactory oplusStackedMobileIconLayoutStrategyFactory = this.f$2;
        Modifier modifier = this.f$3;
        FontFamily fontFamily = this.f$4;
        FontWeight fontWeight = this.f$5;
        FontFamily fontFamily2 = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        OplusStackedMobileIconKt.OplusStackedMobileIcon(stackedMobileIconViewModel, oplusStackedMobileIconViewModel, oplusStackedMobileIconLayoutStrategyFactory, modifier, fontFamily, fontWeight, fontFamily2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
