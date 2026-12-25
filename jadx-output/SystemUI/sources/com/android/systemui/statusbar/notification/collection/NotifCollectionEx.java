package com.android.systemui.statusbar.notification.collection;

import android.annotation.NonNull;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.notification.NotificationEx;
import com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class NotifCollectionEx implements NotificationEx {
    public void clearAllNotifications() {
    }

    public boolean consumeCoalescedDismissalMark(String str) {
        return false;
    }

    public void handleEntryDataForCommercialization(@NonNull NotificationEntry notificationEntry, @NonNull StatusBarNotification statusBarNotification) {
    }

    public void markLocalDismissalIfCoalesced(String str) {
    }

    public void setGroupCoalescer(GroupCoalescer groupCoalescer) {
    }

    public boolean shouldKeepNotifcationWhenTopStyleNotShow(NotificationEntry notificationEntry, Bundle bundle) {
        return false;
    }

    public boolean shouldSuppressPostBecauseFluidShowing(@NonNull StatusBarNotification statusBarNotification) {
        return false;
    }

    public boolean shouldSuppressPostInBootWindow() {
        return false;
    }

    public boolean tryUpdateProgressOnly(NotificationEntry notificationEntry, StatusBarNotification statusBarNotification) {
        return false;
    }
}
