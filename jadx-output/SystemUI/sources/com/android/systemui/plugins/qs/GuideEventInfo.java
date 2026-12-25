package com.android.systemui.plugins.qs;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class GuideEventInfo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GuideEventInfo[] $VALUES;
    public static final GuideEventInfo ENTER = new GuideEventInfo("ENTER", 0);
    public static final GuideEventInfo EXIT = new GuideEventInfo("EXIT", 1);
    public static final GuideEventInfo NONE = new GuideEventInfo("NONE", 2);

    private static final /* synthetic */ GuideEventInfo[] $values() {
        return new GuideEventInfo[]{ENTER, EXIT, NONE};
    }

    static {
        GuideEventInfo[] guideEventInfoArr$values = $values();
        $VALUES = guideEventInfoArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(guideEventInfoArr$values);
    }

    private GuideEventInfo(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GuideEventInfo valueOf(String str) {
        return (GuideEventInfo) Enum.valueOf(GuideEventInfo.class, str);
    }

    public static GuideEventInfo[] values() {
        return (GuideEventInfo[]) $VALUES.clone();
    }
}
