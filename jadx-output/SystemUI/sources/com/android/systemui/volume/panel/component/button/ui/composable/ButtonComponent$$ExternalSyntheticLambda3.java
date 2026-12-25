package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ButtonComponent$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ ButtonViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ButtonViewModel buttonViewModel = this.f$0;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4074getButtono7Vup1c());
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, buttonViewModel.getLabel());
        String stateDescription = buttonViewModel.getStateDescription();
        if (stateDescription != null) {
            SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, stateDescription);
        }
        return Unit.INSTANCE;
    }
}
