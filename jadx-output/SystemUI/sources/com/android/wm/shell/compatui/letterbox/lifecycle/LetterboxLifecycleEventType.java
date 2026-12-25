package com.android.wm.shell.compatui.letterbox.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LetterboxLifecycleEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LetterboxLifecycleEventType[] $VALUES;
    public static final LetterboxLifecycleEventType NONE = new LetterboxLifecycleEventType("NONE", 0);
    public static final LetterboxLifecycleEventType OPEN = new LetterboxLifecycleEventType("OPEN", 1);
    public static final LetterboxLifecycleEventType CLOSE = new LetterboxLifecycleEventType("CLOSE", 2);

    private static final /* synthetic */ LetterboxLifecycleEventType[] $values() {
        return new LetterboxLifecycleEventType[]{NONE, OPEN, CLOSE};
    }

    static {
        LetterboxLifecycleEventType[] letterboxLifecycleEventTypeArr$values = $values();
        $VALUES = letterboxLifecycleEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(letterboxLifecycleEventTypeArr$values);
    }

    private LetterboxLifecycleEventType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LetterboxLifecycleEventType valueOf(String str) {
        return (LetterboxLifecycleEventType) Enum.valueOf(LetterboxLifecycleEventType.class, str);
    }

    public static LetterboxLifecycleEventType[] values() {
        return (LetterboxLifecycleEventType[]) $VALUES.clone();
    }
}
