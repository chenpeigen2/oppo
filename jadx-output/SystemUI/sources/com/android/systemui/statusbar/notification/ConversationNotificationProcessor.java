package com.android.systemui.statusbar.notification;

import android.app.Notification;
import android.content.Context;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.text.TextUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.SummarizationDecorator;
import com.android.systemui.statusbar.notification.row.NotificationRowContentBinderLogger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ConversationNotificationProcessor {
    private final Context context;
    private final ConversationNotificationManager conversationNotificationManager;
    private final SummarizationDecorator decorator;
    private final LauncherApps launcherApps;

    public ConversationNotificationProcessor(Context context, LauncherApps launcherApps, ConversationNotificationManager conversationNotificationManager, SummarizationDecorator summarizationDecorator) {
        this.context = context;
        this.launcherApps = launcherApps;
        this.conversationNotificationManager = conversationNotificationManager;
        this.decorator = summarizationDecorator;
    }

    public final Notification.MessagingStyle processNotification(NotificationEntry notificationEntry, Notification.Builder builder, NotificationRowContentBinderLogger notificationRowContentBinderLogger) {
        Notification.Style style = builder.getStyle();
        Notification.MessagingStyle messagingStyle = style instanceof Notification.MessagingStyle ? (Notification.MessagingStyle) style : null;
        if (messagingStyle == null) {
            return null;
        }
        messagingStyle.setConversationType(notificationEntry.getRanking().getChannel().isImportantConversation() ? 2 : notificationEntry.getRanking().isConversation() ? 1 : 0);
        ShortcutInfo conversationShortcutInfo = notificationEntry.getRanking().getConversationShortcutInfo();
        if (conversationShortcutInfo != null) {
            notificationRowContentBinderLogger.logAsyncTaskProgress(NotificationUtilsKt.getLogKeyNonNull(notificationEntry), "getting shortcut icon");
            messagingStyle.setShortcutIcon(this.launcherApps.getShortcutIcon(conversationShortcutInfo));
            CharSequence label = conversationShortcutInfo.getLabel();
            if (label != null) {
                messagingStyle.setConversationTitle(label);
            }
        }
        if (TextUtils.isEmpty(notificationEntry.getSummarization())) {
            notificationEntry.getSbn().getNotification().extras.putCharSequence("android.summarization", null);
        } else {
            this.decorator.decorateSummarization(notificationEntry, null);
        }
        messagingStyle.setUnreadMessageCount(this.conversationNotificationManager.getUnreadCount(notificationEntry, builder));
        return messagingStyle;
    }
}
