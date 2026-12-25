package com.coui.appcompat.seekbar.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DrawPhase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DrawPhase[] $VALUES;
    public static final DrawPhase ACTIVE_TRACK;
    public static final DrawPhase OVERLAY;
    public static final DrawPhase POST_DRAW;

    static {
        DrawPhase drawPhase = new DrawPhase("ACTIVE_TRACK", 0);
        ACTIVE_TRACK = drawPhase;
        DrawPhase drawPhase2 = new DrawPhase("POST_DRAW", 1);
        POST_DRAW = drawPhase2;
        DrawPhase drawPhase3 = new DrawPhase("OVERLAY", 2);
        OVERLAY = drawPhase3;
        DrawPhase[] drawPhaseArr = {drawPhase, drawPhase2, drawPhase3};
        $VALUES = drawPhaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(drawPhaseArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DrawPhase valueOf(String str) {
        return (DrawPhase) Enum.valueOf(DrawPhase.class, str);
    }

    public static DrawPhase[] values() {
        return (DrawPhase[]) $VALUES.clone();
    }
}
