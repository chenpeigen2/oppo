package com.oplus.systemui.keyguard.watcher;

import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusKgdImmersiveController$exitWorkShopAod$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ boolean $screenOffAnimUnfinished;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    public /* synthetic */ OplusKgdImmersiveController$exitWorkShopAod$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer num;
        switch (this.$r8$classId) {
            case 0:
                Integer num2 = this.this$0.currentImmersiveType;
                if ((num2 == null || num2.intValue() != -1) && ((num = this.this$0.currentImmersiveType) == null || num.intValue() != 1)) {
                    if (this.this$0.immersiveRenderMode == OplusKgdImmersiveController.ImmersiveRenderMode.MUSIC_VIEW && this.this$0.musicArtBackgroundView != null) {
                        OplusKgdImmersiveController.access$scheduleRestoreMusicImmersiveAfterWorkShopAod(this.this$0, this.$screenOffAnimUnfinished);
                        break;
                    }
                } else {
                    OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
                    oplusKgdImmersiveController.cropBitmap = OplusKgdImmersiveController.access$loadCurrentWallpaperBlurBitmap(oplusKgdImmersiveController);
                    if (this.this$0.cropBitmap != null) {
                        OplusKgdImmersiveController.sendEnterImmersiveLockScreenWallpaperMsg$default(this.this$0);
                        break;
                    }
                }
                break;
            default:
                this.this$0.sharedPrefs.edit().putBoolean("immersive_surface_showing", this.$screenOffAnimUnfinished).apply();
                break;
        }
    }
}
