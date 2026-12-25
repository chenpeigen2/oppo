package com.android.systemui.util.kotlin.dispatchers;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class IntrinsicLockDispatcher$Companion$threadFactory$1 implements ThreadFactory {
    public /* synthetic */ String $namePrefix;
    public AtomicInteger count;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, PerDisplayInstanceRepositoryImpl$$ExternalSyntheticOutline0.m(this.count.incrementAndGet(), this.$namePrefix, "-"));
        thread.setDaemon(true);
        return thread;
    }
}
