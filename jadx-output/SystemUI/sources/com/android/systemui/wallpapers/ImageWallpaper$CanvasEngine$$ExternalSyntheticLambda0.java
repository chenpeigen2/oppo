package com.android.systemui.wallpapers;

import com.android.systemui.wallpapers.ImageWallpaper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImageWallpaper.CanvasEngine f$0;

    public /* synthetic */ ImageWallpaper$CanvasEngine$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ImageWallpaper.CanvasEngine canvasEngine = this.f$0;
        switch (i) {
            case 0:
                ImageWallpaper.CanvasEngine.$r8$lambda$VshxuokDFVeFgjfJ1M361xizpC8(canvasEngine);
                return;
            default:
                synchronized (canvasEngine.mLock) {
                    try {
                        if (!canvasEngine.mDrawn || canvasEngine.mEngineExt.isNeedForceDraw()) {
                            canvasEngine.drawFrameInternal();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
        }
    }
}
