package com.android.systemui.statusbar.quickactions.av.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class BlurLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BlurLevel[] $VALUES;
    public static final BlurLevel FULL;
    public static final BlurLevel LIGHT;
    public static final BlurLevel OFF;
    private final int code;

    static {
        BlurLevel blurLevel = new BlurLevel("OFF", 0, 0);
        OFF = blurLevel;
        BlurLevel blurLevel2 = new BlurLevel("LIGHT", 1, 1);
        LIGHT = blurLevel2;
        BlurLevel blurLevel3 = new BlurLevel("FULL", 2, 2);
        FULL = blurLevel3;
        BlurLevel[] blurLevelArr = {blurLevel, blurLevel2, blurLevel3};
        $VALUES = blurLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(blurLevelArr);
    }

    public BlurLevel(String str, int i, int i2) {
        this.code = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BlurLevel valueOf(String str) {
        return (BlurLevel) Enum.valueOf(BlurLevel.class, str);
    }

    public static BlurLevel[] values() {
        return (BlurLevel[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }
}
