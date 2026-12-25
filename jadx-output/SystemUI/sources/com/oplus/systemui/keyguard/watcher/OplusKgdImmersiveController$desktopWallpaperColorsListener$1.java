package com.oplus.systemui.keyguard.watcher;

import android.app.WallpaperColors;
import android.app.WallpaperManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdImmersiveController$desktopWallpaperColorsListener$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
        if ((i & 1) != 0) {
            OplusKgdImmersiveController.access$releaseDesktopWallpaperCache(this.this$0);
        }
    }
}
