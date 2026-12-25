package com.android.systemui.notifications.intelligence.rules.ui.composable;

import com.android.systemui.notifications.intelligence.rules.ui.viewmodel.NotificationRuleEditViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationRuleEditKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationRuleEditViewModel f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.onPeopleSaved((List) obj, this.f$1);
                break;
            case 1:
                this.f$0.onKeywordsSaved((List) obj, this.f$1);
                break;
            default:
                this.f$0.onAppsSaved((List) obj, this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
