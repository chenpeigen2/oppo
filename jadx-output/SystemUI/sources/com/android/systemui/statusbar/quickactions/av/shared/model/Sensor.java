package com.android.systemui.statusbar.quickactions.av.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class Sensor {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Sensor[] $VALUES;
    public static final Sensor CAMERA;
    public static final Sensor MICROPHONE;

    static {
        Sensor sensor = new Sensor("CAMERA", 0);
        CAMERA = sensor;
        Sensor sensor2 = new Sensor("MICROPHONE", 1);
        MICROPHONE = sensor2;
        Sensor[] sensorArr = {sensor, sensor2};
        $VALUES = sensorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sensorArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static Sensor valueOf(String str) {
        return (Sensor) Enum.valueOf(Sensor.class, str);
    }

    public static Sensor[] values() {
        return (Sensor[]) $VALUES.clone();
    }
}
