package com.oplus.systemui.notification.extbutton.policy;

import android.app.Notification;
import android.service.notification.StatusBarNotification;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.OplusNotificationEntryEx;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.oplus.systemui.notification.extbutton.model.NotificationExtButtonEntry;
import com.oplus.systemui.statusbar.notification.collection.OplusNotificationEntryExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ExtButtonVisibilityPolicy {
    public final NotificationExtButtonEntry getExtButtonEntry(ExpandableNotificationRow expandableNotificationRow) {
        NotificationEntry entry = expandableNotificationRow.getEntry();
        OplusNotificationEntryEx ex = entry != null ? entry.getEx() : null;
        OplusNotificationEntryExImpl oplusNotificationEntryExImpl = ex instanceof OplusNotificationEntryExImpl ? (OplusNotificationEntryExImpl) ex : null;
        if (oplusNotificationEntryExImpl == null) {
            return null;
        }
        return oplusNotificationEntryExImpl.getNotificationExtButtonEntry();
    }

    public final boolean shouldShow(ExpandableNotificationRow expandableNotificationRow) {
        StatusBarNotification sbn;
        Notification notification;
        if (expandableNotificationRow.mPinnedStatus.isPinned() || expandableNotificationRow.mOnKeyguard) {
            return false;
        }
        if (!expandableNotificationRow.mIsSummaryWithChildren) {
            NotificationEntry entry = expandableNotificationRow.getEntry();
            if (!((entry == null || (sbn = entry.getSbn()) == null || (notification = sbn.getNotification()) == null) ? false : notification.isGroupSummary())) {
                return false;
            }
        }
        return !expandableNotificationRow.isGroupExpanded();
    }
}
