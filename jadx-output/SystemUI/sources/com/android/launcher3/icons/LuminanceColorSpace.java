package com.android.launcher3.icons;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class LuminanceColorSpace {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LuminanceColorSpace[] $VALUES;
    public static final LuminanceColorSpace LAB;

    static {
        LuminanceColorSpace luminanceColorSpace = new LuminanceColorSpace("HSL", 0);
        LuminanceColorSpace luminanceColorSpace2 = new LuminanceColorSpace("LAB", 1);
        LAB = luminanceColorSpace2;
        LuminanceColorSpace[] luminanceColorSpaceArr = {luminanceColorSpace, luminanceColorSpace2};
        $VALUES = luminanceColorSpaceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(luminanceColorSpaceArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LuminanceColorSpace valueOf(String str) {
        return (LuminanceColorSpace) Enum.valueOf(LuminanceColorSpace.class, str);
    }

    public static LuminanceColorSpace[] values() {
        return (LuminanceColorSpace[]) $VALUES.clone();
    }
}
