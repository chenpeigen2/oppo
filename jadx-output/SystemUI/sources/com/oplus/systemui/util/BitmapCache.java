package com.oplus.systemui.util;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class BitmapCache {
    public static final Companion Companion = new Companion();
    private final LruCache<String, Bitmap> memoryCache = new LruCache<>(10485760);
    private final ConcurrentHashMap<String, Runnable> cacheTimers = new ConcurrentHashMap<>();
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public final void addToCache(String str, Bitmap bitmap) {
        if (getBitmapFromCache(str) == null) {
            this.memoryCache.put(str, bitmap);
            BitmapCache$addToCache$timerRunnable$1 bitmapCache$addToCache$timerRunnable$1 = new BitmapCache$addToCache$timerRunnable$1();
            bitmapCache$addToCache$timerRunnable$1.this$0 = this;
            bitmapCache$addToCache$timerRunnable$1.$key = str;
            VarHandle.storeStoreFence();
            this.cacheTimers.put(str, bitmapCache$addToCache$timerRunnable$1);
            this.handler.postDelayed(bitmapCache$addToCache$timerRunnable$1, 5000L);
        }
    }

    public final void clearCache() {
        this.memoryCache.evictAll();
        Iterator<Runnable> it = this.cacheTimers.values().iterator();
        while (it.hasNext()) {
            this.handler.removeCallbacks(it.next());
        }
        this.cacheTimers.clear();
    }

    public final Bitmap getBitmapFromCache(String str) {
        return this.memoryCache.get(str);
    }

    public final void updateCacheTimer(String str) {
        Runnable runnable = this.cacheTimers.get(str);
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
            this.handler.postDelayed(runnable, 5000L);
        }
    }
}
