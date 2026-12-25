package com.oplus.systemui.keyguard.watcher;

import android.graphics.Bitmap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusKgdImmersiveController$updateImmersiveLockScreenWallpaper$1$1 implements Runnable {
    public /* synthetic */ Bitmap $bitmap;
    public /* synthetic */ Integer $effectiveType;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusKgdImmersiveController this$0;

    public /* synthetic */ OplusKgdImmersiveController$updateImmersiveLockScreenWallpaper$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.processImmersiveBitmap(this.$bitmap, this.$effectiveType);
                break;
            default:
                Bitmap bitmap = this.$bitmap;
                if (bitmap != null && !this.this$0.checkWallpaperImmersive(bitmap, this.$effectiveType)) {
                    if (!this.$bitmap.isRecycled()) {
                        this.$bitmap.recycle();
                        break;
                    }
                } else {
                    OplusKgdImmersiveController.updateImmersiveLockScreenWallpaper$default(this.this$0, this.$bitmap, this.$effectiveType, 2);
                    break;
                }
                break;
        }
    }
}
