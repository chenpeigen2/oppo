package com.android.systemui.statusbar.notification.stack;

import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.phone.HeadsUpAppearanceController;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationStackScrollLayoutController.NotificationListContainerImpl f$0;
    public /* synthetic */ ExpandableNotificationRow f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationStackScrollLayoutController.NotificationListContainerImpl notificationListContainerImpl = this.f$0;
        ExpandableNotificationRow expandableNotificationRow = this.f$1;
        Boolean bool = (Boolean) obj;
        NotificationStackScrollLayoutController notificationStackScrollLayoutController = NotificationStackScrollLayoutController.this;
        notificationStackScrollLayoutController.mHeadsUpAppearanceController.getClass();
        HeadsUpAppearanceController.updateHeader(expandableNotificationRow);
        notificationStackScrollLayoutController.mHeadsUpAppearanceController.updateHeadsUpAndPulsingRoundness(expandableNotificationRow);
        if (!bool.booleanValue()) {
            expandableNotificationRow.getEntryAdapter().onEntryAnimatingAwayEnded();
        }
        if (bool.booleanValue()) {
            return;
        }
        NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda1 notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda1 = new NotificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda1();
        notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda1.f$0 = notificationListContainerImpl;
        notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda1.f$1 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        expandableNotificationRow.post(notificationStackScrollLayoutController$NotificationListContainerImpl$$ExternalSyntheticLambda1);
    }
}
