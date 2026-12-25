package com.oplus.systemui.keyguard.wallpaper;

import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.wallpapers.CanvasEngineEx;
import com.android.systemui.wallpapers.CanvasEngineWrapper;
import com.android.systemui.wallpapers.ImageWallpaper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplus.systemui.wallpapers.pictorialwallpaper.PictorialCanvasEngineExImpl;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperServiceInteract$wallpaperChangeWatcher$1 implements WallpaperChangeWatcher.Observer {
    public /* synthetic */ WallpaperServiceInteract this$0;

    @Override // com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher.Observer
    public final void onWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        CanvasEngineWrapper canvasEngineWrapper;
        CanvasEngineWrapper canvasEngineWrapper2;
        WallpaperServiceInteract wallpaperServiceInteract = this.this$0;
        OplusLockScreenWallpaperController.Companion.getClass();
        if (OplusLockScreenWallpaperController.IS_INITIALIZED) {
            BaseWallpaperHelper currentWallpaperHelper = ((OplusLockScreenWallpaperController) wallpaperServiceInteract.oplusLockScreenWallpaperController.get()).getCurrentWallpaperHelper();
            boolean z = currentWallpaperHelper instanceof PictorialWallpaperHelper;
            if (!z) {
                wallpaperServiceInteract.lastKeyguardWallpaperInfo = null;
                wallpaperServiceInteract.lastKeyguardWallpaperLoaded = false;
            }
            boolean zIsWallpaperLoaded = z ? ((PictorialWallpaperHelper) currentWallpaperHelper).getPictorialLoader().isWallpaperLoaded() : false;
            LogUtil.i$default(LogUtil.TAG_WALLPAPER, WallpaperServiceInteract.TAG, "onWallpaperChange engineWrapperReference: " + wallpaperServiceInteract.engineWrapperReference + ", wallpaperInfo: " + keyguardWallpaperInfo + ", lastWallpaperInfo: " + wallpaperServiceInteract.lastKeyguardWallpaperInfo + " , curPictorialLoaded=" + zIsWallpaperLoaded + ", lastKeyguardWallpaperLoaded:" + wallpaperServiceInteract.lastKeyguardWallpaperLoaded + ", pictorialHelper=" + currentWallpaperHelper, null, 8);
            if (keyguardWallpaperInfo instanceof PictorialWallpaperInfo) {
                WallpaperServiceInteract.access$checkEngineWrapperReference(wallpaperServiceInteract);
                if (wallpaperServiceInteract.lastKeyguardWallpaperLoaded && PictorialUtils.isSameWallpaperInfo(wallpaperServiceInteract.lastKeyguardWallpaperInfo, keyguardWallpaperInfo)) {
                    return;
                }
                wallpaperServiceInteract.lastKeyguardWallpaperLoaded = zIsWallpaperLoaded;
                WeakReference weakReference = wallpaperServiceInteract.engineWrapperReference;
                CanvasEngineEx engineExt = (weakReference == null || (canvasEngineWrapper2 = (CanvasEngineWrapper) weakReference.get()) == null) ? null : ((ImageWallpaper.CanvasEngine.AnonymousClass1) canvasEngineWrapper2).getEngineExt();
                if (engineExt instanceof PictorialCanvasEngineExImpl) {
                    LogUtil.i$default(LogUtil.TAG_WALLPAPER, WallpaperServiceInteract.TAG, "setBitmapReloadRequired to true", null, 8);
                    ((PictorialCanvasEngineExImpl) engineExt).setBitmapReloadRequired(true);
                }
                WeakReference weakReference2 = wallpaperServiceInteract.engineWrapperReference;
                if (weakReference2 != null && (canvasEngineWrapper = (CanvasEngineWrapper) weakReference2.get()) != null) {
                    ((ImageWallpaper.CanvasEngine.AnonymousClass1) canvasEngineWrapper).drawFrame$1();
                }
                wallpaperServiceInteract.lastKeyguardWallpaperInfo = keyguardWallpaperInfo;
            }
        }
    }
}
