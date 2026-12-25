package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CurrentRulesScreenKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ NotificationRulesScreenViewModel f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationRulesScreenViewModel notificationRulesScreenViewModel = this.f$0;
        Function0 function0 = this.f$1;
        Function1 function1 = this.f$2;
        Function0 function02 = this.f$3;
        Modifier modifier = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).intValue();
        CurrentRulesScreenKt.CurrentRulesScreen(notificationRulesScreenViewModel, function0, function1, function02, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
