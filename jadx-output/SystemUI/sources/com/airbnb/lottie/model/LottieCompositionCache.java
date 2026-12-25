package com.airbnb.lottie.model;

import androidx.collection.LruCache;
import com.airbnb.lottie.LottieComposition;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class LottieCompositionCache {
    public static final LottieCompositionCache INSTANCE;
    public LruCache cache;

    static {
        LottieCompositionCache lottieCompositionCache = new LottieCompositionCache();
        lottieCompositionCache.cache = new LruCache(20);
        VarHandle.storeStoreFence();
        INSTANCE = lottieCompositionCache;
    }

    public static LottieCompositionCache getInstance() {
        return INSTANCE;
    }

    public final LottieComposition get(String str) {
        if (str == null) {
            return null;
        }
        return (LottieComposition) this.cache.get(str);
    }
}
