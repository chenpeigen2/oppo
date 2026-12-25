package com.android.systemui.qs;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSUserSwitcherEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QSUserSwitcherEvent[] $VALUES;
    public static final QSUserSwitcherEvent QS_USER_DETAIL_CLOSE;
    public static final QSUserSwitcherEvent QS_USER_GUEST_ADD;
    public static final QSUserSwitcherEvent QS_USER_GUEST_REMOVE;
    public static final QSUserSwitcherEvent QS_USER_MORE_SETTINGS;
    public static final QSUserSwitcherEvent QS_USER_SWITCH;
    private final int _id;

    static {
        QSUserSwitcherEvent qSUserSwitcherEvent = new QSUserSwitcherEvent("QS_USER_SWITCH", 0, 424);
        QS_USER_SWITCH = qSUserSwitcherEvent;
        QSUserSwitcherEvent qSUserSwitcherEvent2 = new QSUserSwitcherEvent("QS_USER_DETAIL_OPEN", 1, 425);
        QSUserSwitcherEvent qSUserSwitcherEvent3 = new QSUserSwitcherEvent("QS_USER_DETAIL_CLOSE", 2, 426);
        QS_USER_DETAIL_CLOSE = qSUserSwitcherEvent3;
        QSUserSwitcherEvent qSUserSwitcherEvent4 = new QSUserSwitcherEvent("QS_USER_MORE_SETTINGS", 3, 427);
        QS_USER_MORE_SETTINGS = qSUserSwitcherEvent4;
        QSUserSwitcherEvent qSUserSwitcherEvent5 = new QSUserSwitcherEvent("QS_USER_GUEST_ADD", 4, 754);
        QS_USER_GUEST_ADD = qSUserSwitcherEvent5;
        QSUserSwitcherEvent qSUserSwitcherEvent6 = new QSUserSwitcherEvent("QS_USER_GUEST_WIPE", 5, 755);
        QSUserSwitcherEvent qSUserSwitcherEvent7 = new QSUserSwitcherEvent("QS_USER_GUEST_CONTINUE", 6, 756);
        QSUserSwitcherEvent qSUserSwitcherEvent8 = new QSUserSwitcherEvent("QS_USER_GUEST_REMOVE", 7, 757);
        QS_USER_GUEST_REMOVE = qSUserSwitcherEvent8;
        QSUserSwitcherEvent[] qSUserSwitcherEventArr = {qSUserSwitcherEvent, qSUserSwitcherEvent2, qSUserSwitcherEvent3, qSUserSwitcherEvent4, qSUserSwitcherEvent5, qSUserSwitcherEvent6, qSUserSwitcherEvent7, qSUserSwitcherEvent8};
        $VALUES = qSUserSwitcherEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qSUserSwitcherEventArr);
    }

    public QSUserSwitcherEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static QSUserSwitcherEvent valueOf(String str) {
        return (QSUserSwitcherEvent) Enum.valueOf(QSUserSwitcherEvent.class, str);
    }

    public static QSUserSwitcherEvent[] values() {
        return (QSUserSwitcherEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
