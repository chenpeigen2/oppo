package com.android.systemui.bluetooth.qsdialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DeviceItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeviceItemType[] $VALUES;
    public static final DeviceItemType ACTIVE_MEDIA_BLUETOOTH_DEVICE;
    public static final DeviceItemType AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE;
    public static final DeviceItemType AVAILABLE_AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE;
    public static final DeviceItemType AVAILABLE_MEDIA_BLUETOOTH_DEVICE;
    public static final DeviceItemType CONNECTED_BLUETOOTH_DEVICE;
    public static final DeviceItemType SAVED_BLUETOOTH_DEVICE;

    static {
        DeviceItemType deviceItemType = new DeviceItemType("ACTIVE_MEDIA_BLUETOOTH_DEVICE", 0);
        ACTIVE_MEDIA_BLUETOOTH_DEVICE = deviceItemType;
        DeviceItemType deviceItemType2 = new DeviceItemType("AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE", 1);
        AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE = deviceItemType2;
        DeviceItemType deviceItemType3 = new DeviceItemType("AVAILABLE_AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE", 2);
        AVAILABLE_AUDIO_SHARING_MEDIA_BLUETOOTH_DEVICE = deviceItemType3;
        DeviceItemType deviceItemType4 = new DeviceItemType("AVAILABLE_MEDIA_BLUETOOTH_DEVICE", 3);
        AVAILABLE_MEDIA_BLUETOOTH_DEVICE = deviceItemType4;
        DeviceItemType deviceItemType5 = new DeviceItemType("CONNECTED_BLUETOOTH_DEVICE", 4);
        CONNECTED_BLUETOOTH_DEVICE = deviceItemType5;
        DeviceItemType deviceItemType6 = new DeviceItemType("SAVED_BLUETOOTH_DEVICE", 5);
        SAVED_BLUETOOTH_DEVICE = deviceItemType6;
        DeviceItemType[] deviceItemTypeArr = {deviceItemType, deviceItemType2, deviceItemType3, deviceItemType4, deviceItemType5, deviceItemType6};
        $VALUES = deviceItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceItemTypeArr);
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
