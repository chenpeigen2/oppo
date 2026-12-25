package com.coui.appcompat.passworddial.gesture;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DialDeferPolicy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialDeferPolicy[] $VALUES;
    public static final DialDeferPolicy DEFER_TO_KEY;
    public static final DialDeferPolicy PANEL_DEFER_SLOP;
    public static final DialDeferPolicy PANEL_IMMEDIATE;

    static {
        DialDeferPolicy dialDeferPolicy = new DialDeferPolicy("DEFER_TO_KEY", 0);
        DEFER_TO_KEY = dialDeferPolicy;
        DialDeferPolicy dialDeferPolicy2 = new DialDeferPolicy("PANEL_IMMEDIATE", 1);
        PANEL_IMMEDIATE = dialDeferPolicy2;
        DialDeferPolicy dialDeferPolicy3 = new DialDeferPolicy("PANEL_DEFER_SLOP", 2);
        PANEL_DEFER_SLOP = dialDeferPolicy3;
        DialDeferPolicy[] dialDeferPolicyArr = {dialDeferPolicy, dialDeferPolicy2, dialDeferPolicy3};
        $VALUES = dialDeferPolicyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialDeferPolicyArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DialDeferPolicy valueOf(String str) {
        return (DialDeferPolicy) Enum.valueOf(DialDeferPolicy.class, str);
    }

    public static DialDeferPolicy[] values() {
        return (DialDeferPolicy[]) $VALUES.clone();
    }
}
