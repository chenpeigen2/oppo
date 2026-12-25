package com.oplus.systemui.seedlingservice.statemanager;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CardLifeCycleState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CardLifeCycleState[] $VALUES;
    public static final CardLifeCycleState CREATED = new CardLifeCycleState("CREATED", 0);
    public static final CardLifeCycleState UPDATED = new CardLifeCycleState("UPDATED", 1);
    public static final CardLifeCycleState SHOW = new CardLifeCycleState("SHOW", 2);
    public static final CardLifeCycleState HIDE = new CardLifeCycleState("HIDE", 3);
    public static final CardLifeCycleState DESTROY = new CardLifeCycleState("DESTROY", 4);

    private static final /* synthetic */ CardLifeCycleState[] $values() {
        return new CardLifeCycleState[]{CREATED, UPDATED, SHOW, HIDE, DESTROY};
    }

    static {
        CardLifeCycleState[] cardLifeCycleStateArr$values = $values();
        $VALUES = cardLifeCycleStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(cardLifeCycleStateArr$values);
    }

    private CardLifeCycleState(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static CardLifeCycleState valueOf(String str) {
        return (CardLifeCycleState) Enum.valueOf(CardLifeCycleState.class, str);
    }

    public static CardLifeCycleState[] values() {
        return (CardLifeCycleState[]) $VALUES.clone();
    }
}
