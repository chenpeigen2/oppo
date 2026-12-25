package com.oplus.systemui.qs.utils;

import android.graphics.Bitmap;
import com.oplus.systemui.media.seedling.utils.BitmapUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsMediaCacheUtil {
    public static final OplusQsMediaCacheUtil INSTANCE = new OplusQsMediaCacheUtil();
    private static volatile Bitmap bitmapCache;

    public final synchronized void clearCache() {
        bitmapCache = null;
    }

    public final synchronized boolean isSameArtWork(Bitmap bitmap) {
        if (bitmapCache == null && bitmap == null) {
            return true;
        }
        if (bitmapCache != null && bitmap != null) {
            return BitmapUtils.areBitmapsContentEqual(bitmapCache, bitmap);
        }
        return false;
    }

    public final synchronized void updateCache(Bitmap bitmap) {
        bitmapCache = bitmap;
    }
}
