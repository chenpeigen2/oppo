package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHighlightChipKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ long f$2;
    public /* synthetic */ long f$3;
    public /* synthetic */ Arrangement.Horizontal f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Function0 f$7;
    public /* synthetic */ Modifier f$8;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        long j = this.f$1;
        long j2 = this.f$2;
        long j3 = this.f$3;
        Arrangement.Horizontal horizontal = this.f$4;
        boolean z = this.f$5;
        boolean z2 = this.f$6;
        Function0 function0 = this.f$7;
        Modifier modifier2 = this.f$8;
        Function3 function3 = this.f$9;
        int i = this.f$10;
        int i2 = this.f$11;
        ((Integer) obj2).intValue();
        ShadeHighlightChipKt.m6679ShadeHighlightChipRbDyVQ(modifier, j, j2, j3, horizontal, z, z2, function0, modifier2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
