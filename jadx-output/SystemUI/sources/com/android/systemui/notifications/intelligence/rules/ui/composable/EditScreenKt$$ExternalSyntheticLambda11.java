package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditScreenKt$$ExternalSyntheticLambda11 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ EditScreenKt$EditScreen$selectionHandler$1 f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ Function1 f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        EditScreenKt$EditScreen$selectionHandler$1 editScreenKt$EditScreen$selectionHandler$1 = this.f$1;
        Function0 function0 = this.f$2;
        Function1 function1 = this.f$3;
        Function3 function3 = this.f$4;
        Function1 function12 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        EditScreenKt.SelectedItems(list, editScreenKt$EditScreen$selectionHandler$1, function0, function1, function3, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
