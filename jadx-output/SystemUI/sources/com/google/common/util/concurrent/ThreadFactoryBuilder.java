package com.google.common.util.concurrent;

import com.google.common.base.Strings;
import java.lang.Thread;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ThreadFactoryBuilder {
    public ThreadFactory backingThreadFactory;
    public Boolean daemon;
    public String nameFormat;
    public Integer priority;
    public Thread.UncaughtExceptionHandler uncaughtExceptionHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.google.common.util.concurrent.ThreadFactoryBuilder$1, reason: invalid class name */
    public final class AnonymousClass1 implements ThreadFactory {
        public /* synthetic */ ThreadFactory val$backingThreadFactory;
        public /* synthetic */ AtomicLong val$count;
        public /* synthetic */ Boolean val$daemon;
        public /* synthetic */ String val$nameFormat;
        public /* synthetic */ Integer val$priority;
        public /* synthetic */ Thread.UncaughtExceptionHandler val$uncaughtExceptionHandler;

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread threadNewThread = this.val$backingThreadFactory.newThread(runnable);
            Objects.requireNonNull(threadNewThread);
            String str = this.val$nameFormat;
            if (str != null) {
                AtomicLong atomicLong = this.val$count;
                Objects.requireNonNull(atomicLong);
                threadNewThread.setName(String.format(Locale.ROOT, str, Long.valueOf(atomicLong.getAndIncrement())));
            }
            Boolean bool = this.val$daemon;
            if (bool != null) {
                threadNewThread.setDaemon(bool.booleanValue());
            }
            Integer num = this.val$priority;
            if (num != null) {
                threadNewThread.setPriority(num.intValue());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.val$uncaughtExceptionHandler;
            if (uncaughtExceptionHandler != null) {
                threadNewThread.setUncaughtExceptionHandler(uncaughtExceptionHandler);
            }
            return threadNewThread;
        }
    }

    public ThreadFactoryBuilder setDaemon(boolean z) {
        this.daemon = Boolean.valueOf(z);
        return this;
    }

    public ThreadFactoryBuilder setNameFormat(String str) {
        String.format(Locale.ROOT, str, 0);
        this.nameFormat = str;
        return this;
    }

    public ThreadFactoryBuilder setPriority(int i) {
        if (!(i >= 1)) {
            Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat("Thread priority (%s) must be >= %s", Integer.valueOf(i), 1));
            return null;
        }
        if (i <= 10) {
            this.priority = Integer.valueOf(i);
            return this;
        }
        Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat("Thread priority (%s) must be <= %s", Integer.valueOf(i), 10));
        return null;
    }

    public ThreadFactoryBuilder setThreadFactory(ThreadFactory threadFactory) {
        threadFactory.getClass();
        this.backingThreadFactory = threadFactory;
        return this;
    }

    public ThreadFactoryBuilder setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        uncaughtExceptionHandler.getClass();
        this.uncaughtExceptionHandler = uncaughtExceptionHandler;
        return this;
    }
}
