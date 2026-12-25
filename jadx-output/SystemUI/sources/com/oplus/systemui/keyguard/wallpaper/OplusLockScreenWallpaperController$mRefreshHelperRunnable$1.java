package com.oplus.systemui.keyguard.wallpaper;

import android.app.WallpaperInfo;
import android.content.ComponentName;
import android.util.Log;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusLockScreenWallpaperController$mRefreshHelperRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusLockScreenWallpaperController this$0;

    public /* synthetic */ OplusLockScreenWallpaperController$mRefreshHelperRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ComponentName component;
        switch (this.$r8$classId) {
            case 0:
                OplusLockScreenWallpaperController oplusLockScreenWallpaperController = this.this$0;
                OplusLockScreenWallpaperController.Companion companion = OplusLockScreenWallpaperController.Companion;
                oplusLockScreenWallpaperController.selectWallpaperHelper();
                break;
            case 1:
                boolean z = this.this$0.getSharedPrefs().getBoolean("enable_lockscreen_wallpaper_component", true);
                boolean zBooleanValue = OplusWallpaperManagerUtilKt.getLockscreenWallpaperInfo(this.this$0.wallpaperManager).getSecond().booleanValue();
                OplusLockScreenWallpaperController oplusLockScreenWallpaperController2 = this.this$0;
                if (z == zBooleanValue || zBooleanValue) {
                    oplusLockScreenWallpaperController2.setLockScreenWallpaperEnable(zBooleanValue);
                } else {
                    oplusLockScreenWallpaperController2.setLockScreenWallpaperEnable(z);
                }
                OplusLockScreenWallpaperController oplusLockScreenWallpaperController3 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("isLockScreenWallpaperEnable = ", "OplusLockScreenWallpaper-->", "SystemUi--Keyguard", oplusLockScreenWallpaperController3.isLockScreenWallpaperEnable);
                    break;
                }
                break;
            default:
                Pair<WallpaperInfo, Boolean> lockscreenWallpaperInfo = OplusWallpaperManagerUtilKt.getLockscreenWallpaperInfo(this.this$0.wallpaperManager);
                this.this$0.setLockScreenWallpaperEnable(lockscreenWallpaperInfo.getSecond().booleanValue());
                OplusLockScreenWallpaperController oplusLockScreenWallpaperController4 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    boolean z2 = oplusLockScreenWallpaperController4.isLockScreenWallpaperEnable;
                    WallpaperInfo first = lockscreenWallpaperInfo.getFirst();
                    Log.d("SystemUi--Keyguard", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("onColorsChanged, isLockScreenWallpaperEnable = ", ", lockScreenWallpaperInfo:", (first == null || (component = first.getComponent()) == null) ? null : component.getClassName(), z2, "OplusLockScreenWallpaper-->"));
                    break;
                }
                break;
        }
    }
}
