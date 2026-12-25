package com.android.systemui.bouncer.shared.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerInputSide {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BouncerInputSide[] $VALUES;
    public static final BouncerInputSide LEFT;
    public static final BouncerInputSide RIGHT;
    private final int settingValue;

    static {
        BouncerInputSide bouncerInputSide = new BouncerInputSide("LEFT", 0, 0);
        LEFT = bouncerInputSide;
        BouncerInputSide bouncerInputSide2 = new BouncerInputSide("RIGHT", 1, 1);
        RIGHT = bouncerInputSide2;
        BouncerInputSide[] bouncerInputSideArr = {bouncerInputSide, bouncerInputSide2};
        $VALUES = bouncerInputSideArr;
        $ENTRIES = EnumEntriesKt.enumEntries(bouncerInputSideArr);
    }

    public BouncerInputSide(String str, int i, int i2) {
        this.settingValue = i2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BouncerInputSide valueOf(String str) {
        return (BouncerInputSide) Enum.valueOf(BouncerInputSide.class, str);
    }

    public static BouncerInputSide[] values() {
        return (BouncerInputSide[]) $VALUES.clone();
    }

    public final int getSettingValue() {
        return this.settingValue;
    }
}
