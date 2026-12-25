package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.notifications.intelligence.rules.shared.model.ActionModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class FreeformTextRuleCreationScreenKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ ActionModel f$0;
    public /* synthetic */ TextFieldState f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;
    public /* synthetic */ Function1 f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ActionModel actionModel = this.f$0;
        TextFieldState textFieldState = this.f$1;
        boolean z = this.f$2;
        boolean z2 = this.f$3;
        Function1 function1 = this.f$4;
        Function1 function12 = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        FreeformTextRuleCreationScreenKt.FreeformTextArea(actionModel, textFieldState, z, z2, function1, function12, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
