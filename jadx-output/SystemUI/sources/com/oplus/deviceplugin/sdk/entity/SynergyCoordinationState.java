package com.oplus.deviceplugin.sdk.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SynergyCoordinationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SynergyCoordinationState[] $VALUES;

    static {
        SynergyCoordinationState[] synergyCoordinationStateArr = {new SynergyCoordinationState("DEFAULT", 0), new SynergyCoordinationState("CAST", 1)};
        $VALUES = synergyCoordinationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(synergyCoordinationStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SynergyCoordinationState valueOf(String str) {
        return (SynergyCoordinationState) Enum.valueOf(SynergyCoordinationState.class, str);
    }

    public static SynergyCoordinationState[] values() {
        return (SynergyCoordinationState[]) $VALUES.clone();
    }
}
