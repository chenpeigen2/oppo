package com.oplus.systemui.keyguard.wallpaper;

import android.graphics.drawable.Drawable;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockScreenWallpaperController$mOplusKeyguardObserver$1 implements OplusKeyguardWatcher.Observer {
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    @Override // com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Observer
    public final void onOplusKeyguardLoad(boolean z) {
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("onOplusKeyguardLoad success = ", "OplusLockScreenWallpaper", z);
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
        oplusLockScreenWallpaperController.selectWallpaperHelper();
    }

    @Override // com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Observer
    public /* bridge */ /* synthetic */ void onSetBackground(Drawable drawable) {
        super.onSetBackground(drawable);
    }
}
