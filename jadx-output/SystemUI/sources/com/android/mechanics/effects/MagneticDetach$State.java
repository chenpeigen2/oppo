package com.android.mechanics.effects;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class MagneticDetach$State {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MagneticDetach$State[] $VALUES;
    public static final MagneticDetach$State Attached;
    public static final MagneticDetach$State Detached;

    static {
        MagneticDetach$State magneticDetach$State = new MagneticDetach$State("Attached", 0);
        Attached = magneticDetach$State;
        MagneticDetach$State magneticDetach$State2 = new MagneticDetach$State("Detached", 1);
        Detached = magneticDetach$State2;
        MagneticDetach$State[] magneticDetach$StateArr = {magneticDetach$State, magneticDetach$State2};
        $VALUES = magneticDetach$StateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(magneticDetach$StateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MagneticDetach$State valueOf(String str) {
        return (MagneticDetach$State) Enum.valueOf(MagneticDetach$State.class, str);
    }

    public static MagneticDetach$State[] values() {
        return (MagneticDetach$State[]) $VALUES.clone();
    }
}
