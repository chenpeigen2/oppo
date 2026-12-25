package com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusPictorialLoader$$ExternalSyntheticLambda3 implements PictorialWallpaperLoader.WallpaperLoadListener {
    public /* synthetic */ OplusPictorialLoader f$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
    public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
        OplusPictorialLoader oplusPictorialLoader = this.f$0;
        if (drawable == null) {
            LogUtil.w("Keyguard", "PictorialLoader-oplus", "asyncWelcomeUpdateWallpaper result is null, key is " + wallpaperLoadRequest.getCacheKey());
            return;
        }
        KgdLogUtil.i("PictorialLoader-oplus", "asyncWelcomeUpdateWallpaper");
        List list = oplusPictorialLoader.mPreloadChangeListeners;
        OplusPictorialLoader.SetWelcomeWallpaperRunnable setWelcomeWallpaperRunnable = new OplusPictorialLoader.SetWelcomeWallpaperRunnable();
        setWelcomeWallpaperRunnable.mPictorialLoader = oplusPictorialLoader;
        setWelcomeWallpaperRunnable.mPreloadChangeListeners = list;
        setWelcomeWallpaperRunnable.mResult = drawable;
        SystemUIThreadUtil.runOnUiThreadAtFront(setWelcomeWallpaperRunnable);
    }
}
