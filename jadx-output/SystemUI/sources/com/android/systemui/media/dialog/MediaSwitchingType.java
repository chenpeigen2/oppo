package com.android.systemui.media.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaSwitchingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MediaSwitchingType[] $VALUES;
    public static final MediaSwitchingType ALL;
    public static final MediaSwitchingType INPUT;
    public static final MediaSwitchingType OUTPUT;

    static {
        MediaSwitchingType mediaSwitchingType = new MediaSwitchingType("ALL", 0);
        ALL = mediaSwitchingType;
        MediaSwitchingType mediaSwitchingType2 = new MediaSwitchingType("INPUT", 1);
        INPUT = mediaSwitchingType2;
        MediaSwitchingType mediaSwitchingType3 = new MediaSwitchingType("OUTPUT", 2);
        OUTPUT = mediaSwitchingType3;
        MediaSwitchingType[] mediaSwitchingTypeArr = {mediaSwitchingType, mediaSwitchingType2, mediaSwitchingType3};
        $VALUES = mediaSwitchingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaSwitchingTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MediaSwitchingType valueOf(String str) {
        return (MediaSwitchingType) Enum.valueOf(MediaSwitchingType.class, str);
    }

    public static MediaSwitchingType[] values() {
        return (MediaSwitchingType[]) $VALUES.clone();
    }
}
