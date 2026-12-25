package com.android.systemui.wallpapers.domain.interactor;

import android.graphics.PointF;
import android.graphics.RectF;
import com.android.systemui.wallpapers.data.repository.WallpaperRepository;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperInteractor {
    private final StateFlow hasFocalArea;
    private final WallpaperRepository wallpaperRepository;
    private final Flow wallpaperSupportsAmbientMode;

    public WallpaperInteractor(WallpaperRepository wallpaperRepository) {
        this.wallpaperRepository = wallpaperRepository;
        this.wallpaperSupportsAmbientMode = wallpaperRepository.getWallpaperSupportsAmbientMode();
        this.hasFocalArea = wallpaperRepository.getShouldSendFocalArea();
    }

    public final StateFlow getHasFocalArea() {
        return this.hasFocalArea;
    }

    public final WallpaperRepository getWallpaperRepository() {
        return this.wallpaperRepository;
    }

    public final Flow getWallpaperSupportsAmbientMode() {
        return this.wallpaperSupportsAmbientMode;
    }

    public final void sendTapPosition(PointF pointF) {
        this.wallpaperRepository.sendTapCommand(pointF);
    }

    public final void sendWallpaperFocalAreaBounds(RectF rectF) {
        this.wallpaperRepository.sendLockScreenLayoutChangeCommand(rectF);
    }
}
