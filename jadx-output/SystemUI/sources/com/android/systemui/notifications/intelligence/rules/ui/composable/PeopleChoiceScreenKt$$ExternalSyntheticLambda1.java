package com.android.systemui.notifications.intelligence.rules.ui.composable;

import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleChoiceScreenKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ RulesScreenViewState.EditField.People f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0.getOnPeopleSaved().invoke((List) obj);
        return Unit.INSTANCE;
    }
}
