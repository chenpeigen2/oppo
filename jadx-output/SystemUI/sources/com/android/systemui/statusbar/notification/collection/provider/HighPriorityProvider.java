package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class HighPriorityProvider {
    public final PeopleNotificationIdentifier mPeopleNotificationIdentifier;

    public HighPriorityProvider(PeopleNotificationIdentifier peopleNotificationIdentifier, GroupMembershipManager groupMembershipManager) {
        this.mPeopleNotificationIdentifier = peopleNotificationIdentifier;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isHighPriority(com.android.systemui.statusbar.notification.collection.PipelineEntry r4, boolean r5) {
        /*
            r3 = this;
            if (r4 != 0) goto L4
            goto Lb2
        L4:
            com.android.systemui.statusbar.notification.collection.ListEntry r0 = r4.asListEntry()
            if (r0 != 0) goto Lc
            goto Lb2
        Lc:
            com.android.systemui.statusbar.notification.collection.NotificationEntry r0 = r0.getRepresentativeEntry()
            if (r0 != 0) goto L14
            goto Lb2
        L14:
            android.service.notification.NotificationListenerService$Ranking r1 = r0.getRanking()
            int r1 = r1.getImportance()
            r2 = 3
            if (r1 >= r2) goto Lb4
            if (r5 == 0) goto L62
            android.service.notification.NotificationListenerService$Ranking r1 = r0.getRanking()
            android.app.NotificationChannel r1 = r1.getChannel()
            if (r1 == 0) goto L3a
            android.service.notification.NotificationListenerService$Ranking r1 = r0.getRanking()
            android.app.NotificationChannel r1 = r1.getChannel()
            boolean r1 = r1.hasUserSetImportance()
            if (r1 == 0) goto L3a
            goto L62
        L3a:
            android.service.notification.StatusBarNotification r1 = r0.getSbn()
            android.app.Notification r1 = r1.getNotification()
            boolean r1 = r1.isMediaNotification()
            if (r1 != 0) goto Lb4
            com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier r1 = r3.mPeopleNotificationIdentifier
            int r1 = r1.getPeopleNotificationType(r0)
            if (r1 == 0) goto L51
            goto Lb4
        L51:
            android.service.notification.StatusBarNotification r0 = r0.getSbn()
            android.app.Notification r0 = r0.getNotification()
            java.lang.Class<android.app.Notification$MessagingStyle> r1 = android.app.Notification.MessagingStyle.class
            boolean r0 = r0.isStyle(r1)
            if (r0 == 0) goto L62
            goto Lb4
        L62:
            com.android.systemui.statusbar.notification.collection.ListEntry r4 = r4.asListEntry()
            if (r4 != 0) goto L69
            goto Lb2
        L69:
            boolean r0 = r4 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r0 == 0) goto L70
            com.android.systemui.statusbar.notification.collection.GroupEntry r4 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r4
            goto L95
        L70:
            boolean r0 = r4 instanceof com.android.systemui.statusbar.notification.collection.NotificationEntry
            if (r0 == 0) goto L94
            com.android.systemui.statusbar.notification.collection.NotificationEntry r4 = (com.android.systemui.statusbar.notification.collection.NotificationEntry) r4
            com.android.systemui.statusbar.notification.collection.PipelineEntry r0 = r4.getParent()
            if (r0 == 0) goto L94
            com.android.systemui.statusbar.notification.collection.PipelineEntry r0 = r4.getParent()
            boolean r1 = r0 instanceof com.android.systemui.statusbar.notification.collection.GroupEntry
            if (r1 == 0) goto L94
            com.android.systemui.statusbar.notification.collection.GroupEntry r0 = (com.android.systemui.statusbar.notification.collection.GroupEntry) r0
            com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r0.getSummary()
            if (r1 == 0) goto L94
            com.android.systemui.statusbar.notification.collection.NotificationEntry r1 = r0.getSummary()
            if (r1 != r4) goto L94
            r4 = r0
            goto L95
        L94:
            r4 = 0
        L95:
            if (r4 == 0) goto Lb2
            java.util.List r4 = r4.getChildren()
            java.util.stream.Stream r4 = r4.stream()
            com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider$$ExternalSyntheticLambda0 r0 = new com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r3
            r0.f$1 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            boolean r3 = r4.anyMatch(r0)
            if (r3 == 0) goto Lb2
            goto Lb4
        Lb2:
            r3 = 0
            return r3
        Lb4:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider.isHighPriority(com.android.systemui.statusbar.notification.collection.PipelineEntry, boolean):boolean");
    }

    public final boolean isHighPriorityConversation(PipelineEntry pipelineEntry) {
        NotificationEntry representativeEntry;
        ListEntry listEntryAsListEntry = pipelineEntry.asListEntry();
        if (listEntryAsListEntry != null && (representativeEntry = listEntryAsListEntry.getRepresentativeEntry()) != null && this.mPeopleNotificationIdentifier.getPeopleNotificationType(representativeEntry) != 0) {
            if (representativeEntry.getRanking().getImportance() >= 3) {
                return true;
            }
            ListEntry listEntryAsListEntry2 = pipelineEntry.asListEntry();
            if (listEntryAsListEntry2 != null && (listEntryAsListEntry2 instanceof GroupEntry)) {
                return ((GroupEntry) listEntryAsListEntry2).getChildren().stream().anyMatch(new HighPriorityProvider$$ExternalSyntheticLambda1());
            }
        }
        return false;
    }
}
