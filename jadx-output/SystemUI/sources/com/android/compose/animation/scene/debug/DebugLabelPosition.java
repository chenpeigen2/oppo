package com.android.compose.animation.scene.debug;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DebugLabelPosition {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DebugLabelPosition[] $VALUES;
    public static final DebugLabelPosition BottomRight;
    public static final DebugLabelPosition CenterLow;
    public static final DebugLabelPosition CenterTop;

    static {
        DebugLabelPosition debugLabelPosition = new DebugLabelPosition("TopLeft", 0);
        DebugLabelPosition debugLabelPosition2 = new DebugLabelPosition("TopRight", 1);
        DebugLabelPosition debugLabelPosition3 = new DebugLabelPosition("BottomLeft", 2);
        DebugLabelPosition debugLabelPosition4 = new DebugLabelPosition("BottomRight", 3);
        BottomRight = debugLabelPosition4;
        DebugLabelPosition debugLabelPosition5 = new DebugLabelPosition("Center", 4);
        DebugLabelPosition debugLabelPosition6 = new DebugLabelPosition("CenterTop", 5);
        CenterTop = debugLabelPosition6;
        DebugLabelPosition debugLabelPosition7 = new DebugLabelPosition("CenterBottom", 6);
        DebugLabelPosition debugLabelPosition8 = new DebugLabelPosition("CenterHigh", 7);
        DebugLabelPosition debugLabelPosition9 = new DebugLabelPosition("CenterLow", 8);
        CenterLow = debugLabelPosition9;
        DebugLabelPosition[] debugLabelPositionArr = {debugLabelPosition, debugLabelPosition2, debugLabelPosition3, debugLabelPosition4, debugLabelPosition5, debugLabelPosition6, debugLabelPosition7, debugLabelPosition8, debugLabelPosition9};
        $VALUES = debugLabelPositionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(debugLabelPositionArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DebugLabelPosition valueOf(String str) {
        return (DebugLabelPosition) Enum.valueOf(DebugLabelPosition.class, str);
    }

    public static DebugLabelPosition[] values() {
        return (DebugLabelPosition[]) $VALUES.clone();
    }
}
