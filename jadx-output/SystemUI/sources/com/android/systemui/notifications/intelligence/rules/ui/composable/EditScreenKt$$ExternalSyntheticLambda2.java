package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ BoxScope f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BoxScope boxScope = this.f$0;
        List list = this.f$1;
        Function1 function1 = this.f$2;
        Function1 function12 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        EditScreenKt.FloatingSaveButton(boxScope, list, function1, function12, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
