package com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class OplusPictorialLoader$$ExternalSyntheticLambda0 implements PictorialWallpaperLoader.WallpaperLoadListener {
    public /* synthetic */ OplusPictorialLoader f$0;
    public /* synthetic */ boolean f$1;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
    public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
        OplusPictorialLoader oplusPictorialLoader = this.f$0;
        boolean z = this.f$1;
        if (drawable == null) {
            LogUtil.w("Keyguard", "PictorialLoader-oplus", "asyncUpdateWallpaper result is nul, key is " + wallpaperLoadRequest.getCacheKey());
            return;
        }
        List list = oplusPictorialLoader.mPreloadChangeListeners;
        PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = oplusPictorialLoader.mCallback;
        OplusPictorialLoader.SetWallpaperRunnable setWallpaperRunnable = new OplusPictorialLoader.SetWallpaperRunnable();
        setWallpaperRunnable.mRequest = wallpaperLoadRequest;
        setWallpaperRunnable.mIsLockScreen = z;
        setWallpaperRunnable.mPictorialLoader = oplusPictorialLoader;
        setWallpaperRunnable.mPreloadChangeListeners = list;
        setWallpaperRunnable.mResult = drawable;
        setWallpaperRunnable.mCallback = iPictorialLoaderCallback;
        SystemUIThreadUtil.runOnUiThreadAtFront(setWallpaperRunnable);
    }
}
