package com.android.systemui.lowlight.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LowLightDisplayBehavior {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LowLightDisplayBehavior[] $VALUES;
    public static final LowLightDisplayBehavior LOW_LIGHT_DREAM;
    public static final LowLightDisplayBehavior NONE;
    public static final LowLightDisplayBehavior NO_DREAM;

    static {
        LowLightDisplayBehavior lowLightDisplayBehavior = new LowLightDisplayBehavior("NONE", 0);
        NONE = lowLightDisplayBehavior;
        LowLightDisplayBehavior lowLightDisplayBehavior2 = new LowLightDisplayBehavior("LOW_LIGHT_DREAM", 1);
        LOW_LIGHT_DREAM = lowLightDisplayBehavior2;
        LowLightDisplayBehavior lowLightDisplayBehavior3 = new LowLightDisplayBehavior("NO_DREAM", 2);
        NO_DREAM = lowLightDisplayBehavior3;
        LowLightDisplayBehavior[] lowLightDisplayBehaviorArr = {lowLightDisplayBehavior, lowLightDisplayBehavior2, lowLightDisplayBehavior3};
        $VALUES = lowLightDisplayBehaviorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lowLightDisplayBehaviorArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LowLightDisplayBehavior valueOf(String str) {
        return (LowLightDisplayBehavior) Enum.valueOf(LowLightDisplayBehavior.class, str);
    }

    public static LowLightDisplayBehavior[] values() {
        return (LowLightDisplayBehavior[]) $VALUES.clone();
    }
}
