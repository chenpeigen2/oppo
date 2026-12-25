package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialLoader;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class HKPictorialLoader$$ExternalSyntheticLambda3 implements PictorialWallpaperLoader.WallpaperLoadListener {
    public /* synthetic */ HKPictorialLoader f$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
    public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
        HKPictorialLoader hKPictorialLoader = this.f$0;
        if (drawable == null) {
            LogUtil.w("Keyguard", "PictorialLoader(HK)", "asyncWelcomeUpdateWallpaper result is nul, key is " + wallpaperLoadRequest.getCacheKey());
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d("PictorialLoader(HK)", "asyncWelcomeUpdateWallpaper");
        }
        List list = hKPictorialLoader.mPreloadChangeListeners;
        HKPictorialLoader.SetWelcomeWallpaperRunnable setWelcomeWallpaperRunnable = new HKPictorialLoader.SetWelcomeWallpaperRunnable();
        setWelcomeWallpaperRunnable.mPictorialLoader = hKPictorialLoader;
        setWelcomeWallpaperRunnable.mPreloadChangeListeners = list;
        setWelcomeWallpaperRunnable.mResult = drawable;
        SystemUIThreadUtil.runOnUiThreadAtFront(setWelcomeWallpaperRunnable);
    }
}
