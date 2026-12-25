package com.oplus.systemui.keyguard;

import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialTipsUtil;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusKeyguardTipsViewController$wallpaperChangeWatcher$1 implements WallpaperChangeWatcher.Observer {
    public /* synthetic */ OplusKeyguardTipsViewController this$0;

    @Override // com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher.Observer
    public final void onWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        if (this.this$0.pictorialMediator.mSkipLockScreenUpdateForCaptionClick) {
            KgdLogUtil.i("OplusKeyguardTipsViewController", "onWallpaperChange skip for caption click");
            return;
        }
        if (PictorialUtils.isSameWallpaperInfo(this.this$0.wallpaperInfo, keyguardWallpaperInfo)) {
            KgdLogUtil.i("OplusKeyguardTipsViewController", "onWallpaperChange isSameWallpaperInfo return");
            return;
        }
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        oplusKeyguardTipsViewController.magezineContent = PictorialTipsUtil.getPictorialTips(oplusKeyguardTipsViewController.pictorialMediator, keyguardWallpaperInfo, true);
        OplusKeyguardTipsViewController.access$updateTipsInfo(this.this$0, "onWallpaperChange");
        this.this$0.wallpaperInfo = keyguardWallpaperInfo;
        this.this$0.showTips("onWallpaperChange", true);
    }
}
