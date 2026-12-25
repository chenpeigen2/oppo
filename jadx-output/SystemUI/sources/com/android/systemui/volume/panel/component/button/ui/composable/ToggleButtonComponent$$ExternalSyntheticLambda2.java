package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ToggleButtonComponent$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ ButtonViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ButtonViewModel buttonViewModel = this.f$0;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4080getSwitcho7Vup1c());
        if (buttonViewModel.getStateDescription() == null) {
            SemanticsPropertiesKt.setToggleableState(semanticsPropertyReceiver, buttonViewModel.isActive ? ToggleableState.On : ToggleableState.Off);
        } else {
            SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, buttonViewModel.getStateDescription());
        }
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, buttonViewModel.getLabel());
        return Unit.INSTANCE;
    }
}
