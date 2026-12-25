package com.android.systemui.volume.domain.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumePanelRoute {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VolumePanelRoute[] $VALUES;
    public static final VolumePanelRoute COMPOSE_VOLUME_PANEL;

    static {
        VolumePanelRoute volumePanelRoute = new VolumePanelRoute("COMPOSE_VOLUME_PANEL", 0);
        COMPOSE_VOLUME_PANEL = volumePanelRoute;
        VolumePanelRoute[] volumePanelRouteArr = {volumePanelRoute, new VolumePanelRoute("SETTINGS_VOLUME_PANEL", 1), new VolumePanelRoute("SYSTEM_UI_VOLUME_PANEL", 2)};
        $VALUES = volumePanelRouteArr;
        $ENTRIES = EnumEntriesKt.enumEntries(volumePanelRouteArr);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static VolumePanelRoute valueOf(String str) {
        return (VolumePanelRoute) Enum.valueOf(VolumePanelRoute.class, str);
    }

    public static VolumePanelRoute[] values() {
        return (VolumePanelRoute[]) $VALUES.clone();
    }
}
