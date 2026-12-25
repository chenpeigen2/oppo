package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.notifications.intelligence.rules.shared.model.DraftRuleModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRulesScreenImpl$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ NotificationRuleEditViewModel.Factory f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ SnapshotStateList f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$2.add(new RulesScreenViewState.EditRule(this.f$0.create((DraftRuleModel) obj, this.f$1)));
        return Unit.INSTANCE;
    }
}
