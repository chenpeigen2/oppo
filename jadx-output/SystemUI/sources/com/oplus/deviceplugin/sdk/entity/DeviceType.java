package com.oplus.deviceplugin.sdk.entity;

import androidx.annotation.Keep;
import com.android.systemui.inputdevice.tutorial.ui.view.KeyboardTouchpadTutorialActivity;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@Keep
/* loaded from: classes.dex */
public final class DeviceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DeviceType[] $VALUES;
    public static final Companion Companion;
    private final String typeName;
    public static final DeviceType TV = new DeviceType("TV", 0, "tv");
    public static final DeviceType WATCH = new DeviceType("WATCH", 1, "watch");
    public static final DeviceType WRISTBAND = new DeviceType("WRISTBAND", 2, "wristband");
    public static final DeviceType HEADSET = new DeviceType("HEADSET", 3, "headset");
    public static final DeviceType LAMP = new DeviceType("LAMP", 4, "lamp");
    public static final DeviceType AIR_CONDITIONER = new DeviceType("AIR_CONDITIONER", 5, "air-conditioner");
    public static final DeviceType COMPUTER = new DeviceType("COMPUTER", 6, "computer");
    public static final DeviceType PAD = new DeviceType("PAD", 7, "pad");
    public static final DeviceType CAR = new DeviceType("CAR", 8, "car");
    public static final DeviceType MACBOOK = new DeviceType("MACBOOK", 9, "MACBOOK");
    public static final DeviceType IMAC = new DeviceType("IMAC", 10, "IMAC");
    public static final DeviceType PENCIL = new DeviceType("PENCIL", 11, "pencil");
    public static final DeviceType PHONE = new DeviceType("PHONE", 12, "phone");
    public static final DeviceType IPHONE = new DeviceType("IPHONE", 13, "iphone");
    public static final DeviceType CAMERA = new DeviceType("CAMERA", 14, "camera");
    public static final DeviceType KEYBOARD = new DeviceType("KEYBOARD", 15, KeyboardTouchpadTutorialActivity.INTENT_TUTORIAL_SCOPE_KEYBOARD);
    public static final DeviceType BTDEVICE = new DeviceType("BTDEVICE", 16, "bt-device");
    public static final DeviceType E_BADGE = new DeviceType("E_BADGE", 17, "e-badge");
    public static final DeviceType BT_AIRPODS = new DeviceType("BT_AIRPODS", 18, "bt-airpods");
    public static final DeviceType NAS_FEINIU = new DeviceType("NAS_FEINIU", 19, "nas-feiniu");
    public static final DeviceType BT_SONY = new DeviceType("BT_SONY", 20, "bt-sony");
    public static final DeviceType BT_EDIFIER = new DeviceType("BT_EDIFIER", 21, "bt-edifier");
    public static final DeviceType BT_BASEUS = new DeviceType("BT_BASEUS", 22, "bt-baseus");
    public static final DeviceType BT_CLEER = new DeviceType("BT_CLEER", 23, "bt-cleer");
    public static final DeviceType SMART_AIR_CONDITIONER = new DeviceType("SMART_AIR_CONDITIONER", 24, "smart_air_conditioner");
    public static final DeviceType SMART_WASH_MACHINE = new DeviceType("SMART_WASH_MACHINE", 25, "smart_wash_machine");
    public static final DeviceType SMART_WATER_HEATER = new DeviceType("SMART_WATER_HEATER", 26, "smart_water_heater");
    public static final DeviceType SMART_ELECTRIC_FAN = new DeviceType("SMART_ELECTRIC_FAN", 27, "smart_electric_fan");
    public static final DeviceType OTHER = new DeviceType("OTHER", 28, "other");
    public static final DeviceType Empty = new DeviceType("Empty", 29, "empty");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Companion {
        public final DeviceType getDeviceType(String str) {
            DeviceType deviceType;
            DeviceType[] deviceTypeArrValues = DeviceType.values();
            int length = deviceTypeArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    deviceType = null;
                    break;
                }
                deviceType = deviceTypeArrValues[i];
                if (Intrinsics.areEqual(deviceType.getTypeName(), str)) {
                    break;
                }
                i++;
            }
            return deviceType == null ? DeviceType.OTHER : deviceType;
        }
    }

    private static final /* synthetic */ DeviceType[] $values() {
        return new DeviceType[]{TV, WATCH, WRISTBAND, HEADSET, LAMP, AIR_CONDITIONER, COMPUTER, PAD, CAR, MACBOOK, IMAC, PENCIL, PHONE, IPHONE, CAMERA, KEYBOARD, BTDEVICE, E_BADGE, BT_AIRPODS, NAS_FEINIU, BT_SONY, BT_EDIFIER, BT_BASEUS, BT_CLEER, SMART_AIR_CONDITIONER, SMART_WASH_MACHINE, SMART_WATER_HEATER, SMART_ELECTRIC_FAN, OTHER, Empty};
    }

    static {
        DeviceType[] deviceTypeArr$values = $values();
        $VALUES = deviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(deviceTypeArr$values);
        Companion = new Companion();
    }

    private DeviceType(String str, int i, String str2) {
        this.typeName = str2;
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

    public final String getTypeName() {
        return this.typeName;
    }
}
