package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes.dex */
public final class BatteryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BatteryType[] $VALUES;
    public static final BatteryType SINGLE = new BatteryType("SINGLE", 0);
    public static final BatteryType LEFT = new BatteryType("LEFT", 1);
    public static final BatteryType RIGHT = new BatteryType("RIGHT", 2);
    public static final BatteryType BINAURAL = new BatteryType("BINAURAL", 3);
    public static final BatteryType BOX = new BatteryType("BOX", 4);

    private static final /* synthetic */ BatteryType[] $values() {
        return new BatteryType[]{SINGLE, LEFT, RIGHT, BINAURAL, BOX};
    }

    static {
        BatteryType[] batteryTypeArr$values = $values();
        $VALUES = batteryTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(batteryTypeArr$values);
    }

    private BatteryType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BatteryType valueOf(String str) {
        return (BatteryType) Enum.valueOf(BatteryType.class, str);
    }

    public static BatteryType[] values() {
        return (BatteryType[]) $VALUES.clone();
    }
}
