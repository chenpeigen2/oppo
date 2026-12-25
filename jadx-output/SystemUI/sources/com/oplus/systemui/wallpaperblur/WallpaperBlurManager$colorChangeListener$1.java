package com.oplus.systemui.wallpaperblur;

import android.app.WallpaperColors;
import android.app.WallpaperManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WallpaperBlurManager$colorChangeListener$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ WallpaperBlurManager this$0;

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
        this.this$0.logI("onColorsChanged colors=" + wallpaperColors + " which=" + i);
        if (wallpaperColors == null) {
            return;
        }
        this.this$0.landPanelBitmap = null;
        this.this$0.refreshCurrentWallpaperBlurDrawable("onColorsChanged");
    }
}
