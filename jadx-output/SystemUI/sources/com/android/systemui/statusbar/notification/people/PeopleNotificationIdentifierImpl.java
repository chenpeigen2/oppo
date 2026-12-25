package com.android.systemui.statusbar.notification.people;

import android.app.NotificationChannel;
import android.service.notification.NotificationListenerService;
import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManager;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PeopleNotificationIdentifierImpl implements PeopleNotificationIdentifier {
    private final GroupMembershipManager groupManager;

    public PeopleNotificationIdentifierImpl(GroupMembershipManager groupMembershipManager) {
        this.groupManager = groupMembershipManager;
    }

    @Override // com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifier
    public int getPeopleNotificationType(NotificationEntry notificationEntry) {
        int i;
        List<NotificationEntry> children;
        Sequence sequenceAsSequence;
        NotificationListenerService.Ranking ranking = notificationEntry.getRanking();
        int iMax = 0;
        if (ranking.isConversation()) {
            i = 1;
            if (ranking.getConversationShortcutInfo() != null) {
                NotificationChannel channel = ranking.getChannel();
                i = (channel == null || !channel.isImportantConversation()) ? 2 : 3;
            }
        } else {
            i = 0;
        }
        if (i == 3) {
            return 3;
        }
        PipelineEntry parent = notificationEntry.getParent();
        GroupEntry groupEntry = parent instanceof GroupEntry ? (GroupEntry) parent : null;
        if (notificationEntry.getSbn().getNotification().isGroupSummary()) {
            if (Intrinsics.areEqual(groupEntry != null ? groupEntry.getSummary() : null, notificationEntry) && (children = groupEntry.getChildren()) != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(children)) != null) {
                PeopleNotificationIdentifierImpl$$ExternalSyntheticLambda0 peopleNotificationIdentifierImpl$$ExternalSyntheticLambda0 = new PeopleNotificationIdentifierImpl$$ExternalSyntheticLambda0();
                peopleNotificationIdentifierImpl$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                Sequence map = SequencesKt___SequencesKt.map(sequenceAsSequence, peopleNotificationIdentifierImpl$$ExternalSyntheticLambda0);
                if (map != null) {
                    Iterator<Object> it = map.iterator();
                    while (it.hasNext() && (iMax = Math.max(iMax, ((Number) it.next()).intValue())) != 3) {
                    }
                }
            }
        }
        return Math.max(i, iMax);
    }
}
