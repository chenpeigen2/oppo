package com.android.systemui.statusbar.notification;

import android.app.INotificationManager;
import android.app.NotificationChannel;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Slog;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class NotificationChannelHelper {
    public static NotificationChannel createConversationChannelIfNeeded(Context context, INotificationManager iNotificationManager, NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification, NotificationChannel notificationChannel) {
        if (!notificationChannel.isBundleChannel() && TextUtils.isEmpty(notificationChannel.getConversationId())) {
            String shortcutId = statusBarNotification.getShortcutId();
            String packageName = statusBarNotification.getPackageName();
            int uid = statusBarNotification.getUid();
            if (!TextUtils.isEmpty(shortcutId) && !TextUtils.isEmpty(packageName) && ranking.getConversationShortcutInfo() != null) {
                try {
                    notificationChannel.setName(getName(ranking, statusBarNotification));
                    iNotificationManager.createConversationNotificationChannelForPackage(packageName, uid, notificationChannel, shortcutId);
                    return iNotificationManager.getConversationNotificationChannel(context.getOpPackageName(), UserHandle.getUserId(uid), packageName, notificationChannel.getId(), false, shortcutId);
                } catch (RemoteException e) {
                    Slog.e("NotificationChannelHelper", "Could not create conversation channel", e);
                }
            }
        }
        return notificationChannel;
    }

    public static CharSequence getName(NotificationListenerService.Ranking ranking, StatusBarNotification statusBarNotification) {
        if (ranking.getConversationShortcutInfo().getLabel() != null) {
            return ranking.getConversationShortcutInfo().getLabel().toString();
        }
        Bundle bundle = statusBarNotification.getNotification().extras;
        CharSequence charSequence = bundle.getCharSequence("android.conversationTitle");
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = bundle.getCharSequence("android.title");
        }
        return TextUtils.isEmpty(charSequence) ? "fallback" : charSequence;
    }
}
