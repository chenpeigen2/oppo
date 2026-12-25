package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Item f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Item item = this.f$0;
        boolean z = this.f$1;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        String contentDescription = item.getContentDescription();
        if (contentDescription != null) {
            SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, contentDescription);
        }
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4080getSwitcho7Vup1c());
        SemanticsPropertiesKt.setSelected(semanticsPropertyReceiver, z);
        return Unit.INSTANCE;
    }
}
