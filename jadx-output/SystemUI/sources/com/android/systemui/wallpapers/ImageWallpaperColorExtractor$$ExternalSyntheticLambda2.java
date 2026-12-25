package com.android.systemui.wallpapers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ ImageWallpaperColorExtractor f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        synchronized (imageWallpaperColorExtractor.mLock) {
            try {
                if (i == imageWallpaperColorExtractor.mDisplayWidth && i2 == imageWallpaperColorExtractor.mDisplayHeight) {
                    return;
                }
                imageWallpaperColorExtractor.mDisplayWidth = i;
                imageWallpaperColorExtractor.mDisplayHeight = i2;
                imageWallpaperColorExtractor.processLocalColorsInternal();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
