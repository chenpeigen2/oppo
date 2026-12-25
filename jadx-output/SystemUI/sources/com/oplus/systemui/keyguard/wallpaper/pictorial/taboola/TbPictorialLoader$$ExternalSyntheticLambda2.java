package com.oplus.systemui.keyguard.wallpaper.pictorial.taboola;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class TbPictorialLoader$$ExternalSyntheticLambda2 implements PictorialWallpaperLoader.WallpaperLoadListener {
    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
    public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
        if (drawable != null) {
            KgdLogUtil.i("TbPictorialLoader", "asyncWelcomeUpdateWallpaper");
            return;
        }
        KgdLogUtil.i("TbPictorialLoader", "asyncWelcomeUpdateWallpaper result is nul, key is " + wallpaperLoadRequest.getCacheKey());
    }
}
