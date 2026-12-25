package com.android.systemui.wallpapers.data.repository;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperFocalAreaRepository {
    private final MutableStateFlow mediaPlayerBottom;
    private final MutableStateFlow notificationDefaultTop;
    private final MutableStateFlow notificationStackAbsoluteBottom;
    private final MutableStateFlow shortcutAbsoluteTop;
    private final MutableStateFlow smallClockViewBottom;
    private final MutableStateFlow smartspaceCardBottom;

    public WallpaperFocalAreaRepository() {
        Float fValueOf = Float.valueOf(-1.0f);
        this.shortcutAbsoluteTop = StateFlowKt.MutableStateFlow(fValueOf);
        this.notificationStackAbsoluteBottom = StateFlowKt.MutableStateFlow(fValueOf);
        this.notificationDefaultTop = StateFlowKt.MutableStateFlow(fValueOf);
        this.smartspaceCardBottom = StateFlowKt.MutableStateFlow(fValueOf);
        this.smallClockViewBottom = StateFlowKt.MutableStateFlow(fValueOf);
        this.mediaPlayerBottom = StateFlowKt.MutableStateFlow(fValueOf);
    }

    public final MutableStateFlow getMediaPlayerBottom() {
        return this.mediaPlayerBottom;
    }

    public final MutableStateFlow getNotificationDefaultTop() {
        return this.notificationDefaultTop;
    }

    public final MutableStateFlow getNotificationStackAbsoluteBottom() {
        return this.notificationStackAbsoluteBottom;
    }

    public final MutableStateFlow getShortcutAbsoluteTop() {
        return this.shortcutAbsoluteTop;
    }

    public final MutableStateFlow getSmallClockViewBottom() {
        return this.smallClockViewBottom;
    }

    public final MutableStateFlow getSmartspaceCardBottom() {
        return this.smartspaceCardBottom;
    }
}
