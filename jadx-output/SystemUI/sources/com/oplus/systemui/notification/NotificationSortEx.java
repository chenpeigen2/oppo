package com.oplus.systemui.notification;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.ConversationCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import com.android.systemui.statusbar.notification.collection.listbuilder.NotifSection;
import com.android.systemui.statusbar.notification.collection.listbuilder.pluggable.NotifSectioner;
import java.util.Comparator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class NotificationSortEx {
    public NotifSection createNotifSection(NotifSectioner notifSectioner, int i) {
        return new NotifSection(notifSectioner, i);
    }

    public Comparator<NotificationEntry> getGroupChildrenComparator(Comparator<NotificationEntry> comparator) {
        return comparator;
    }

    public void modifyOrderedSection(ConversationCoordinator conversationCoordinator, HeadsUpCoordinator headsUpCoordinator, List<NotifSectioner> list) {
    }
}
