package com.android.systemui.inputdevice.tutorial.data.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DeviceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeviceType[] $VALUES;
    public static final DeviceType KEYBOARD;
    public static final DeviceType TOUCHPAD;

    static {
        DeviceType deviceType = new DeviceType("KEYBOARD", 0);
        KEYBOARD = deviceType;
        DeviceType deviceType2 = new DeviceType("TOUCHPAD", 1);
        TOUCHPAD = deviceType2;
        DeviceType[] deviceTypeArr = {deviceType, deviceType2};
        $VALUES = deviceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceTypeArr);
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
