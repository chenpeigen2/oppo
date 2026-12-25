package com.android.systemui.people.widget;

import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import com.android.systemui.people.NotificationHelper;
import com.android.systemui.people.PeopleBackupFollowUpJob$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.wm.shell.bubbles.Bubbles;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda5 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PeopleSpaceWidgetManager$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                PeopleSpaceWidgetManager peopleSpaceWidgetManager = (PeopleSpaceWidgetManager) obj2;
                NotificationEntry notificationEntry = (NotificationEntry) obj;
                Map map = PeopleSpaceWidgetManager.mListeners;
                NotificationHelper.AnonymousClass1 anonymousClass1 = NotificationHelper.notificationEntryComparator;
                if (notificationEntry != null && notificationEntry.getRanking() != null && notificationEntry.getRanking().getConversationShortcutInfo() != null && notificationEntry.getSbn().getNotification() != null && NotificationHelper.isMissedCallOrHasContent(notificationEntry)) {
                    Optional optional = peopleSpaceWidgetManager.mBubblesOptional;
                    try {
                        if (optional.isPresent()) {
                            if (((Bubbles) optional.get()).isBubbleNotificationSuppressedFromShade(notificationEntry.getKey(), notificationEntry.getSbn().getGroupKey())) {
                            }
                        }
                    } catch (Exception e) {
                        PeopleBackupFollowUpJob$$ExternalSyntheticOutline0.m("Exception checking if notification is suppressed: ", "PeopleNotifHelper", e);
                    }
                    return true;
                }
                return false;
            default:
                Map map2 = PeopleSpaceWidgetManager.mListeners;
                return ((AppWidgetProviderInfo) obj).provider.equals((ComponentName) obj2);
        }
    }
}
