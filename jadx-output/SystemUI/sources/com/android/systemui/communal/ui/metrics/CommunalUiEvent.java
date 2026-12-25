package com.android.systemui.communal.ui.metrics;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CommunalUiEvent[] $VALUES;
    public static final CommunalUiEvent COMMUNAL_HUB_WIDGET_EXPAND_BY_ACCESSIBILITY_BUTTON;
    public static final CommunalUiEvent COMMUNAL_HUB_WIDGET_HIDE_ACCESSIBILITY_RESIZE_BUTTONS;
    public static final CommunalUiEvent COMMUNAL_HUB_WIDGET_SHOW_ACCESSIBILITY_RESIZE_BUTTONS;
    public static final CommunalUiEvent COMMUNAL_HUB_WIDGET_SHRINK_BY_ACCESSIBILITY_BUTTON;
    private final int eventId;

    static {
        CommunalUiEvent communalUiEvent = new CommunalUiEvent("COMMUNAL_HUB_WIDGET_SHOW_ACCESSIBILITY_RESIZE_BUTTONS", 0, 2573);
        COMMUNAL_HUB_WIDGET_SHOW_ACCESSIBILITY_RESIZE_BUTTONS = communalUiEvent;
        CommunalUiEvent communalUiEvent2 = new CommunalUiEvent("COMMUNAL_HUB_WIDGET_HIDE_ACCESSIBILITY_RESIZE_BUTTONS", 1, 2574);
        COMMUNAL_HUB_WIDGET_HIDE_ACCESSIBILITY_RESIZE_BUTTONS = communalUiEvent2;
        CommunalUiEvent communalUiEvent3 = new CommunalUiEvent("COMMUNAL_HUB_WIDGET_EXPAND_BY_ACCESSIBILITY_BUTTON", 2, 2575);
        COMMUNAL_HUB_WIDGET_EXPAND_BY_ACCESSIBILITY_BUTTON = communalUiEvent3;
        CommunalUiEvent communalUiEvent4 = new CommunalUiEvent("COMMUNAL_HUB_WIDGET_SHRINK_BY_ACCESSIBILITY_BUTTON", 3, 2576);
        COMMUNAL_HUB_WIDGET_SHRINK_BY_ACCESSIBILITY_BUTTON = communalUiEvent4;
        CommunalUiEvent[] communalUiEventArr = {communalUiEvent, communalUiEvent2, communalUiEvent3, communalUiEvent4};
        $VALUES = communalUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(communalUiEventArr);
    }

    public CommunalUiEvent(String str, int i, int i2) {
        this.eventId = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CommunalUiEvent valueOf(String str) {
        return (CommunalUiEvent) Enum.valueOf(CommunalUiEvent.class, str);
    }

    public static CommunalUiEvent[] values() {
        return (CommunalUiEvent[]) $VALUES.clone();
    }

    public final int getEventId() {
        return this.eventId;
    }

    public int getId() {
        return this.eventId;
    }
}
