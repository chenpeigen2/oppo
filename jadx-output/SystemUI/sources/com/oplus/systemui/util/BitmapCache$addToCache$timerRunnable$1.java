package com.oplus.systemui.util;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class BitmapCache$addToCache$timerRunnable$1 implements Runnable {
    public /* synthetic */ String $key;
    public /* synthetic */ BitmapCache this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.memoryCache.remove(this.$key);
        this.this$0.cacheTimers.remove(this.$key);
    }
}
