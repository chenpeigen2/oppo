package com.android.systemui.grid.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function7;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SpannedGridsKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ int f$0;
    public /* synthetic */ float f$1;
    public /* synthetic */ float f$2;
    public /* synthetic */ List f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ Function1 f$6;
    public /* synthetic */ Function7 f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f$0;
        float f = this.f$1;
        float f2 = this.f$2;
        List list = this.f$3;
        boolean z = this.f$4;
        Modifier modifier = this.f$5;
        Function1 function1 = this.f$6;
        Function7 function7 = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).getClass();
        SpannedGridsKt.m5785SpannedGrideWuZFaY(i, f, f2, list, z, modifier, function1, function7, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
