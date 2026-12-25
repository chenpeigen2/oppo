package com.android.mechanics.spec.builder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class EffectPlacemenType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EffectPlacemenType[] $VALUES;
    public static final EffectPlacemenType After;
    public static final EffectPlacemenType At;
    public static final EffectPlacemenType Before;
    public static final EffectPlacemenType Between;

    static {
        EffectPlacemenType effectPlacemenType = new EffectPlacemenType("At", 0);
        At = effectPlacemenType;
        EffectPlacemenType effectPlacemenType2 = new EffectPlacemenType("Before", 1);
        Before = effectPlacemenType2;
        EffectPlacemenType effectPlacemenType3 = new EffectPlacemenType("After", 2);
        After = effectPlacemenType3;
        EffectPlacemenType effectPlacemenType4 = new EffectPlacemenType("Between", 3);
        Between = effectPlacemenType4;
        EffectPlacemenType[] effectPlacemenTypeArr = {effectPlacemenType, effectPlacemenType2, effectPlacemenType3, effectPlacemenType4};
        $VALUES = effectPlacemenTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(effectPlacemenTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EffectPlacemenType valueOf(String str) {
        return (EffectPlacemenType) Enum.valueOf(EffectPlacemenType.class, str);
    }

    public static EffectPlacemenType[] values() {
        return (EffectPlacemenType[]) $VALUES.clone();
    }
}
