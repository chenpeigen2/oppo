package com.coui.appcompat.animation.touchanimation.param;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DeformRestDistanceMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DeformRestDistanceMode[] $VALUES;
    public static final DeformRestDistanceMode INVERSE_EFFECTIVE;

    static {
        DeformRestDistanceMode deformRestDistanceMode = new DeformRestDistanceMode("INVERSE_EFFECTIVE", 0);
        INVERSE_EFFECTIVE = deformRestDistanceMode;
        DeformRestDistanceMode[] deformRestDistanceModeArr = {deformRestDistanceMode, new DeformRestDistanceMode("LINEAR_SCALE", 1)};
        $VALUES = deformRestDistanceModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(deformRestDistanceModeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DeformRestDistanceMode valueOf(String str) {
        return (DeformRestDistanceMode) Enum.valueOf(DeformRestDistanceMode.class, str);
    }

    public static DeformRestDistanceMode[] values() {
        return (DeformRestDistanceMode[]) $VALUES.clone();
    }
}
