package com.android.systemui.statusbar.pipeline.battery.domain.interactor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BatteryAttributionModel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BatteryAttributionModel[] $VALUES;
    public static final BatteryAttributionModel Charging;
    public static final BatteryAttributionModel Defend;
    public static final BatteryAttributionModel PowerSave;
    public static final BatteryAttributionModel Unknown;

    static {
        BatteryAttributionModel batteryAttributionModel = new BatteryAttributionModel("Defend", 0);
        Defend = batteryAttributionModel;
        BatteryAttributionModel batteryAttributionModel2 = new BatteryAttributionModel("PowerSave", 1);
        PowerSave = batteryAttributionModel2;
        BatteryAttributionModel batteryAttributionModel3 = new BatteryAttributionModel("Charging", 2);
        Charging = batteryAttributionModel3;
        BatteryAttributionModel batteryAttributionModel4 = new BatteryAttributionModel("Unknown", 3);
        Unknown = batteryAttributionModel4;
        BatteryAttributionModel[] batteryAttributionModelArr = {batteryAttributionModel, batteryAttributionModel2, batteryAttributionModel3, batteryAttributionModel4};
        $VALUES = batteryAttributionModelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(batteryAttributionModelArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BatteryAttributionModel valueOf(String str) {
        return (BatteryAttributionModel) Enum.valueOf(BatteryAttributionModel.class, str);
    }

    public static BatteryAttributionModel[] values() {
        return (BatteryAttributionModel[]) $VALUES.clone();
    }
}
