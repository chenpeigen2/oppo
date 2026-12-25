package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CaptureSettingsMenuKt$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ String f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = this.f$0;
        String str2 = this.f$1;
        String str3 = this.f$2;
        MutableState mutableState = this.f$3;
        SemanticsPropertyReceiver semanticsPropertyReceiver = (SemanticsPropertyReceiver) obj;
        SemanticsPropertiesKt.m4091setRolekuIjeqM(semanticsPropertyReceiver, Role.Companion.m4077getDropdownListo7Vup1c());
        SemanticsPropertiesKt.setContentDescription(semanticsPropertyReceiver, str);
        if (!((Boolean) mutableState.getValue()).booleanValue()) {
            str2 = str3;
        }
        SemanticsPropertiesKt.setStateDescription(semanticsPropertyReceiver, str2);
        return Unit.INSTANCE;
    }
}
