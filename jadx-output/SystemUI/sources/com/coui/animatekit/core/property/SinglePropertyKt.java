package com.coui.animatekit.core.property;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SinglePropertyKt {
    public static final <T> CacheSingleProperty on(CacheProperty cacheProperty, T t, float f) {
        CacheSingleProperty cacheSingleProperty = new CacheSingleProperty(cacheProperty, t);
        cacheSingleProperty.setCachedValue(f);
        return cacheSingleProperty;
    }

    public static final <T> AnimatedSingleProperty on(SingleProperty singleProperty, T t) {
        return new AnimatedSingleProperty(singleProperty, t);
    }
}
