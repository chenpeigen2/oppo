package com.android.systemui.wallpapers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ ImageWallpaperColorExtractor f$0;
    public /* synthetic */ float f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        float f = this.f$1;
        synchronized (imageWallpaperColorExtractor.mLock) {
            try {
                if (imageWallpaperColorExtractor.mWallpaperDimAmount == f) {
                    return;
                }
                imageWallpaperColorExtractor.mWallpaperDimAmount = f;
                imageWallpaperColorExtractor.mRecomputeColors = true;
                imageWallpaperColorExtractor.recomputeColorsInternal();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
