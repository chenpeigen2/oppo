package com.oplus.systemui.notification.row.menupanel.overlay;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OverlayMenuPlacement {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OverlayMenuPlacement[] $VALUES;
    public static final OverlayMenuPlacement BANNER;
    public static final OverlayMenuPlacement FLUID_BANNER;
    public static final OverlayMenuPlacement SHADE;

    static {
        OverlayMenuPlacement overlayMenuPlacement = new OverlayMenuPlacement("BANNER", 0);
        BANNER = overlayMenuPlacement;
        OverlayMenuPlacement overlayMenuPlacement2 = new OverlayMenuPlacement("SHADE", 1);
        SHADE = overlayMenuPlacement2;
        OverlayMenuPlacement overlayMenuPlacement3 = new OverlayMenuPlacement("FLUID_BANNER", 2);
        FLUID_BANNER = overlayMenuPlacement3;
        OverlayMenuPlacement[] overlayMenuPlacementArr = {overlayMenuPlacement, overlayMenuPlacement2, overlayMenuPlacement3};
        $VALUES = overlayMenuPlacementArr;
        $ENTRIES = EnumEntriesKt.enumEntries(overlayMenuPlacementArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OverlayMenuPlacement valueOf(String str) {
        return (OverlayMenuPlacement) Enum.valueOf(OverlayMenuPlacement.class, str);
    }

    public static OverlayMenuPlacement[] values() {
        return (OverlayMenuPlacement[]) $VALUES.clone();
    }
}
