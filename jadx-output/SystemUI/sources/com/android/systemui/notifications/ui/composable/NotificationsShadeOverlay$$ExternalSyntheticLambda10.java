package com.android.systemui.notifications.ui.composable;

import androidx.compose.ui.focus.FocusProperties;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationScrollView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class NotificationsShadeOverlay$$ExternalSyntheticLambda10 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NotificationScrollView f$0;

    public /* synthetic */ NotificationsShadeOverlay$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        NotificationScrollView notificationScrollView = this.f$0;
        switch (i) {
            case 0:
                NotificationsShadeOverlay$$ExternalSyntheticLambda10 notificationsShadeOverlay$$ExternalSyntheticLambda10 = new NotificationsShadeOverlay$$ExternalSyntheticLambda10(1);
                notificationsShadeOverlay$$ExternalSyntheticLambda10.f$0 = notificationScrollView;
                VarHandle.storeStoreFence();
                ((FocusProperties) obj).setOnEnter(notificationsShadeOverlay$$ExternalSyntheticLambda10);
                break;
            default:
                notificationScrollView.asView().requestFocus();
                break;
        }
        return Unit.INSTANCE;
    }
}
