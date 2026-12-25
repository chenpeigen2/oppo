package com.oplus.systemui.wallpapers.separatewallpaper;

import android.graphics.Bitmap;
import android.util.Log;
import com.android.systemui.wallpapers.CanvasEngineWrapper;
import com.android.systemui.wallpapers.ImageWallpaper;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DisplayRemapCanvasEngineExImpl$preloadBitmapRecycleRunnable$1 implements Runnable {
    public /* synthetic */ CanvasEngineWrapper $engineWrapper;
    public /* synthetic */ DisplayRemapCanvasEngineExImpl this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Object lock = ((ImageWallpaper.CanvasEngine.AnonymousClass1) this.$engineWrapper).getLock();
        DisplayRemapCanvasEngineExImpl displayRemapCanvasEngineExImpl = this.this$0;
        synchronized (lock) {
            try {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_WALLPAPER)) {
                    Log.d("SystemUi--Wallpaper", "DisplayRemapEngineEx-->".concat("preloadBitmap=" + displayRemapCanvasEngineExImpl.preloadBitmap + ", cacheBitmap=" + displayRemapCanvasEngineExImpl.cacheBitmap + ", recycle"));
                }
                displayRemapCanvasEngineExImpl.isPreBitmapRecycleRunnableScheduled.set(false);
                Bitmap bitmap = displayRemapCanvasEngineExImpl.preloadBitmap;
                displayRemapCanvasEngineExImpl.preloadBitmap = null;
                if (bitmap != null && !displayRemapCanvasEngineExImpl.isHoldingBitmap(bitmap)) {
                    bitmap.recycle();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
