package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import androidx.compose.foundation.text.input.TextFieldState;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NotificationRuleFreeformTextCreationViewModel {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        NotificationRuleFreeformTextCreationViewModel create(Function1 function1);
    }

    Object createDraftRuleFromFreeformText(Continuation continuation);

    TextFieldState getEnteredText();

    ActionModel getSelectedAction();

    void setSelectedAction(ActionModel actionModel);
}
