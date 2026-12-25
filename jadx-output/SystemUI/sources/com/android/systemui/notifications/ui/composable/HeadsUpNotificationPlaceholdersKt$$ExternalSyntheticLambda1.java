package com.android.systemui.notifications.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadsUpNotificationPlaceholdersKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = (NotificationsPlaceholderViewModel) obj;
                notificationsPlaceholderViewModel.getClass();
                notificationsPlaceholderViewModel.resetHeadsUpBounds();
                return Unit.INSTANCE;
            case 1:
                NotificationsPlaceholderViewModel notificationsPlaceholderViewModel2 = (NotificationsPlaceholderViewModel) obj;
                notificationsPlaceholderViewModel2.setHeadsUpAnimatingAway(false);
                notificationsPlaceholderViewModel2.snoozeHun();
                return Unit.INSTANCE;
            default:
                Boolean bool = (Boolean) ((State) obj).getValue();
                bool.booleanValue();
                return bool;
        }
    }
}
