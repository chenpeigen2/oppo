package com.oplus.systemui.keyguard.oneshot;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;
import com.oplusos.keyguard.utils.KgdLogUtil;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OneShotAnimController$wallpaperColorManagerCallback$1 implements OplusWallpaperColorManagerCallback {
    public /* synthetic */ OneShotAnimController this$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ Rect getColorRect() {
        return super.getColorRect();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        Bitmap bitmapM10817constructorimpl;
        OneShotAnimController oneShotAnimController = this.this$0;
        if (bitmap != null) {
            if (bitmap.isRecycled()) {
                bitmap = null;
            }
            if (bitmap != null) {
                try {
                    int width = bitmap.getWidth() / 4;
                    if (width < 1) {
                        width = 1;
                    }
                    int height = bitmap.getHeight() / 4;
                    if (height < 1) {
                        height = 1;
                    }
                    bitmapM10817constructorimpl = Result.m10817constructorimpl(Bitmap.createScaledBitmap(bitmap, width, height, true));
                } catch (Throwable th) {
                    bitmapM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(bitmapM10817constructorimpl);
                if (thM10818exceptionOrNullimpl != null) {
                    KgdLogUtil.e("OneShotAnimController", "cacheScaledWallpaperBitmap: failed to scale bitmap", thM10818exceptionOrNullimpl);
                }
                bitmap = bitmapM10817constructorimpl instanceof Result.Failure ? null : bitmapM10817constructorimpl;
            }
        }
        oneShotAnimController.cacheWallpaperBitmap(bitmap);
    }
}
