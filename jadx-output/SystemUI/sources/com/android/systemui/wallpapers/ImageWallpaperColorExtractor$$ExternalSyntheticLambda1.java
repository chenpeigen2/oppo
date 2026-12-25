package com.android.systemui.wallpapers;

import android.graphics.Bitmap;
import android.util.ArraySet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ImageWallpaperColorExtractor$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ImageWallpaperColorExtractor f$0;

    public /* synthetic */ ImageWallpaperColorExtractor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ImageWallpaperColorExtractor imageWallpaperColorExtractor = this.f$0;
        switch (i) {
            case 0:
                ImageWallpaperColorExtractor.m6965$r8$lambda$cU4EeRRZNrEtJaj9KVZDMgriM(imageWallpaperColorExtractor);
                return;
            default:
                synchronized (imageWallpaperColorExtractor.mLock) {
                    try {
                        Bitmap bitmap = imageWallpaperColorExtractor.mMiniBitmap;
                        if (bitmap != null) {
                            bitmap.recycle();
                            imageWallpaperColorExtractor.mMiniBitmap = null;
                        }
                        ((ArraySet) imageWallpaperColorExtractor.mProcessedRegions).clear();
                        imageWallpaperColorExtractor.mPendingRegions.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
