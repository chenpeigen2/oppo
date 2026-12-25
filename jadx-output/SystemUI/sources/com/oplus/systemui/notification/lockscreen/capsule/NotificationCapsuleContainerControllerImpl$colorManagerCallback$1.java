package com.oplus.systemui.notification.lockscreen.capsule;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationCapsuleContainerControllerImpl$colorManagerCallback$1 implements OplusWallpaperColorManagerCallback {
    public /* synthetic */ NotificationCapsuleContainerControllerImpl this$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public Rect getColorRect() {
        return this.this$0.getRectForColorChanged();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        super.onColorBitmapChanged(z, bitmap);
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorChanged(int i, boolean z) {
        NotificationCapsuleContainerControllerImpl notificationCapsuleContainerControllerImpl = this.this$0;
        if (notificationCapsuleContainerControllerImpl.isLightColor != z) {
            notificationCapsuleContainerControllerImpl.isLightColor = z;
            ((NotificationCapsuleContainer) notificationCapsuleContainerControllerImpl.mView).updateCapsuleContentColor(z);
        }
    }
}
