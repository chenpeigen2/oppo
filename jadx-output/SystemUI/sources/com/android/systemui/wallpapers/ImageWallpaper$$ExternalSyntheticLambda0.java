package com.android.systemui.wallpapers;

import android.util.Log;
import com.android.systemui.wallpapers.ImageWallpaper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ImageWallpaper$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ImageWallpaper imageWallpaper = (ImageWallpaper) obj;
                boolean z = ImageWallpaper.DEBUG;
                Log.d("ImageWallpaper", "ImageWallpaper mWorker quitSafely thread");
                imageWallpaper.mWorker.quitSafely();
                imageWallpaper.mWorker = null;
                return;
            default:
                ImageWallpaper.CanvasEngine.AnonymousClass1 anonymousClass1 = (ImageWallpaper.CanvasEngine.AnonymousClass1) obj;
                ImageWallpaper.CanvasEngine canvasEngine = anonymousClass1.this$1;
                canvasEngine.this$0.mForceUpdate = true;
                synchronized (canvasEngine.mLock) {
                    anonymousClass1.this$1.drawFrameInternal();
                }
                return;
        }
    }
}
