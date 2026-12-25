package com.android.systemui.statusbar.chips.uievents;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class StatusBarChipUiEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusBarChipUiEvent[] $VALUES;
    public static final StatusBarChipUiEvent STATUS_BAR_CHIP_ADDED;
    public static final StatusBarChipUiEvent STATUS_BAR_CHIP_REMOVED;
    public static final StatusBarChipUiEvent STATUS_BAR_CHIP_TAP_TO_HIDE;
    public static final StatusBarChipUiEvent STATUS_BAR_CHIP_TAP_TO_SHOW;
    public static final StatusBarChipUiEvent STATUS_BAR_NEW_CHIP_CALL;
    public static final StatusBarChipUiEvent STATUS_BAR_NEW_CHIP_CAST_TO_OTHER_DEVICE;
    public static final StatusBarChipUiEvent STATUS_BAR_NEW_CHIP_NOTIFICATION;
    public static final StatusBarChipUiEvent STATUS_BAR_NEW_CHIP_SCREEN_RECORD;
    public static final StatusBarChipUiEvent STATUS_BAR_NEW_CHIP_SHARE_TO_APP;
    private final int _id;

    static {
        StatusBarChipUiEvent statusBarChipUiEvent = new StatusBarChipUiEvent("STATUS_BAR_NEW_CHIP_CALL", 0, 2211);
        STATUS_BAR_NEW_CHIP_CALL = statusBarChipUiEvent;
        StatusBarChipUiEvent statusBarChipUiEvent2 = new StatusBarChipUiEvent("STATUS_BAR_NEW_CHIP_SCREEN_RECORD", 1, 2212);
        STATUS_BAR_NEW_CHIP_SCREEN_RECORD = statusBarChipUiEvent2;
        StatusBarChipUiEvent statusBarChipUiEvent3 = new StatusBarChipUiEvent("STATUS_BAR_NEW_CHIP_SHARE_TO_APP", 2, 2213);
        STATUS_BAR_NEW_CHIP_SHARE_TO_APP = statusBarChipUiEvent3;
        StatusBarChipUiEvent statusBarChipUiEvent4 = new StatusBarChipUiEvent("STATUS_BAR_NEW_CHIP_CAST_TO_OTHER_DEVICE", 3, 2214);
        STATUS_BAR_NEW_CHIP_CAST_TO_OTHER_DEVICE = statusBarChipUiEvent4;
        StatusBarChipUiEvent statusBarChipUiEvent5 = new StatusBarChipUiEvent("STATUS_BAR_NEW_CHIP_NOTIFICATION", 4, 2215);
        STATUS_BAR_NEW_CHIP_NOTIFICATION = statusBarChipUiEvent5;
        StatusBarChipUiEvent statusBarChipUiEvent6 = new StatusBarChipUiEvent("STATUS_BAR_CHIP_ADDED", 5, 2259);
        STATUS_BAR_CHIP_ADDED = statusBarChipUiEvent6;
        StatusBarChipUiEvent statusBarChipUiEvent7 = new StatusBarChipUiEvent("STATUS_BAR_CHIP_REMOVED", 6, 2216);
        STATUS_BAR_CHIP_REMOVED = statusBarChipUiEvent7;
        StatusBarChipUiEvent statusBarChipUiEvent8 = new StatusBarChipUiEvent("STATUS_BAR_CHIP_TAP_TO_SHOW", 7, 2217);
        STATUS_BAR_CHIP_TAP_TO_SHOW = statusBarChipUiEvent8;
        StatusBarChipUiEvent statusBarChipUiEvent9 = new StatusBarChipUiEvent("STATUS_BAR_CHIP_TAP_TO_HIDE", 8, 2218);
        STATUS_BAR_CHIP_TAP_TO_HIDE = statusBarChipUiEvent9;
        StatusBarChipUiEvent[] statusBarChipUiEventArr = {statusBarChipUiEvent, statusBarChipUiEvent2, statusBarChipUiEvent3, statusBarChipUiEvent4, statusBarChipUiEvent5, statusBarChipUiEvent6, statusBarChipUiEvent7, statusBarChipUiEvent8, statusBarChipUiEvent9};
        $VALUES = statusBarChipUiEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusBarChipUiEventArr);
    }

    public StatusBarChipUiEvent(String str, int i, int i2) {
        this._id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static StatusBarChipUiEvent valueOf(String str) {
        return (StatusBarChipUiEvent) Enum.valueOf(StatusBarChipUiEvent.class, str);
    }

    public static StatusBarChipUiEvent[] values() {
        return (StatusBarChipUiEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this._id;
    }
}
