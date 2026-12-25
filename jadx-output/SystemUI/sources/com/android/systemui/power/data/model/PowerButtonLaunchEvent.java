package com.android.systemui.power.data.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PowerButtonLaunchEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PowerButtonLaunchEvent[] $VALUES;

    static {
        PowerButtonLaunchEvent[] powerButtonLaunchEventArr = {new PowerButtonLaunchEvent("LAUNCH_FROM_ENTERED", 0), new PowerButtonLaunchEvent("LAUNCH_FROM_NOT_ENTERED", 1)};
        $VALUES = powerButtonLaunchEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(powerButtonLaunchEventArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PowerButtonLaunchEvent valueOf(String str) {
        return (PowerButtonLaunchEvent) Enum.valueOf(PowerButtonLaunchEvent.class, str);
    }

    public static PowerButtonLaunchEvent[] values() {
        return (PowerButtonLaunchEvent[]) $VALUES.clone();
    }
}
