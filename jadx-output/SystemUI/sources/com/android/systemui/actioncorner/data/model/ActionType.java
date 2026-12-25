package com.android.systemui.actioncorner.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionType[] $VALUES;
    public static final ActionType HOME;
    public static final ActionType LOCKSCREEN;
    public static final ActionType NONE;
    public static final ActionType NOTIFICATIONS;
    public static final ActionType OVERVIEW;
    public static final ActionType QUICK_SETTINGS;

    static {
        ActionType actionType = new ActionType("NONE", 0);
        NONE = actionType;
        ActionType actionType2 = new ActionType("HOME", 1);
        HOME = actionType2;
        ActionType actionType3 = new ActionType("OVERVIEW", 2);
        OVERVIEW = actionType3;
        ActionType actionType4 = new ActionType("NOTIFICATIONS", 3);
        NOTIFICATIONS = actionType4;
        ActionType actionType5 = new ActionType("QUICK_SETTINGS", 4);
        QUICK_SETTINGS = actionType5;
        ActionType actionType6 = new ActionType("LOCKSCREEN", 5);
        LOCKSCREEN = actionType6;
        ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6, new ActionType("NOTE", 6), new ActionType("TOGGLE_DESKTOP_HOME_SCREEN_PEEK", 7)};
        $VALUES = actionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ActionType valueOf(String str) {
        return (ActionType) Enum.valueOf(ActionType.class, str);
    }

    public static ActionType[] values() {
        return (ActionType[]) $VALUES.clone();
    }
}
