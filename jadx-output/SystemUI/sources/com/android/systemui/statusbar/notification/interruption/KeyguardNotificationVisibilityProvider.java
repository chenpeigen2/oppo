package com.android.systemui.statusbar.notification.interruption;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface KeyguardNotificationVisibilityProvider {
    void addOnStateChangedListener(Consumer<String> consumer);

    void removeOnStateChangedListener(Consumer<String> consumer);

    boolean shouldHideNotification(NotificationEntry notificationEntry);
}
