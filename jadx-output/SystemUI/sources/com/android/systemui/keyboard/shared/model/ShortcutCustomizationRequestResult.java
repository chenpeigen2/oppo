package com.android.systemui.keyboard.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCustomizationRequestResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShortcutCustomizationRequestResult[] $VALUES;
    public static final ShortcutCustomizationRequestResult ERROR_OTHER;
    public static final ShortcutCustomizationRequestResult ERROR_RESERVED_COMBINATION;
    public static final ShortcutCustomizationRequestResult SUCCESS;

    static {
        ShortcutCustomizationRequestResult shortcutCustomizationRequestResult = new ShortcutCustomizationRequestResult("SUCCESS", 0);
        SUCCESS = shortcutCustomizationRequestResult;
        ShortcutCustomizationRequestResult shortcutCustomizationRequestResult2 = new ShortcutCustomizationRequestResult("ERROR_RESERVED_COMBINATION", 1);
        ERROR_RESERVED_COMBINATION = shortcutCustomizationRequestResult2;
        ShortcutCustomizationRequestResult shortcutCustomizationRequestResult3 = new ShortcutCustomizationRequestResult("ERROR_OTHER", 2);
        ERROR_OTHER = shortcutCustomizationRequestResult3;
        ShortcutCustomizationRequestResult[] shortcutCustomizationRequestResultArr = {shortcutCustomizationRequestResult, shortcutCustomizationRequestResult2, shortcutCustomizationRequestResult3};
        $VALUES = shortcutCustomizationRequestResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shortcutCustomizationRequestResultArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ShortcutCustomizationRequestResult valueOf(String str) {
        return (ShortcutCustomizationRequestResult) Enum.valueOf(ShortcutCustomizationRequestResult.class, str);
    }

    public static ShortcutCustomizationRequestResult[] values() {
        return (ShortcutCustomizationRequestResult[]) $VALUES.clone();
    }
}
