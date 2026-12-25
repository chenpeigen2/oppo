package com.android.systemui.people.widget;

import android.app.people.ConversationChannel;
import android.service.notification.ConversationChannelWrapper;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Map;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda1 implements Function {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ PeopleSpaceWidgetManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Map map = PeopleSpaceWidgetManager.mListeners;
                return ((ConversationChannelWrapper) obj).getShortcutInfo();
            case 1:
                return Integer.valueOf(Integer.parseInt((String) obj));
            case 2:
                Map map2 = PeopleSpaceWidgetManager.mListeners;
                return ((ConversationChannelWrapper) obj).getShortcutInfo();
            case 3:
                Map map3 = PeopleSpaceWidgetManager.mListeners;
                return ((ConversationChannel) obj).getShortcutInfo();
            default:
                NotificationEntry notificationEntry = (NotificationEntry) obj;
                PeopleTileKey peopleTileKey = new PeopleTileKey();
                peopleTileKey.mShortcutId = (notificationEntry.getRanking() == null || notificationEntry.getRanking().getConversationShortcutInfo() == null) ? "" : notificationEntry.getRanking().getConversationShortcutInfo().getId();
                peopleTileKey.mUserId = notificationEntry.getSbn().getUser() != null ? notificationEntry.getSbn().getUser().getIdentifier() : -1;
                peopleTileKey.mPackageName = notificationEntry.getSbn().getPackageName();
                return peopleTileKey;
        }
    }
}
