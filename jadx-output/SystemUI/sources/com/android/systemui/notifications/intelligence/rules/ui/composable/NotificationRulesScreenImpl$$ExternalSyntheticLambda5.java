package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleFreeformTextCreationViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRulesScreenImpl$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ SnapshotStateList f$0;
    public /* synthetic */ NotificationRuleFreeformTextCreationViewModel.Factory f$1;
    public /* synthetic */ Function1 f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.add(new RulesScreenViewState.FreeformTextRuleCreation(this.f$1.create(this.f$2)));
        return Unit.INSTANCE;
    }
}
