package com.android.systemui.common.ui.compose.windowinsets;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CutoutLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CutoutLocation[] $VALUES;
    public static final CutoutLocation CENTER;
    public static final CutoutLocation LEFT;
    public static final CutoutLocation NONE;
    public static final CutoutLocation RIGHT;

    static {
        CutoutLocation cutoutLocation = new CutoutLocation("NONE", 0);
        NONE = cutoutLocation;
        CutoutLocation cutoutLocation2 = new CutoutLocation("CENTER", 1);
        CENTER = cutoutLocation2;
        CutoutLocation cutoutLocation3 = new CutoutLocation("LEFT", 2);
        LEFT = cutoutLocation3;
        CutoutLocation cutoutLocation4 = new CutoutLocation("RIGHT", 3);
        RIGHT = cutoutLocation4;
        CutoutLocation[] cutoutLocationArr = {cutoutLocation, cutoutLocation2, cutoutLocation3, cutoutLocation4};
        $VALUES = cutoutLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cutoutLocationArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CutoutLocation valueOf(String str) {
        return (CutoutLocation) Enum.valueOf(CutoutLocation.class, str);
    }

    public static CutoutLocation[] values() {
        return (CutoutLocation[]) $VALUES.clone();
    }
}
