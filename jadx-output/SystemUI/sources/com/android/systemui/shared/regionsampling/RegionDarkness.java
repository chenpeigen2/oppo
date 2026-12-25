package com.android.systemui.shared.regionsampling;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RegionDarkness {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RegionDarkness[] $VALUES;
    public static final RegionDarkness DARK;
    public static final RegionDarkness DEFAULT;
    public static final RegionDarkness LIGHT;
    private final boolean isDark;

    static {
        RegionDarkness regionDarkness = new RegionDarkness("DEFAULT", 0, false);
        DEFAULT = regionDarkness;
        RegionDarkness regionDarkness2 = new RegionDarkness("DARK", 1, true);
        DARK = regionDarkness2;
        RegionDarkness regionDarkness3 = new RegionDarkness("LIGHT", 2, false);
        LIGHT = regionDarkness3;
        RegionDarkness[] regionDarknessArr = {regionDarkness, regionDarkness2, regionDarkness3};
        $VALUES = regionDarknessArr;
        $ENTRIES = EnumEntriesKt.enumEntries(regionDarknessArr);
    }

    public RegionDarkness(String str, int i, boolean z) {
        this.isDark = z;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RegionDarkness valueOf(String str) {
        return (RegionDarkness) Enum.valueOf(RegionDarkness.class, str);
    }

    public static RegionDarkness[] values() {
        return (RegionDarkness[]) $VALUES.clone();
    }

    public final boolean isDark() {
        return this.isDark;
    }
}
