package com.android.systemui.accessibility.floatingmenu;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class MenuPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MenuPosition[] $VALUES;
    public static final MenuPosition BOTTOM_LEFT;
    public static final MenuPosition BOTTOM_RIGHT;
    public static final MenuPosition TOP_LEFT;
    public static final MenuPosition TOP_RIGHT;

    static {
        MenuPosition menuPosition = new MenuPosition("TOP_LEFT", 0);
        TOP_LEFT = menuPosition;
        MenuPosition menuPosition2 = new MenuPosition("TOP_RIGHT", 1);
        TOP_RIGHT = menuPosition2;
        MenuPosition menuPosition3 = new MenuPosition("BOTTOM_LEFT", 2);
        BOTTOM_LEFT = menuPosition3;
        MenuPosition menuPosition4 = new MenuPosition("BOTTOM_RIGHT", 3);
        BOTTOM_RIGHT = menuPosition4;
        MenuPosition[] menuPositionArr = {menuPosition, menuPosition2, menuPosition3, menuPosition4};
        $VALUES = menuPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(menuPositionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MenuPosition valueOf(String str) {
        return (MenuPosition) Enum.valueOf(MenuPosition.class, str);
    }

    public static MenuPosition[] values() {
        return (MenuPosition[]) $VALUES.clone();
    }
}
