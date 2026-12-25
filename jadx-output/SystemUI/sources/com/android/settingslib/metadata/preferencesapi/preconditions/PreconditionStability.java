package com.android.settingslib.metadata.preferencesapi.preconditions;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PreconditionStability {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreconditionStability[] $VALUES;
    public static final PreconditionStability STABLE_UNTIL_APK_UPDATE;

    static {
        PreconditionStability preconditionStability = new PreconditionStability("STABLE_UNTIL_APK_UPDATE", 0);
        STABLE_UNTIL_APK_UPDATE = preconditionStability;
        PreconditionStability[] preconditionStabilityArr = {preconditionStability, new PreconditionStability("UNSTABLE", 1)};
        $VALUES = preconditionStabilityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preconditionStabilityArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static PreconditionStability valueOf(String str) {
        return (PreconditionStability) Enum.valueOf(PreconditionStability.class, str);
    }

    public static PreconditionStability[] values() {
        return (PreconditionStability[]) $VALUES.clone();
    }
}
