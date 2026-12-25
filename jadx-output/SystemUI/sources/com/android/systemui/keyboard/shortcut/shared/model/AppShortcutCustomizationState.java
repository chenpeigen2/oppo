package com.android.systemui.keyboard.shortcut.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AppShortcutCustomizationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AppShortcutCustomizationState[] $VALUES;
    public static final AppShortcutCustomizationState CUSTOMIZED;
    public static final AppShortcutCustomizationState NOT_CUSTOMIZED;

    static {
        AppShortcutCustomizationState appShortcutCustomizationState = new AppShortcutCustomizationState("NOT_CUSTOMIZED", 0);
        NOT_CUSTOMIZED = appShortcutCustomizationState;
        AppShortcutCustomizationState appShortcutCustomizationState2 = new AppShortcutCustomizationState("CUSTOMIZED", 1);
        CUSTOMIZED = appShortcutCustomizationState2;
        AppShortcutCustomizationState[] appShortcutCustomizationStateArr = {appShortcutCustomizationState, appShortcutCustomizationState2};
        $VALUES = appShortcutCustomizationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(appShortcutCustomizationStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AppShortcutCustomizationState valueOf(String str) {
        return (AppShortcutCustomizationState) Enum.valueOf(AppShortcutCustomizationState.class, str);
    }

    public static AppShortcutCustomizationState[] values() {
        return (AppShortcutCustomizationState[]) $VALUES.clone();
    }
}
