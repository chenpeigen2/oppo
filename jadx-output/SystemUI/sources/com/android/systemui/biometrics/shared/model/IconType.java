package com.android.systemui.biometrics.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IconType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IconType[] $VALUES;
    public static final IconType SETTING;

    static {
        IconType iconType = new IconType("PASSWORD", 0);
        IconType iconType2 = new IconType("QR_CODE", 1);
        IconType iconType3 = new IconType("ACCOUNT", 2);
        IconType iconType4 = new IconType("GENERIC", 3);
        IconType iconType5 = new IconType("SETTING", 4);
        SETTING = iconType5;
        IconType[] iconTypeArr = {iconType, iconType2, iconType3, iconType4, iconType5, new IconType("RESET", 5), new IconType("MESSAGE", 6), new IconType("SUPERVISED", 7)};
        $VALUES = iconTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iconTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static IconType valueOf(String str) {
        return (IconType) Enum.valueOf(IconType.class, str);
    }

    public static IconType[] values() {
        return (IconType[]) $VALUES.clone();
    }
}
