package com.oplus.pantaconnect.sdk;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DeviceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceType[] $VALUES;
    public static final DeviceType ALL = new DeviceType("ALL", 0);
    public static final DeviceType SMART_WATCH = new DeviceType("SMART_WATCH", 1);
    public static final DeviceType TWS_HEADPHONES = new DeviceType("TWS_HEADPHONES", 2);
    public static final DeviceType NECK_MOUNTED_HEADPHONES = new DeviceType("NECK_MOUNTED_HEADPHONES", 3);
    public static final DeviceType TV = new DeviceType("TV", 4);
    public static final DeviceType PC = new DeviceType("PC", 5);
    public static final DeviceType BRACELET = new DeviceType("BRACELET", 6);
    public static final DeviceType PHONE = new DeviceType("PHONE", 7);
    public static final DeviceType PAD = new DeviceType("PAD", 8);
    public static final DeviceType MACBOOK = new DeviceType("MACBOOK", 9);
    public static final DeviceType IMAC = new DeviceType("IMAC", 10);
    public static final DeviceType UNSPECIFIED = new DeviceType("UNSPECIFIED", 11);

    private static final /* synthetic */ DeviceType[] $values() {
        return new DeviceType[]{ALL, SMART_WATCH, TWS_HEADPHONES, NECK_MOUNTED_HEADPHONES, TV, PC, BRACELET, PHONE, PAD, MACBOOK, IMAC, UNSPECIFIED};
    }

    static {
        DeviceType[] deviceTypeArr$values = $values();
        $VALUES = deviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceTypeArr$values);
    }

    private DeviceType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DeviceType valueOf(String str) {
        return (DeviceType) Enum.valueOf(DeviceType.class, str);
    }

    public static DeviceType[] values() {
        return (DeviceType[]) $VALUES.clone();
    }
}
