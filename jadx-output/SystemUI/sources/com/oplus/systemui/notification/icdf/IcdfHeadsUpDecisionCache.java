package com.oplus.systemui.notification.icdf;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class IcdfHeadsUpDecisionCache {
    public static final Companion Companion = new Companion();
    private final ConcurrentHashMap<String, Boolean> cache = new ConcurrentHashMap<>(32);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public final void clear() {
        this.cache.clear();
    }

    public final void put(String str, boolean z) {
        this.cache.put(str, Boolean.valueOf(z));
    }

    public final Boolean take(String str) {
        return this.cache.remove(str);
    }
}
