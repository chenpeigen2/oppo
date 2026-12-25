package com.android.systemui.notifications.ui.composable;

import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.NotificationsPlaceholderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationsPlaceholderViewModel f$0;

    public /* synthetic */ NotificationsKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        NotificationsPlaceholderViewModel notificationsPlaceholderViewModel = this.f$0;
        switch (i) {
            case 0:
                notificationsPlaceholderViewModel.getClass();
                notificationsPlaceholderViewModel.resetStackBounds();
                notificationsPlaceholderViewModel.onLockScreenStackBottomChanged(-1.0f);
                return Unit.INSTANCE;
            case 1:
                Orientation orientation = Orientation.Vertical;
                NotificationsKt$$ExternalSyntheticLambda17 notificationsKt$$ExternalSyntheticLambda17 = new NotificationsKt$$ExternalSyntheticLambda17(0);
                notificationsKt$$ExternalSyntheticLambda17.f$0 = notificationsPlaceholderViewModel;
                VarHandle.storeStoreFence();
                NotificationsKt$$ExternalSyntheticLambda17 notificationsKt$$ExternalSyntheticLambda172 = new NotificationsKt$$ExternalSyntheticLambda17(1);
                notificationsKt$$ExternalSyntheticLambda172.f$0 = notificationsPlaceholderViewModel;
                VarHandle.storeStoreFence();
                NotificationsKt$$ExternalSyntheticLambda0 notificationsKt$$ExternalSyntheticLambda0 = new NotificationsKt$$ExternalSyntheticLambda0(1);
                notificationsKt$$ExternalSyntheticLambda0.f$0 = notificationsPlaceholderViewModel;
                VarHandle.storeStoreFence();
                return new PriorityNestedScrollConnection(orientation, notificationsKt$$ExternalSyntheticLambda17, notificationsKt$$ExternalSyntheticLambda172, notificationsKt$$ExternalSyntheticLambda0);
            default:
                notificationsPlaceholderViewModel.onScrimBoundsChanged(null);
                return Unit.INSTANCE;
        }
    }
}
