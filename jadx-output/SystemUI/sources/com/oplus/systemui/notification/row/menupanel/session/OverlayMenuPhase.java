package com.oplus.systemui.notification.row.menupanel.session;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPhase {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OverlayMenuPhase[] $VALUES;
    public static final OverlayMenuPhase AFTER_WAIT;
    public static final OverlayMenuPhase BEFORE_ADD_VIEW;
    public static final OverlayMenuPhase PENDING;
    public static final OverlayMenuPhase REQUEST;

    static {
        OverlayMenuPhase overlayMenuPhase = new OverlayMenuPhase("REQUEST", 0);
        REQUEST = overlayMenuPhase;
        OverlayMenuPhase overlayMenuPhase2 = new OverlayMenuPhase("PENDING", 1);
        PENDING = overlayMenuPhase2;
        OverlayMenuPhase overlayMenuPhase3 = new OverlayMenuPhase("AFTER_WAIT", 2);
        AFTER_WAIT = overlayMenuPhase3;
        OverlayMenuPhase overlayMenuPhase4 = new OverlayMenuPhase("BEFORE_ADD_VIEW", 3);
        BEFORE_ADD_VIEW = overlayMenuPhase4;
        OverlayMenuPhase[] overlayMenuPhaseArr = {overlayMenuPhase, overlayMenuPhase2, overlayMenuPhase3, overlayMenuPhase4};
        $VALUES = overlayMenuPhaseArr;
        $ENTRIES = EnumEntriesKt.enumEntries(overlayMenuPhaseArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OverlayMenuPhase valueOf(String str) {
        return (OverlayMenuPhase) Enum.valueOf(OverlayMenuPhase.class, str);
    }

    public static OverlayMenuPhase[] values() {
        return (OverlayMenuPhase[]) $VALUES.clone();
    }
}
