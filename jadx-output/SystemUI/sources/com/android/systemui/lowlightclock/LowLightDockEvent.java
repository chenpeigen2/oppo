package com.android.systemui.lowlightclock;

import com.android.internal.logging.UiEventLogger;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LowLightDockEvent implements UiEventLogger.UiEventEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LowLightDockEvent[] $VALUES;
    public static final LowLightDockEvent AMBIENT_LIGHT_TO_DARK;
    public static final LowLightDockEvent AMBIENT_LIGHT_TO_LIGHT;
    private final int id;

    static {
        LowLightDockEvent lowLightDockEvent = new LowLightDockEvent("AMBIENT_LIGHT_TO_DARK", 0, 999);
        AMBIENT_LIGHT_TO_DARK = lowLightDockEvent;
        LowLightDockEvent lowLightDockEvent2 = new LowLightDockEvent("LOW_LIGHT_STARTED", 1, 1000);
        LowLightDockEvent lowLightDockEvent3 = new LowLightDockEvent("AMBIENT_LIGHT_TO_LIGHT", 2, 1001);
        AMBIENT_LIGHT_TO_LIGHT = lowLightDockEvent3;
        LowLightDockEvent[] lowLightDockEventArr = {lowLightDockEvent, lowLightDockEvent2, lowLightDockEvent3, new LowLightDockEvent("LOW_LIGHT_STOPPED", 3, 1002)};
        $VALUES = lowLightDockEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lowLightDockEventArr);
    }

    public LowLightDockEvent(String str, int i, int i2) {
        this.id = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LowLightDockEvent valueOf(String str) {
        return (LowLightDockEvent) Enum.valueOf(LowLightDockEvent.class, str);
    }

    public static LowLightDockEvent[] values() {
        return (LowLightDockEvent[]) $VALUES.clone();
    }

    public int getId() {
        return this.id;
    }
}
