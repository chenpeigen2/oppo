package com.android.personalcontext.ace.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EmbeddedScrollEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EmbeddedScrollEventType[] $VALUES;
    public static final EmbeddedScrollEventType SCROLL_DELTA;
    public static final EmbeddedScrollEventType SCROLL_START;
    public static final EmbeddedScrollEventType SCROLL_STOP;

    static {
        EmbeddedScrollEventType embeddedScrollEventType = new EmbeddedScrollEventType("SCROLL_START", 0);
        SCROLL_START = embeddedScrollEventType;
        EmbeddedScrollEventType embeddedScrollEventType2 = new EmbeddedScrollEventType("SCROLL_DELTA", 1);
        SCROLL_DELTA = embeddedScrollEventType2;
        EmbeddedScrollEventType embeddedScrollEventType3 = new EmbeddedScrollEventType("SCROLL_STOP", 2);
        SCROLL_STOP = embeddedScrollEventType3;
        EmbeddedScrollEventType[] embeddedScrollEventTypeArr = {embeddedScrollEventType, embeddedScrollEventType2, embeddedScrollEventType3};
        $VALUES = embeddedScrollEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(embeddedScrollEventTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EmbeddedScrollEventType valueOf(String str) {
        return (EmbeddedScrollEventType) Enum.valueOf(EmbeddedScrollEventType.class, str);
    }

    public static EmbeddedScrollEventType[] values() {
        return (EmbeddedScrollEventType[]) $VALUES.clone();
    }
}
