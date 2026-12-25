package com.android.systemui.statusbar.notification.stack.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class AccessibilityScrollEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccessibilityScrollEvent[] $VALUES;

    static {
        AccessibilityScrollEvent[] accessibilityScrollEventArr = {new AccessibilityScrollEvent("SCROLL_UP", 0), new AccessibilityScrollEvent("SCROLL_DOWN", 1)};
        $VALUES = accessibilityScrollEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accessibilityScrollEventArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AccessibilityScrollEvent valueOf(String str) {
        return (AccessibilityScrollEvent) Enum.valueOf(AccessibilityScrollEvent.class, str);
    }

    public static AccessibilityScrollEvent[] values() {
        return (AccessibilityScrollEvent[]) $VALUES.clone();
    }
}
