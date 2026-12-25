package com.android.personalcontext.ace.visualizer.embeddedscroll;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class LockedAxis {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LockedAxis[] $VALUES;
    public static final LockedAxis Horizontal;
    public static final LockedAxis Undecided;
    public static final LockedAxis Vertical;
    private final int axis;

    static {
        LockedAxis lockedAxis = new LockedAxis("Undecided", 0, 0);
        Undecided = lockedAxis;
        LockedAxis lockedAxis2 = new LockedAxis("Vertical", 1, 2);
        Vertical = lockedAxis2;
        LockedAxis lockedAxis3 = new LockedAxis("Horizontal", 2, 1);
        Horizontal = lockedAxis3;
        LockedAxis[] lockedAxisArr = {lockedAxis, lockedAxis2, lockedAxis3};
        $VALUES = lockedAxisArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lockedAxisArr);
    }

    public LockedAxis(String str, int i, int i2) {
        this.axis = i2;
    }

    public static /* synthetic */ void getAxis$annotations() {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LockedAxis valueOf(String str) {
        return (LockedAxis) Enum.valueOf(LockedAxis.class, str);
    }

    public static LockedAxis[] values() {
        return (LockedAxis[]) $VALUES.clone();
    }

    public final int getAxis() {
        return this.axis;
    }
}
