package com.android.systemui.biometrics.udfps;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class InteractionEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractionEvent[] $VALUES;
    public static final InteractionEvent CANCEL;
    public static final InteractionEvent DOWN;
    public static final InteractionEvent UNCHANGED;
    public static final InteractionEvent UP;

    static {
        InteractionEvent interactionEvent = new InteractionEvent("DOWN", 0);
        DOWN = interactionEvent;
        InteractionEvent interactionEvent2 = new InteractionEvent("UP", 1);
        UP = interactionEvent2;
        InteractionEvent interactionEvent3 = new InteractionEvent("CANCEL", 2);
        CANCEL = interactionEvent3;
        InteractionEvent interactionEvent4 = new InteractionEvent("UNCHANGED", 3);
        UNCHANGED = interactionEvent4;
        InteractionEvent[] interactionEventArr = {interactionEvent, interactionEvent2, interactionEvent3, interactionEvent4};
        $VALUES = interactionEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactionEventArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static InteractionEvent valueOf(String str) {
        return (InteractionEvent) Enum.valueOf(InteractionEvent.class, str);
    }

    public static InteractionEvent[] values() {
        return (InteractionEvent[]) $VALUES.clone();
    }
}
