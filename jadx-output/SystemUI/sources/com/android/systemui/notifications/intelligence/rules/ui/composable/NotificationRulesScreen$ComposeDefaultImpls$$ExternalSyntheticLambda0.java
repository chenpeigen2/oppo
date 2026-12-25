package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.notifications.intelligence.rules.ui.composable.NotificationRulesScreen;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRulesScreen$ComposeDefaultImpls$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ NotificationRulesScreenViewModel.Factory f$0;
    public /* synthetic */ NotificationRuleEditViewModel.Factory f$1;
    public /* synthetic */ NotificationRuleFreeformTextCreationViewModel.Factory f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ List f$4;
    public /* synthetic */ Modifier f$5;
    public /* synthetic */ NotificationRulesScreen f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        NotificationRulesScreenViewModel.Factory factory = this.f$0;
        NotificationRuleEditViewModel.Factory factory2 = this.f$1;
        NotificationRuleFreeformTextCreationViewModel.Factory factory3 = this.f$2;
        Function0 function0 = this.f$3;
        List list = this.f$4;
        Modifier modifier = this.f$5;
        NotificationRulesScreen notificationRulesScreen = this.f$6;
        int i = this.f$7;
        int i2 = this.f$8;
        ((Integer) obj2).intValue();
        NotificationRulesScreen.ComposeDefaultImpls.Content$default(factory, factory2, factory3, function0, list, modifier, notificationRulesScreen, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
