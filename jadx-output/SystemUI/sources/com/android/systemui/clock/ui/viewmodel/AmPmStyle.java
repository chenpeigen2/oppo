package com.android.systemui.clock.ui.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AmPmStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AmPmStyle[] $VALUES;
    public static final AmPmStyle Gone = null;
    public static final AmPmStyle Shown;

    static {
        AmPmStyle amPmStyle = new AmPmStyle("Shown", 0);
        Shown = amPmStyle;
        AmPmStyle[] amPmStyleArr = {amPmStyle, new AmPmStyle("Gone", 1)};
        $VALUES = amPmStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(amPmStyleArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AmPmStyle valueOf(String str) {
        return (AmPmStyle) Enum.valueOf(AmPmStyle.class, str);
    }

    public static AmPmStyle[] values() {
        return (AmPmStyle[]) $VALUES.clone();
    }
}
