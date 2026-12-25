package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda47 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        Function3 function3 = this.f$3;
        int i = this.f$4;
        ((Integer) obj2).getClass();
        CommunalHubKt.ToolbarButton(RecomposeScopeImplKt.updateChangedFlags(i | 1), (Composer) obj, modifier, function0, function3, z);
        return Unit.INSTANCE;
    }
}
