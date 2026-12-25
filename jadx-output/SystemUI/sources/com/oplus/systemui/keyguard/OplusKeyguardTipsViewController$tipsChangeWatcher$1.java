package com.oplus.systemui.keyguard;

import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialTipsUtil;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKeyguardTipsViewController$tipsChangeWatcher$1 implements PictorialMediator.TipsChangeWatcher {
    public /* synthetic */ OplusKeyguardTipsViewController this$0;

    public final void onTipsChange(PictorialWallpaperInfo pictorialWallpaperInfo) {
        OplusKeyguardTipsViewController oplusKeyguardTipsViewController = this.this$0;
        oplusKeyguardTipsViewController.magezineContent = PictorialTipsUtil.getPictorialTips(oplusKeyguardTipsViewController.pictorialMediator, pictorialWallpaperInfo, false);
        KgdLogUtil.i("OplusKeyguardTipsViewController", "onTipsChange  magazineContent" + oplusKeyguardTipsViewController.magezineContent);
        OplusKeyguardTipsViewController.access$updateTipsInfo(oplusKeyguardTipsViewController, "onTipsChange");
        oplusKeyguardTipsViewController.wallpaperInfo = pictorialWallpaperInfo;
    }
}
