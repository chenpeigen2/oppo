package com.oplus.systemui.shade;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class AnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationType[] $VALUES;
    public static final AnimationType ALPHA;
    public static final AnimationType BOTH;
    public static final AnimationType SCALE;

    static {
        AnimationType animationType = new AnimationType("ALPHA", 0);
        ALPHA = animationType;
        AnimationType animationType2 = new AnimationType("SCALE", 1);
        SCALE = animationType2;
        AnimationType animationType3 = new AnimationType("BOTH", 2);
        BOTH = animationType3;
        AnimationType[] animationTypeArr = {animationType, animationType2, animationType3};
        $VALUES = animationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AnimationType valueOf(String str) {
        return (AnimationType) Enum.valueOf(AnimationType.class, str);
    }

    public static AnimationType[] values() {
        return (AnimationType[]) $VALUES.clone();
    }
}
