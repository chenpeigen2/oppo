package com.oplus.keyguard.security.view;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WrongAnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WrongAnimationType[] $VALUES;
    public static final WrongAnimationType FACE;
    public static final WrongAnimationType PASSWORD;

    static {
        WrongAnimationType wrongAnimationType = new WrongAnimationType("PASSWORD", 0);
        PASSWORD = wrongAnimationType;
        WrongAnimationType wrongAnimationType2 = new WrongAnimationType("FINGER_PRINT", 1);
        WrongAnimationType wrongAnimationType3 = new WrongAnimationType("FACE", 2);
        FACE = wrongAnimationType3;
        WrongAnimationType[] wrongAnimationTypeArr = {wrongAnimationType, wrongAnimationType2, wrongAnimationType3};
        $VALUES = wrongAnimationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wrongAnimationTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WrongAnimationType valueOf(String str) {
        return (WrongAnimationType) Enum.valueOf(WrongAnimationType.class, str);
    }

    public static WrongAnimationType[] values() {
        return (WrongAnimationType[]) $VALUES.clone();
    }
}
