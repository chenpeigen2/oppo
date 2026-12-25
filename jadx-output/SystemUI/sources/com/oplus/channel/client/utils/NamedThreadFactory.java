package com.oplus.channel.client.utils;

import android.text.TextUtils;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class NamedThreadFactory implements ThreadFactory {
    private ThreadGroup group;
    private String namePrefix;
    private final AtomicInteger poolNumber;
    private final AtomicInteger threadNumber;

    public NamedThreadFactory(String str) {
        AtomicInteger atomicInteger = new AtomicInteger(1);
        this.poolNumber = atomicInteger;
        this.threadNumber = new AtomicInteger(1);
        SecurityManager securityManager = System.getSecurityManager();
        this.group = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        StringBuilder sb = new StringBuilder();
        sb.append(TextUtils.isEmpty(str) ? "pool-" : Intrinsics.stringPlus("-", str));
        sb.append(atomicInteger.getAndIncrement());
        sb.append("-thread-");
        this.namePrefix = sb.toString();
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.group, runnable, Intrinsics.stringPlus(Integer.valueOf(this.threadNumber.getAndIncrement()), this.namePrefix), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        if (thread.getPriority() != 5) {
            thread.setPriority(5);
        }
        return thread;
    }
}
