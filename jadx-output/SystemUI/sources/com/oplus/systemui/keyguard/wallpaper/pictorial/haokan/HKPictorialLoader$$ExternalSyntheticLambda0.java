package com.oplus.systemui.keyguard.wallpaper.pictorial.haokan;

import android.graphics.drawable.Drawable;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader;
import com.oplus.systemui.keyguard.wallpaper.pictorial.haokan.HKPictorialLoader;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class HKPictorialLoader$$ExternalSyntheticLambda0 implements PictorialWallpaperLoader.WallpaperLoadListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HKPictorialLoader f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ HKPictorialLoader$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperLoader.WallpaperLoadListener
    public final void onLoadWallpaperFinished(PictorialWallpaperLoader.WallpaperLoadRequest wallpaperLoadRequest, Drawable drawable) {
        switch (this.$r8$classId) {
            case 0:
                HKPictorialLoader hKPictorialLoader = this.f$0;
                boolean z = this.f$1;
                if (drawable != null) {
                    if (!hKPictorialLoader.mEnable && z) {
                        LogUtil.w("Keyguard", "PictorialLoader(HK)", "asyncUpdateWallpaper mEnable is false and is in lock screen, key is" + wallpaperLoadRequest.getCacheKey());
                        break;
                    } else {
                        List list = hKPictorialLoader.mPreloadChangeListeners;
                        PictorialLoader.IPictorialLoaderCallback iPictorialLoaderCallback = hKPictorialLoader.mCallback;
                        HKPictorialLoader.SetWallpaperRunnable setWallpaperRunnable = new HKPictorialLoader.SetWallpaperRunnable();
                        setWallpaperRunnable.mRequest = wallpaperLoadRequest;
                        setWallpaperRunnable.mPictorialLoader = hKPictorialLoader;
                        setWallpaperRunnable.mPreloadChangeListeners = list;
                        setWallpaperRunnable.mResult = drawable;
                        setWallpaperRunnable.mCallback = iPictorialLoaderCallback;
                        setWallpaperRunnable.setIsLockScreen(z);
                        SystemUIThreadUtil.runOnUiThreadAtFront(setWallpaperRunnable);
                        break;
                    }
                } else {
                    LogUtil.w("Keyguard", "PictorialLoader(HK)", "asyncUpdateWallpaper result is nul, key is " + wallpaperLoadRequest.getCacheKey());
                    break;
                }
            default:
                HKPictorialLoader hKPictorialLoader2 = this.f$0;
                boolean z2 = this.f$1;
                if (LogUtil.getNormalDebug()) {
                    StringBuilder sb = new StringBuilder("preloadNextWallpaper, isLoadSuccess = ");
                    sb.append(drawable != null);
                    sb.append(", request = ");
                    sb.append(wallpaperLoadRequest.getCacheKey());
                    sb.append(", mEnable = ");
                    sb.append(hKPictorialLoader2.mEnable);
                    sb.append(", isLockScreen = ");
                    sb.append(z2);
                    KgdLogUtil.d("PictorialLoader(HK)", sb.toString());
                }
                if (drawable != null) {
                    if (hKPictorialLoader2.mEnable || !z2) {
                        HKPictorialLoader$$ExternalSyntheticLambda2 hKPictorialLoader$$ExternalSyntheticLambda2 = new HKPictorialLoader$$ExternalSyntheticLambda2();
                        hKPictorialLoader$$ExternalSyntheticLambda2.f$0 = hKPictorialLoader2;
                        hKPictorialLoader$$ExternalSyntheticLambda2.f$1 = z2;
                        hKPictorialLoader$$ExternalSyntheticLambda2.f$2 = wallpaperLoadRequest;
                        hKPictorialLoader$$ExternalSyntheticLambda2.f$3 = drawable;
                        VarHandle.storeStoreFence();
                        SystemUIThreadUtil.runOnUiThread(hKPictorialLoader$$ExternalSyntheticLambda2);
                        break;
                    }
                }
                break;
        }
    }
}
