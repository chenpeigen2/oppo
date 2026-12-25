package com.android.systemui.notifications;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NotificationAnimatedChipEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NotificationAnimatedChipEvent[] $VALUES;
    public static final NotificationAnimatedChipEvent NOTIFICATION_ANIMATED_ACTION_CHIP_VISIBLE;
    public static final NotificationAnimatedChipEvent NOTIFICATION_ANIMATED_REPLY_CHIP_VISIBLE;
    private final int _id;

    static {
        NotificationAnimatedChipEvent notificationAnimatedChipEvent = new NotificationAnimatedChipEvent("NOTIFICATION_ANIMATED_REPLY_CHIP_VISIBLE", 0, 2395);
        NOTIFICATION_ANIMATED_REPLY_CHIP_VISIBLE = notificationAnimatedChipEvent;
        NotificationAnimatedChipEvent notificationAnimatedChipEvent2 = new NotificationAnimatedChipEvent("NOTIFICATION_ANIMATED_ACTION_CHIP_VISIBLE", 1, 2396);
        NOTIFICATION_ANIMATED_ACTION_CHIP_VISIBLE = notificationAnimatedChipEvent2;
        NotificationAnimatedChipEvent[] notificationAnimatedChipEventArr = {notificationAnimatedChipEvent, notificationAnimatedChipEvent2};
        $VALUES = notificationAnimatedChipEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(notificationAnimatedChipEventArr);
    }

    public NotificationAnimatedChipEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NotificationAnimatedChipEvent valueOf(String str) {
        return (NotificationAnimatedChipEvent) Enum.valueOf(NotificationAnimatedChipEvent.class, str);
    }

    public static NotificationAnimatedChipEvent[] values() {
        return (NotificationAnimatedChipEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
