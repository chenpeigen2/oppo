package com.android.systemui.statusbar.notification.row;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationCompactHeadsUpEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotificationCompactHeadsUpEvent[] $VALUES;
    public static final NotificationCompactHeadsUpEvent NOTIFICATION_COMPACT_HUN_SHOWN;
    private final int eventId = 1857;

    static {
        NotificationCompactHeadsUpEvent notificationCompactHeadsUpEvent = new NotificationCompactHeadsUpEvent();
        NOTIFICATION_COMPACT_HUN_SHOWN = notificationCompactHeadsUpEvent;
        NotificationCompactHeadsUpEvent[] notificationCompactHeadsUpEventArr = {notificationCompactHeadsUpEvent};
        $VALUES = notificationCompactHeadsUpEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notificationCompactHeadsUpEventArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NotificationCompactHeadsUpEvent valueOf(String str) {
        return (NotificationCompactHeadsUpEvent) Enum.valueOf(NotificationCompactHeadsUpEvent.class, str);
    }

    public static NotificationCompactHeadsUpEvent[] values() {
        return (NotificationCompactHeadsUpEvent[]) $VALUES.clone();
    }

    public final int getEventId() {
        return this.eventId;
    }

    public int getId() {
        return this.eventId;
    }
}
