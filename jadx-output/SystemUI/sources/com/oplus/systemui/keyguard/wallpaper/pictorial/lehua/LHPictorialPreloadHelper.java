package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.app.PictorialAppData;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper;
import com.oplus.systemui.keyguard.watcher.PictorialStateWatcher;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LHPictorialPreloadHelper implements PictorialPreloadHelper {
    public boolean mClickEntryClicked;
    public boolean mPreloadViewLoadSuccessed;

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final void dispatchPictorialPreloadViewLoad() {
        PictorialStateWatcher.getInstance().dispatchPictorialPreloadViewLoad(this.mPreloadViewLoadSuccessed);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final boolean isOnlyShowWallpaperOnLockScreen() {
        return true;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final boolean needUpdatePreloadViewAtFirst(PictorialMediator pictorialMediator) {
        return !pictorialMediator.isLHSwitchOn();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final void onClickEntry() {
        this.mClickEntryClicked = true;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final PictorialWallpaperInfo onWallpaperChange(Context context, ImageView imageView, PictorialWallpaperHelper pictorialWallpaperHelper) {
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        if (!pictorialMediator.isLHSwitchOn()) {
            this.mPreloadViewLoadSuccessed = false;
            return null;
        }
        if (!pictorialMediator.isLHSwitchOn()) {
            KgdLogUtil.w("PictorialPreloadHelper(LH)", "onWallpaperChange activate drawable");
            this.mPreloadViewLoadSuccessed = false;
            return null;
        }
        PictorialWallpaperInfo preloadWallpaperInfo = pictorialWallpaperHelper.getPreloadWallpaperInfo();
        Drawable preloadWallpaper = pictorialWallpaperHelper.getPreloadWallpaper();
        imageView.setImageDrawable(preloadWallpaper);
        StringBuilder sb = new StringBuilder("onWallpaperChange drawable = ");
        sb.append(preloadWallpaper != null);
        KgdLogUtil.w("PictorialPreloadHelper(LH)", sb.toString());
        this.mPreloadViewLoadSuccessed = preloadWallpaper != null;
        return preloadWallpaperInfo;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialPreloadHelper
    public final void updatePictorialSlidePageIntent(Intent intent, Context context, PictorialWallpaperInfo pictorialWallpaperInfo) {
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        PictorialAppData pictorialAppData = pictorialMediator.getPictorialAppData();
        if (pictorialMediator.isLHSwitchOn()) {
            intent.setAction(pictorialAppData.getPictorialSlideAction());
            intent.setClassName(pictorialAppData.getPictorialAppPackage(), pictorialAppData.getPictorialSlideClassName());
        } else {
            intent.setAction(pictorialAppData.getPictorialActivateAction());
            intent.setClassName(pictorialAppData.getPictorialAppPackage(), pictorialAppData.getPictorialActivateClassName());
        }
        intent.putExtra("enterReferer", 0);
        if (!pictorialMediator.isLHSwitchOn()) {
            KgdLogUtil.w("PictorialPreloadHelper(LH)", "no image id");
        } else if (pictorialWallpaperInfo != null) {
            intent.putExtra("imageId", pictorialWallpaperInfo.getImageId());
        }
        intent.putExtra("peekSource", "swipe");
        intent.putExtra("peek_source", this.mClickEntryClicked ? 2 : 1);
        this.mClickEntryClicked = false;
    }
}
