package com.android.systemui.statusbar.phone;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class HoverTheme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ HoverTheme[] $VALUES;
    public static final HoverTheme DARK;
    public static final HoverTheme LIGHT;

    static {
        HoverTheme hoverTheme = new HoverTheme("LIGHT", 0);
        LIGHT = hoverTheme;
        HoverTheme hoverTheme2 = new HoverTheme("DARK", 1);
        DARK = hoverTheme2;
        HoverTheme[] hoverThemeArr = {hoverTheme, hoverTheme2};
        $VALUES = hoverThemeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(hoverThemeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static HoverTheme valueOf(String str) {
        return (HoverTheme) Enum.valueOf(HoverTheme.class, str);
    }

    public static HoverTheme[] values() {
        return (HoverTheme[]) $VALUES.clone();
    }
}
