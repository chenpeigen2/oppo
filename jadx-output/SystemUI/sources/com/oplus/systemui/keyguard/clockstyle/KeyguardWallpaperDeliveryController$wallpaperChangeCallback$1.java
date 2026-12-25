package com.oplus.systemui.keyguard.clockstyle;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.Log;
import com.oplus.systemui.keyguard.wallpaper.OplusLockScreenWallpaperController;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardWallpaperDeliveryController$wallpaperChangeCallback$1 implements OplusWallpaperColorManagerCallback {
    public /* synthetic */ KeyguardWallpaperDeliveryController this$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ Rect getColorRect() {
        return super.getColorRect();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        if (bitmap == null || !bitmap.isRecycled()) {
            this.this$0.lastBitmapInvalidTime = 0L;
            if (this.this$0.hasPendingBitmapRequest || !((OplusLockScreenWallpaperController) this.this$0.oplusLockScreenWallpaperController.get()).isEngineType()) {
                KeyguardWallpaperDeliveryController keyguardWallpaperDeliveryController = this.this$0;
                KeyguardWallpaperDeliveryController.sendBlurBitmapToClock$default(keyguardWallpaperDeliveryController, bitmap, keyguardWallpaperDeliveryController.hasPendingBitmapRequest, "onColorBitmapChanged", null, 18);
                this.this$0.hasPendingBitmapRequest = false;
            }
            this.this$0.dealingWithWallpaper = false;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.this$0.lastBitmapInvalidTime < 500) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->onColorBitmapChanged: bitmap recycled, skip");
                return;
            }
            return;
        }
        this.this$0.lastBitmapInvalidTime = jCurrentTimeMillis;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "KeyguardWallpaperDeliveryController-->onColorBitmapChanged: bitmap is recycled, handleWallpaperBitmapRequest");
        }
        this.this$0.handleWallpaperBitmapRequest();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onStartDealingWithWallpaper() {
        this.this$0.dealingWithWallpaper = true;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final boolean preferEarlyBitmapDelivery() {
        return true;
    }
}
