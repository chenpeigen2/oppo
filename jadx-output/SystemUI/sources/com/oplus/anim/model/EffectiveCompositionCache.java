package com.oplus.anim.model;

import androidx.collection.LruCache;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class EffectiveCompositionCache {
    public static final EffectiveCompositionCache INSTANCE;
    public LruCache cache;

    static {
        EffectiveCompositionCache effectiveCompositionCache = new EffectiveCompositionCache();
        effectiveCompositionCache.cache = new LruCache(20);
        VarHandle.storeStoreFence();
        INSTANCE = effectiveCompositionCache;
    }

    public static EffectiveCompositionCache getInstance() {
        return INSTANCE;
    }
}
