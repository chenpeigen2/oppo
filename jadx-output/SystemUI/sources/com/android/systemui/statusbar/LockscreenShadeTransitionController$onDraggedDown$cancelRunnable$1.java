package com.android.systemui.statusbar;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ LockscreenShadeTransitionController this$0;

    public /* synthetic */ LockscreenShadeTransitionController$onDraggedDown$cancelRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.logger.logGoingToLockedShadeAborted();
                this.this$0.setDragDownAmountAnimated(0.0f, 0L, null);
                break;
            default:
                this.this$0.statusBarStateController.setLeaveOpenOnKeyguardHide(false);
                this.this$0.statusBarStateController.setLeaveOpenOnKeyguardHideForQS(false);
                NotificationEntry notificationEntry = this.this$0.draggedDownEntry;
                if (notificationEntry != null) {
                    LockscreenShadeTransitionController lockscreenShadeTransitionController = this.this$0;
                    notificationEntry.setUserSwipingToExpandRow(false);
                    ExpandableNotificationRow expandableNotificationRow = notificationEntry.row;
                    if (expandableNotificationRow != null) {
                        expandableNotificationRow.notifyHeightChanged("NotifEntry.notifyHeightChanged", false);
                    }
                    lockscreenShadeTransitionController.draggedDownEntry = null;
                    break;
                }
                break;
        }
    }
}
