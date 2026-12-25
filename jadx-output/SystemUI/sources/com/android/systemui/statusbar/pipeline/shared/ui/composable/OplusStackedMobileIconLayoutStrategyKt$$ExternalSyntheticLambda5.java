package com.android.systemui.statusbar.pipeline.shared.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class OplusStackedMobileIconLayoutStrategyKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ FontFamily f$3;
    public /* synthetic */ FontWeight f$4;
    public /* synthetic */ String f$5;
    public /* synthetic */ long f$6;
    public /* synthetic */ long f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ String f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        long j = this.f$1;
        Modifier modifier = this.f$2;
        FontFamily fontFamily = this.f$3;
        FontWeight fontWeight = this.f$4;
        String str2 = this.f$5;
        long j2 = this.f$6;
        long j3 = this.f$7;
        float f = this.f$8;
        String str3 = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).intValue();
        OplusStackedMobileIconLayoutStrategyKt.m6842StackedMobileTextwW3Lq_U(str, j, modifier, fontFamily, fontWeight, str2, j2, j3, f, str3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
