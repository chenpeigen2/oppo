package com.oplus.systemui.volume.utils.material;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeSurfaceKind {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VolumeSurfaceKind[] $VALUES;
    public static final VolumeSurfaceKind BAR_BACKGROUND;
    public static final VolumeSurfaceKind BAR_PROGRESS;
    public static final VolumeSurfaceKind SETTINGS_BUTTON;
    public static final VolumeSurfaceKind SIDE_ACCESSORY;

    static {
        VolumeSurfaceKind volumeSurfaceKind = new VolumeSurfaceKind("BAR_BACKGROUND", 0);
        BAR_BACKGROUND = volumeSurfaceKind;
        VolumeSurfaceKind volumeSurfaceKind2 = new VolumeSurfaceKind(VolumeBgBlurChainLog.SURFACE_BAR_PROGRESS, 1);
        BAR_PROGRESS = volumeSurfaceKind2;
        VolumeSurfaceKind volumeSurfaceKind3 = new VolumeSurfaceKind("SIDE_ACCESSORY", 2);
        SIDE_ACCESSORY = volumeSurfaceKind3;
        VolumeSurfaceKind volumeSurfaceKind4 = new VolumeSurfaceKind("SETTINGS_BUTTON", 3);
        SETTINGS_BUTTON = volumeSurfaceKind4;
        VolumeSurfaceKind[] volumeSurfaceKindArr = {volumeSurfaceKind, volumeSurfaceKind2, volumeSurfaceKind3, volumeSurfaceKind4, new VolumeSurfaceKind("PANEL_BACKGROUND", 4)};
        $VALUES = volumeSurfaceKindArr;
        $ENTRIES = EnumEntriesKt.enumEntries(volumeSurfaceKindArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static VolumeSurfaceKind valueOf(String str) {
        return (VolumeSurfaceKind) Enum.valueOf(VolumeSurfaceKind.class, str);
    }

    public static VolumeSurfaceKind[] values() {
        return (VolumeSurfaceKind[]) $VALUES.clone();
    }
}
