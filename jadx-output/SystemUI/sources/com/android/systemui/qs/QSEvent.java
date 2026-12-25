package com.android.systemui.qs;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class QSEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QSEvent[] $VALUES;
    public static final QSEvent QQS_PANEL_COLLAPSED;
    public static final QSEvent QQS_PANEL_EXPANDED;
    public static final QSEvent QQS_TILE_VISIBLE;
    public static final QSEvent QS_ACTION_CLICK;
    public static final QSEvent QS_ACTION_LONG_PRESS;
    public static final QSEvent QS_ACTION_SECONDARY_CLICK;
    public static final QSEvent QS_DETAILS_CLOSE;
    public static final QSEvent QS_DETAILS_OPEN;
    public static final QSEvent QS_PANEL_COLLAPSED;
    public static final QSEvent QS_PANEL_EXPANDED;
    public static final QSEvent QS_TILE_VISIBLE;
    private final int _id;

    static {
        QSEvent qSEvent = new QSEvent("QS_ACTION_CLICK", 0, 387);
        QS_ACTION_CLICK = qSEvent;
        QSEvent qSEvent2 = new QSEvent("QS_ACTION_SECONDARY_CLICK", 1, 388);
        QS_ACTION_SECONDARY_CLICK = qSEvent2;
        QSEvent qSEvent3 = new QSEvent("QS_ACTION_LONG_PRESS", 2, 389);
        QS_ACTION_LONG_PRESS = qSEvent3;
        QSEvent qSEvent4 = new QSEvent("QS_PANEL_EXPANDED", 3, 390);
        QS_PANEL_EXPANDED = qSEvent4;
        QSEvent qSEvent5 = new QSEvent("QS_PANEL_COLLAPSED", 4, 391);
        QS_PANEL_COLLAPSED = qSEvent5;
        QSEvent qSEvent6 = new QSEvent("QS_TILE_VISIBLE", 5, 392);
        QS_TILE_VISIBLE = qSEvent6;
        QSEvent qSEvent7 = new QSEvent("QQS_PANEL_EXPANDED", 6, 393);
        QQS_PANEL_EXPANDED = qSEvent7;
        QSEvent qSEvent8 = new QSEvent("QQS_PANEL_COLLAPSED", 7, 394);
        QQS_PANEL_COLLAPSED = qSEvent8;
        QSEvent qSEvent9 = new QSEvent("QQS_TILE_VISIBLE", 8, 395);
        QQS_TILE_VISIBLE = qSEvent9;
        QSEvent qSEvent10 = new QSEvent("QS_DETAILS_OPEN", 9, 2565);
        QS_DETAILS_OPEN = qSEvent10;
        QSEvent qSEvent11 = new QSEvent("QS_DETAILS_CLOSE", 10, 2566);
        QS_DETAILS_CLOSE = qSEvent11;
        QSEvent[] qSEventArr = {qSEvent, qSEvent2, qSEvent3, qSEvent4, qSEvent5, qSEvent6, qSEvent7, qSEvent8, qSEvent9, qSEvent10, qSEvent11, new QSEvent("QS_DETAILS_SETTINGS_CLICK", 11, 2567)};
        $VALUES = qSEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qSEventArr);
    }

    public QSEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static QSEvent valueOf(String str) {
        return (QSEvent) Enum.valueOf(QSEvent.class, str);
    }

    public static QSEvent[] values() {
        return (QSEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
