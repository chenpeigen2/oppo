package com.oplus.systemui.keyguard.watcher;

import com.oplus.systemui.keyguard.view.OplusKgdImmersiveMaskView;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplusos.keyguard.utils.KgdLogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdImmersiveController$checkIfSurfaceLeak$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    public /* synthetic */ OplusKgdImmersiveController$checkIfSurfaceLeak$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                boolean z = this.this$0.sharedPrefs.getBoolean("immersive_surface_showing", false);
                if (!z || !((OplusLockScreenWallpaperController) this.this$0.oplusLockScreenWallpaperController.get()).isLiveWallpaper) {
                    if (z) {
                        this.this$0.saveSurfaceStateToSp(false);
                        break;
                    }
                } else {
                    KgdLogUtil.w("OplusKgdImmersiveController", "surface leaked, reset wallpaper component");
                    OplusKgdImmersiveController.access$resetWallpaperComponent(this.this$0);
                    break;
                }
                break;
            case 1:
                this.this$0.restoreMusicAfterWorkShopRunnable = null;
                if (this.this$0.isImmersiveWallpaper) {
                    OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
                    if (!oplusKgdImmersiveController.isImmersiveWallpaperAod) {
                        if (oplusKgdImmersiveController.immersiveRenderMode == OplusKgdImmersiveController.ImmersiveRenderMode.MUSIC_VIEW && this.this$0.musicArtBackgroundView != null) {
                            KgdLogUtil.i("OplusKgdImmersiveController", "restoreMusicImmersiveAfterWorkShopAod view=" + this.this$0.musicArtBackgroundView + ",state=" + this.this$0.isImmersiveWallpaperState);
                            this.this$0.enterMusicImmersiveLockScreenWallpaper(true);
                            break;
                        } else {
                            KgdLogUtil.w("OplusKgdImmersiveController", "restoreMusicImmersiveAfterWorkShopAod skip, view or mode missing");
                            break;
                        }
                    }
                }
                break;
            case 2:
                this.this$0.releaseActiveImmersiveSurface();
                break;
            case 3:
                OplusKgdImmersiveController.access$releaseDesktopWallpaperCache(this.this$0);
                break;
            default:
                ((OplusKgdImmersiveMaskView) this.this$0.oplusKgdImmersiveMaskView.get()).setBlackMaskRatioForWorkShopAod();
                break;
        }
    }
}
