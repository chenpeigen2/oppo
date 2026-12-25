package com.android.systemui.kairos;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CoalescingPolicy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoalescingPolicy[] $VALUES;
    public static final CoalescingPolicy Eager;

    static {
        CoalescingPolicy coalescingPolicy = new CoalescingPolicy("None", 0);
        CoalescingPolicy coalescingPolicy2 = new CoalescingPolicy("Normal", 1);
        CoalescingPolicy coalescingPolicy3 = new CoalescingPolicy("Eager", 2);
        Eager = coalescingPolicy3;
        CoalescingPolicy[] coalescingPolicyArr = {coalescingPolicy, coalescingPolicy2, coalescingPolicy3};
        $VALUES = coalescingPolicyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coalescingPolicyArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CoalescingPolicy valueOf(String str) {
        return (CoalescingPolicy) Enum.valueOf(CoalescingPolicy.class, str);
    }

    public static CoalescingPolicy[] values() {
        return (CoalescingPolicy[]) $VALUES.clone();
    }
}
