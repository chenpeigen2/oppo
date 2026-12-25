package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ SelectionHandler f$2;
    public /* synthetic */ Function3 f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f$0;
        boolean z = this.f$1;
        SelectionHandler selectionHandler = this.f$2;
        Function3 function3 = this.f$3;
        Function1 function1 = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).intValue();
        EditScreenKt.Item(obj3, z, selectionHandler, function3, function1, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
