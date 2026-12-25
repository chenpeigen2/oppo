package com.android.systemui.wallpapers;

import android.graphics.Bitmap;
import android.util.ArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ ImageWallpaperColorExtractor f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        int i = this.f$1;
        synchronized (imageWallpaperColorExtractor.mLock) {
            try {
                if (imageWallpaperColorExtractor.mPages == i) {
                    return;
                }
                imageWallpaperColorExtractor.mPages = i;
                Bitmap bitmap = imageWallpaperColorExtractor.mMiniBitmap;
                if (bitmap != null && !bitmap.isRecycled()) {
                    imageWallpaperColorExtractor.mPendingRegions.addAll(imageWallpaperColorExtractor.mProcessedRegions);
                    ((ArraySet) imageWallpaperColorExtractor.mProcessedRegions).clear();
                    imageWallpaperColorExtractor.processLocalColorsInternal();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
