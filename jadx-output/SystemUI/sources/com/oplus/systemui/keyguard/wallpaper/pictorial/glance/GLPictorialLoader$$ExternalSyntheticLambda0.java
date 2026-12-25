package com.oplus.systemui.keyguard.wallpaper.pictorial.glance;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.glance.GLPictorialLoader;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class GLPictorialLoader$$ExternalSyntheticLambda0 implements PictorialWallpaperLoader.WallpaperLoadListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GLPictorialLoader f$0;

    public /* synthetic */ GLPictorialLoader$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
    public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
        int i = this.$r8$classId;
        GLPictorialLoader gLPictorialLoader = this.f$0;
        switch (i) {
            case 0:
                if (drawable != null) {
                    List list = gLPictorialLoader.mPreloadChangeListeners;
                    PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = gLPictorialLoader.mCallback;
                    GLPictorialLoader.SetWallpaperRunnable setWallpaperRunnable = new GLPictorialLoader.SetWallpaperRunnable();
                    setWallpaperRunnable.mRequest = wallpaperLoadRequest;
                    setWallpaperRunnable.mPictorialLoader = gLPictorialLoader;
                    setWallpaperRunnable.mPreloadChangeListeners = list;
                    setWallpaperRunnable.mResult = drawable;
                    setWallpaperRunnable.mCallback = iPictorialLoaderCallback;
                    SystemUIThreadUtil.runOnUiThreadAtFront(setWallpaperRunnable);
                    break;
                } else {
                    LogUtil.w("Keyguard", "GLPictorialLoader", "asyncUpdateWallpaper result is nul, key is " + wallpaperLoadRequest.getCacheKey());
                    break;
                }
            default:
                StringBuilder sb = new StringBuilder("preloadNextWallpaper, isLoadSuccess = ");
                sb.append(drawable != null);
                sb.append(", request = ");
                sb.append(wallpaperLoadRequest.getCacheKey());
                KgdLogUtil.i("GLPictorialLoader", sb.toString());
                if (drawable != null) {
                    GLPictorialLoader$$ExternalSyntheticLambda2 gLPictorialLoader$$ExternalSyntheticLambda2 = new GLPictorialLoader$$ExternalSyntheticLambda2();
                    gLPictorialLoader$$ExternalSyntheticLambda2.f$0 = gLPictorialLoader;
                    gLPictorialLoader$$ExternalSyntheticLambda2.f$1 = wallpaperLoadRequest;
                    gLPictorialLoader$$ExternalSyntheticLambda2.f$2 = drawable;
                    VarHandle.storeStoreFence();
                    SystemUIThreadUtil.runOnUiThread(gLPictorialLoader$$ExternalSyntheticLambda2);
                    break;
                }
                break;
        }
    }
}
