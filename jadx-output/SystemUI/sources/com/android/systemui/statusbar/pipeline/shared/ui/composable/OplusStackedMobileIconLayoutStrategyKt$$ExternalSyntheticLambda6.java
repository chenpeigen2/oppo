package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import com.android.systemui.statusbar.pipeline.ui.viewmodel.OplusStackedMobileIconViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusStackedMobileIconLayoutStrategyKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ OplusStackedMobileIconViewModel f$1;
    public /* synthetic */ long f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ FontFamily f$4;
    public /* synthetic */ FontWeight f$5;
    public /* synthetic */ OplusStackedMobileIconDimensions f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        OplusStackedMobileIconViewModel oplusStackedMobileIconViewModel = this.f$1;
        long j = this.f$2;
        Modifier modifier = this.f$3;
        FontFamily fontFamily = this.f$4;
        FontWeight fontWeight = this.f$5;
        OplusStackedMobileIconDimensions oplusStackedMobileIconDimensions = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        OplusStackedMobileIconLayoutStrategyKt.m6841RoamingTextTgFrcIs(z, oplusStackedMobileIconViewModel, j, modifier, fontFamily, fontWeight, oplusStackedMobileIconDimensions, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
