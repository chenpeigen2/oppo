package com.oplus.systemui.keyguard.customize;

import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusGLKgdBottomTipsController$wallpaperObserver$1 implements WallpaperChangeWatcher.Observer {
    public /* synthetic */ OplusGLKgdBottomTipsController this$0;

    @Override // com.oplus.systemui.keyguard.watcher.WallpaperChangeWatcher.Observer
    public final void onWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        OplusGLKgdBottomTipsController.access$onWallpaperChanged(this.this$0, keyguardWallpaperInfo);
    }
}
