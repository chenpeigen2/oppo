package com.android.systemui.notifications.intelligence.rules.ui.composable;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRulesScreenViewModel;
import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.RulesScreenViewState;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRulesScreenImpl$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ SnapshotStateList f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((NotificationRulesScreenViewModel.Factory) this.f$0).create(this.f$1);
            default:
                SnapshotStateList snapshotStateList = this.f$1;
                while (CollectionsKt__MutableCollectionsKt.removeLastOrNull(snapshotStateList) != null && !(CollectionsKt___CollectionsKt.last((List) snapshotStateList) instanceof RulesScreenViewState.CurrentRules)) {
                }
                if (snapshotStateList.isEmpty()) {
                    snapshotStateList.add(RulesScreenViewState.CurrentRules.INSTANCE);
                }
                return Unit.INSTANCE;
        }
    }
}
