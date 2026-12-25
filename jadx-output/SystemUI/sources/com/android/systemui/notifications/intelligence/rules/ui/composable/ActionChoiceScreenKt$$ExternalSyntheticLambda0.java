package com.android.systemui.notifications.intelligence.rules.ui.composable;

import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ActionChoiceScreenKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ RulesScreenViewState.EditField.Action f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        RulesScreenViewState.EditField.Action action = this.f$0;
        Function0 function0 = this.f$1;
        action.getOnActionSaved().invoke((ActionModel) obj);
        function0.invoke();
        return Unit.INSTANCE;
    }
}
