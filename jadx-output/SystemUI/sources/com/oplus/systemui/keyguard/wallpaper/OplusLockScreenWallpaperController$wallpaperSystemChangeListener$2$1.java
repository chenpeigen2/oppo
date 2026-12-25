package com.oplus.systemui.keyguard.wallpaper;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusLockScreenWallpaperController$wallpaperSystemChangeListener$2$1 implements WallpaperManager.OnColorsChangedListener {
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    public final void onColorsChanged(WallpaperColors wallpaperColors, int i, int i2) {
        if ((i & 2) == 0) {
            return;
        }
        OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
        OplusLockScreenWallpaperController$mRefreshHelperRunnable$1 oplusLockScreenWallpaperController$mRefreshHelperRunnable$1 = new OplusLockScreenWallpaperController$mRefreshHelperRunnable$1(2);
        oplusLockScreenWallpaperController$mRefreshHelperRunnable$1.this$0 = oplusLockScreenWallpaperController;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(oplusLockScreenWallpaperController$mRefreshHelperRunnable$1);
    }

    @Override // android.app.WallpaperManager.OnColorsChangedListener
    public final void onColorsChanged(WallpaperColors wallpaperColors, int i) {
    }
}
