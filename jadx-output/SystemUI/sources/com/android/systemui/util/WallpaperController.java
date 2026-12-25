package com.android.systemui.util;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.view.View;
import com.android.systemui.wallpapers.data.repository.WallpaperRepository;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperController {
    public float notificationShadeZoomOut;
    private View rootView;
    public float unfoldTransitionZoomOut;
    private final WallpaperManager wallpaperManager;
    private final WallpaperRepository wallpaperRepository;

    public WallpaperController(WallpaperManager wallpaperManager, WallpaperRepository wallpaperRepository) {
        this.wallpaperManager = wallpaperManager;
        this.wallpaperRepository = wallpaperRepository;
    }

    private final boolean getShouldUseDefaultUnfoldTransition() {
        WallpaperInfo wallpaperInfo = (WallpaperInfo) this.wallpaperRepository.getWallpaperInfo().getValue();
        if (wallpaperInfo != null) {
            return wallpaperInfo.shouldUseDefaultUnfoldTransition();
        }
        return true;
    }

    private final void setWallpaperZoom(float f) {
    }

    public final View getRootView() {
        return this.rootView;
    }

    public final void setNotificationShadeZoom(float f) {
        this.notificationShadeZoomOut = f;
        setWallpaperZoom(Math.max(f, this.unfoldTransitionZoomOut));
    }

    public final void setRootView(View view) {
        this.rootView = view;
        this.wallpaperRepository.setRootView(view);
    }

    public final void setUnfoldTransitionZoom(float f) {
        if (getShouldUseDefaultUnfoldTransition()) {
            this.unfoldTransitionZoomOut = f;
            setWallpaperZoom(Math.max(this.notificationShadeZoomOut, f));
        }
    }
}
