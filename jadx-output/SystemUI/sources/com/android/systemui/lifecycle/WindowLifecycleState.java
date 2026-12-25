package com.android.systemui.lifecycle;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class WindowLifecycleState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowLifecycleState[] $VALUES;
    public static final WindowLifecycleState ATTACHED;

    static {
        WindowLifecycleState windowLifecycleState = new WindowLifecycleState("ATTACHED", 0);
        ATTACHED = windowLifecycleState;
        WindowLifecycleState[] windowLifecycleStateArr = {windowLifecycleState, new WindowLifecycleState("VISIBLE", 1), new WindowLifecycleState("FOCUSED", 2)};
        $VALUES = windowLifecycleStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowLifecycleStateArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static WindowLifecycleState valueOf(String str) {
        return (WindowLifecycleState) Enum.valueOf(WindowLifecycleState.class, str);
    }

    public static WindowLifecycleState[] values() {
        return (WindowLifecycleState[]) $VALUES.clone();
    }
}
