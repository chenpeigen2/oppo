package com.android.systemui.people.widget;

import android.service.notification.ConversationChannelWrapper;
import android.text.TextUtils;
import java.util.Map;
import java.util.function.Predicate;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PeopleSpaceWidgetManager$$ExternalSyntheticLambda0 implements Predicate {
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ConversationChannelWrapper conversationChannelWrapper = (ConversationChannelWrapper) obj;
                Map map = PeopleSpaceWidgetManager.mListeners;
                return conversationChannelWrapper.getNotificationChannel() != null && conversationChannelWrapper.getNotificationChannel().isImportantConversation();
            case 1:
                ConversationChannelWrapper conversationChannelWrapper2 = (ConversationChannelWrapper) obj;
                Map map2 = PeopleSpaceWidgetManager.mListeners;
                return conversationChannelWrapper2.getNotificationChannel() == null || !conversationChannelWrapper2.getNotificationChannel().isImportantConversation();
            default:
                Map map3 = PeopleSpaceWidgetManager.mListeners;
                return !TextUtils.isEmpty((String) obj);
        }
    }
}
