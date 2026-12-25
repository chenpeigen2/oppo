package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class HKPictorialLoader$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ HKPictorialLoader f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ PictorialWallpaperLoader.WallpaperLoadRequest f$2;
    public /* synthetic */ Drawable f$3;

    @Override // java.lang.Runnable
    public final void run() {
        HKPictorialLoader hKPictorialLoader = this.f$0;
        boolean z = this.f$1;
        PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest = this.f$2;
        Drawable drawable = this.f$3;
        if (z) {
            hKPictorialLoader.mLockScreenNextDrawableCache = new Pair(wallpaperLoadRequest.getCacheKey(), drawable);
        } else {
            hKPictorialLoader.mPreloadNextDrawableCache = new Pair(wallpaperLoadRequest.getCacheKey(), drawable);
        }
    }
}
