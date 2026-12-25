package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes.dex */
public final class DeviceItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceItemType[] $VALUES;
    public static final DeviceItemType SINGLE = new DeviceItemType("SINGLE", 0);
    public static final DeviceItemType PACKER = new DeviceItemType("PACKER", 1);
    public static final DeviceItemType TEST = new DeviceItemType("TEST", 2);

    private static final /* synthetic */ DeviceItemType[] $values() {
        return new DeviceItemType[]{SINGLE, PACKER, TEST};
    }

    static {
        DeviceItemType[] deviceItemTypeArr$values = $values();
        $VALUES = deviceItemTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceItemTypeArr$values);
    }

    private DeviceItemType(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DeviceItemType valueOf(String str) {
        return (DeviceItemType) Enum.valueOf(DeviceItemType.class, str);
    }

    public static DeviceItemType[] values() {
        return (DeviceItemType[]) $VALUES.clone();
    }
}
