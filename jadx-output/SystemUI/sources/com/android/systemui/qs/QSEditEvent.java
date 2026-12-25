package com.android.systemui.qs;

import com.android.internal.logging.UiEventLogger;
import com.oplus.flexibletask.utils.FlexibleUtils;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class QSEditEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QSEditEvent[] $VALUES;
    public static final QSEditEvent QS_EDIT_ADD;
    public static final QSEditEvent QS_EDIT_CLOSED;
    public static final QSEditEvent QS_EDIT_MOVE;
    public static final QSEditEvent QS_EDIT_OPEN;
    public static final QSEditEvent QS_EDIT_REMOVE;
    public static final QSEditEvent QS_EDIT_RESET;
    public static final QSEditEvent QS_EDIT_RESIZE_LARGE;
    public static final QSEditEvent QS_EDIT_RESIZE_SMALL;
    private final int _id;

    static {
        QSEditEvent qSEditEvent = new QSEditEvent("QS_EDIT_REMOVE", 0, FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_VERTICAL);
        QS_EDIT_REMOVE = qSEditEvent;
        QSEditEvent qSEditEvent2 = new QSEditEvent("QS_EDIT_ADD", 1, FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_LINE_HORIZONTAL);
        QS_EDIT_ADD = qSEditEvent2;
        QSEditEvent qSEditEvent3 = new QSEditEvent("QS_EDIT_MOVE", 2, 212);
        QS_EDIT_MOVE = qSEditEvent3;
        QSEditEvent qSEditEvent4 = new QSEditEvent("QS_EDIT_OPEN", 3, 213);
        QS_EDIT_OPEN = qSEditEvent4;
        QSEditEvent qSEditEvent5 = new QSEditEvent("QS_EDIT_CLOSED", 4, 214);
        QS_EDIT_CLOSED = qSEditEvent5;
        QSEditEvent qSEditEvent6 = new QSEditEvent("QS_EDIT_RESET", 5, 215);
        QS_EDIT_RESET = qSEditEvent6;
        QSEditEvent qSEditEvent7 = new QSEditEvent("QS_EDIT_RESIZE_LARGE", 6, 2122);
        QS_EDIT_RESIZE_LARGE = qSEditEvent7;
        QSEditEvent qSEditEvent8 = new QSEditEvent("QS_EDIT_RESIZE_SMALL", 7, 2123);
        QS_EDIT_RESIZE_SMALL = qSEditEvent8;
        QSEditEvent[] qSEditEventArr = {qSEditEvent, qSEditEvent2, qSEditEvent3, qSEditEvent4, qSEditEvent5, qSEditEvent6, qSEditEvent7, qSEditEvent8};
        $VALUES = qSEditEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(qSEditEventArr);
    }

    public QSEditEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static QSEditEvent valueOf(String str) {
        return (QSEditEvent) Enum.valueOf(QSEditEvent.class, str);
    }

    public static QSEditEvent[] values() {
        return (QSEditEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
