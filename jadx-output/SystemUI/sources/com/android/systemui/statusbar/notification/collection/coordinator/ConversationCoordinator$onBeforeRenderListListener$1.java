package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.GroupEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConversationCoordinator$onBeforeRenderListListener$1 implements OnBeforeRenderListListener {
    public /* synthetic */ ConversationCoordinator this$0;

    @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener
    public final void onBeforeRenderList(List list) {
        ConversationCoordinator conversationCoordinator = this.this$0;
        Map map = conversationCoordinator.promotedEntriesToSummaryOfSameChannel;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            NotificationEntry notificationEntry = (NotificationEntry) entry.getKey();
            NotificationEntry notificationEntry2 = (NotificationEntry) entry.getValue();
            PipelineEntry parent = notificationEntry2.getParent();
            String key = null;
            if (parent != null && !parent.equals(notificationEntry.getParent()) && parent.getParent() != null) {
                if (parent instanceof GroupEntry) {
                    GroupEntry groupEntry = (GroupEntry) parent;
                    if (Intrinsics.areEqual(groupEntry.getSummary(), notificationEntry2)) {
                        List<NotificationEntry> children = groupEntry.getChildren();
                        if ((children instanceof Collection) && children.isEmpty()) {
                            key = notificationEntry2.getKey();
                        } else {
                            Iterator<T> it = children.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((NotificationEntry) it.next()).getChannel(), notificationEntry2.getChannel())) {
                                    break;
                                }
                            }
                            key = notificationEntry2.getKey();
                        }
                    }
                } else {
                    key = notificationEntry2.getKey();
                }
            }
            if (key != null) {
                arrayList.add(key);
            }
        }
        conversationCoordinator.conversationIconManager.setUnimportantConversations(arrayList);
        conversationCoordinator.promotedEntriesToSummaryOfSameChannel.clear();
    }
}
