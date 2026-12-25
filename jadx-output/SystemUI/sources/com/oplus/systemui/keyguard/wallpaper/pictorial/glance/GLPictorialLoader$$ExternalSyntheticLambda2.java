package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class GLPictorialLoader$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ GLPictorialLoader f$0;
    public /* synthetic */ PictorialWallpaperLoader.WallpaperLoadRequest f$1;
    public /* synthetic */ Drawable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        GLPictorialLoader gLPictorialLoader = this.f$0;
        PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest = this.f$1;
        gLPictorialLoader.mDrawableCache = new Pair(wallpaperLoadRequest.getCacheKey(), this.f$2);
    }
}
