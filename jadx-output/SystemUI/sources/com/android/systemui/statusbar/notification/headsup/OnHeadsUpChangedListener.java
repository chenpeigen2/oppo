package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface OnHeadsUpChangedListener {
    default void onHeadsUpAnimatingAwayEnded(NotificationEntry notificationEntry) {
    }

    default void onHeadsUpPinned(NotificationEntry notificationEntry) {
    }

    default void onHeadsUpPinnedModeChanged(boolean z) {
    }

    default void onHeadsUpStateChanged(NotificationEntry notificationEntry, boolean z) {
    }

    default void onHeadsUpUnPinned(NotificationEntry notificationEntry) {
    }
}
