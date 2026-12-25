package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RadioButtonGroupKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ RadioButtonGroupItem f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        RadioButtonGroupItem radioButtonGroupItem = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4079getRadioButtono7Vup1c());
        SemanticsPropertiesKt.onClick(semanticsPropertyReceiver, str, null);
        String contentDescription = radioButtonGroupItem.getContentDescription();
        if (contentDescription != null) {
            if (contentDescription.length() <= 0) {
                contentDescription = null;
            }
            if (contentDescription != null) {
                SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, contentDescription);
            }
        }
        String stateDescription = radioButtonGroupItem.getStateDescription();
        if (stateDescription != null) {
            String str2 = stateDescription.length() > 0 ? stateDescription : null;
            if (str2 != null) {
                SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, str2);
            }
        }
        return Unit.INSTANCE;
    }
}
