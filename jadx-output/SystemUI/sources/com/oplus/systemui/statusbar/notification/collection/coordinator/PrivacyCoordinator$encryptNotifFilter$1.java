package com.oplus.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.OplusExpandableNotificationRowEx;
import com.oplus.systemui.statusbar.notification.row.OplusExpandableNotificationRowExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PrivacyCoordinator$encryptNotifFilter$1 extends NotifFilter {
    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifFilter
    public final boolean shouldFilterOut(NotificationEntry notificationEntry, long j) {
        OplusExpandableNotificationRowEx oplusExpandableNotificationRowEx;
        ExpandableNotificationRow row = notificationEntry.getRow();
        if (row == null || (oplusExpandableNotificationRowEx = row.mRowEx) == null) {
            return false;
        }
        ((OplusExpandableNotificationRowExImpl) oplusExpandableNotificationRowEx).updateShouldEncrypted();
        return false;
    }
}
