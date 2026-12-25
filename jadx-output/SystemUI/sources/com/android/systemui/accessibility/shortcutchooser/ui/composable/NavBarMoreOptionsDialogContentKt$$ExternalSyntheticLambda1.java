package com.android.systemui.accessibility.shortcutchooser.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NavBarMoreOptionsDialogContentKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        String str = this.f$1;
        Function0 function0 = this.f$2;
        Function1 function1 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        NavBarMoreOptionsDialogContentKt.NavBarMoreOptionsDialogContent(list, str, function0, function1, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
