package com.android.systemui.wallpapers.ui.viewmodel;

import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperViewModel {
    private final Flow wallpaperSupportsAmbientMode;

    public WallpaperViewModel(WallpaperInteractor wallpaperInteractor) {
        this.wallpaperSupportsAmbientMode = wallpaperInteractor.getWallpaperSupportsAmbientMode();
    }

    public final Flow getWallpaperSupportsAmbientMode() {
        return this.wallpaperSupportsAmbientMode;
    }
}
