package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActionKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ActionModel f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ActionModel actionModel = this.f$0;
        Function1 function1 = this.f$1;
        Function1 function12 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        ActionKt.EditableAction(actionModel, function1, function12, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
