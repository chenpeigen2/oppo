package com.oplus.systemui.statusbar.seeding.anim;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class StatusBarAnimationType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusBarAnimationType[] $VALUES;

    static {
        StatusBarAnimationType[] statusBarAnimationTypeArr = {new StatusBarAnimationType("SHRINK_IN", 0), new StatusBarAnimationType("EXPAND_OUT", 1), new StatusBarAnimationType("SHRINK_IN_EXPAND_OUT", 2), new StatusBarAnimationType("MOVE_LEFT", 3), new StatusBarAnimationType("MOVE_RIGHT", 4)};
        $VALUES = statusBarAnimationTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusBarAnimationTypeArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static StatusBarAnimationType valueOf(String str) {
        return (StatusBarAnimationType) Enum.valueOf(StatusBarAnimationType.class, str);
    }

    public static StatusBarAnimationType[] values() {
        return (StatusBarAnimationType[]) $VALUES.clone();
    }
}
