package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScrimContainerKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        boolean z = this.f$1;
        Function2 function2 = this.f$2;
        Function2 function22 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        ScrimContainerKt.ScrimContainer(modifier, z, function2, function22, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
