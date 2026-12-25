package com.oplus.systemui.notification.row.menupanel.overlay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuViewPhase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OverlayMenuViewPhase[] $VALUES;
    public static final OverlayMenuViewPhase CLONING;
    public static final OverlayMenuViewPhase DISMISSING;
    public static final OverlayMenuViewPhase IDLE;
    public static final OverlayMenuViewPhase SHOWING;

    static {
        OverlayMenuViewPhase overlayMenuViewPhase = new OverlayMenuViewPhase("IDLE", 0);
        IDLE = overlayMenuViewPhase;
        OverlayMenuViewPhase overlayMenuViewPhase2 = new OverlayMenuViewPhase("CLONING", 1);
        CLONING = overlayMenuViewPhase2;
        OverlayMenuViewPhase overlayMenuViewPhase3 = new OverlayMenuViewPhase("SHOWING", 2);
        SHOWING = overlayMenuViewPhase3;
        OverlayMenuViewPhase overlayMenuViewPhase4 = new OverlayMenuViewPhase("DISMISSING", 3);
        DISMISSING = overlayMenuViewPhase4;
        OverlayMenuViewPhase[] overlayMenuViewPhaseArr = {overlayMenuViewPhase, overlayMenuViewPhase2, overlayMenuViewPhase3, overlayMenuViewPhase4};
        $VALUES = overlayMenuViewPhaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(overlayMenuViewPhaseArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OverlayMenuViewPhase valueOf(String str) {
        return (OverlayMenuViewPhase) Enum.valueOf(OverlayMenuViewPhase.class, str);
    }

    public static OverlayMenuViewPhase[] values() {
        return (OverlayMenuViewPhase[]) $VALUES.clone();
    }
}
