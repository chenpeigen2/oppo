package com.android.systemui.keyguard.shared.model;

import com.oplus.systemui.seedlingservice.flashlight.FlashlightLiveAlertCard;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ClockSize {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClockSize[] $VALUES;
    public static final ClockSize IMMERSED;
    public static final ClockSize LARGE;
    public static final ClockSize SMALL;

    static {
        ClockSize clockSize = new ClockSize(FlashlightLiveAlertCard.SIZE_SMALL, 0);
        SMALL = clockSize;
        ClockSize clockSize2 = new ClockSize("LARGE", 1);
        LARGE = clockSize2;
        ClockSize clockSize3 = new ClockSize("IMMERSED", 2);
        IMMERSED = clockSize3;
        ClockSize[] clockSizeArr = {clockSize, clockSize2, clockSize3};
        $VALUES = clockSizeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clockSizeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ClockSize valueOf(String str) {
        return (ClockSize) Enum.valueOf(ClockSize.class, str);
    }

    public static ClockSize[] values() {
        return (ClockSize[]) $VALUES.clone();
    }
}
