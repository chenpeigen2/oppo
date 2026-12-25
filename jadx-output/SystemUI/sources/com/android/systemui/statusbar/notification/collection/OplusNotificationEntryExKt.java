package com.android.systemui.statusbar.notification.collection;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class OplusNotificationEntryExKt {
    public static final boolean isCtsTest(NotificationEntry notificationEntry) {
        return Intrinsics.areEqual(notificationEntry.getSbn().getPackageName(), "android.systemui.cts") && notificationEntry.getSbn().getNotification() != null && Intrinsics.areEqual(notificationEntry.getSbn().getNotification().getChannelId(), "test_channel");
    }
}
