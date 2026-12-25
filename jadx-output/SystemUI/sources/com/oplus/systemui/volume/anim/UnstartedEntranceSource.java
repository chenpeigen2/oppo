package com.oplus.systemui.volume.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UnstartedEntranceSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UnstartedEntranceSource[] $VALUES;
    public static final UnstartedEntranceSource HANDOFF_ADD;
    public static final UnstartedEntranceSource HANDOFF_MOVE;
    public static final UnstartedEntranceSource REMOVE;

    static {
        UnstartedEntranceSource unstartedEntranceSource = new UnstartedEntranceSource("HANDOFF_ADD", 0);
        HANDOFF_ADD = unstartedEntranceSource;
        UnstartedEntranceSource unstartedEntranceSource2 = new UnstartedEntranceSource("HANDOFF_MOVE", 1);
        HANDOFF_MOVE = unstartedEntranceSource2;
        UnstartedEntranceSource unstartedEntranceSource3 = new UnstartedEntranceSource("REMOVE", 2);
        REMOVE = unstartedEntranceSource3;
        UnstartedEntranceSource[] unstartedEntranceSourceArr = {unstartedEntranceSource, unstartedEntranceSource2, unstartedEntranceSource3};
        $VALUES = unstartedEntranceSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(unstartedEntranceSourceArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UnstartedEntranceSource valueOf(String str) {
        return (UnstartedEntranceSource) Enum.valueOf(UnstartedEntranceSource.class, str);
    }

    public static UnstartedEntranceSource[] values() {
        return (UnstartedEntranceSource[]) $VALUES.clone();
    }
}
