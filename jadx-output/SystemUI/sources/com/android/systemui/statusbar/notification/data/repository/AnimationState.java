package com.android.systemui.statusbar.notification.data.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnimationState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AnimationState[] $VALUES;
    public static final AnimationState NEEDS_ANIMATION;

    static {
        AnimationState animationState = new AnimationState("NEEDS_ANIMATION", 0);
        NEEDS_ANIMATION = animationState;
        AnimationState[] animationStateArr = {animationState, new AnimationState("HAS_ANIMATED", 1)};
        $VALUES = animationStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(animationStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static AnimationState valueOf(String str) {
        return (AnimationState) Enum.valueOf(AnimationState.class, str);
    }

    public static AnimationState[] values() {
        return (AnimationState[]) $VALUES.clone();
    }
}
